package com.ecobank.TransferServic;

import lombok.RequiredArgsConstructor;
import org.hibernate.annotations.NotFound;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class TransferService {
    private final AccountRepo accountRepo;
    private final IdempotecyRecordRepo idempotecyRecordRepo;


    public TransferResponse processTransfer(TransferRequest request) {

        if (idempotecyRecordRepo.existsById(Long.valueOf(request.getIdempotencyKey()))) {
            throw new RuntimeException("Transaction already exits");
        }

        Accounts sourceAccountNotFound = accountRepo.findByIdWithLock(request.getSourceAccountId())
                .orElseThrow(() -> new RuntimeException("source account not found"));

        Accounts target = accountRepo.findByIdWithLock(request.getTargetAccountId())
                .orElseThrow(() -> new RuntimeException("Target account not found"));

        validateTransfer(sourceAccountNotFound, request);

        sourceAccountNotFound.setBalance(sourceAccountNotFound.getBalance().subtract(request.getAmount()));
        target.setBalance(target.getBalance().subtract(request.getAmount()));

        idempotecyRecordRepo.save(new IdempotecyRecord(request.getIdempotencyKey()));
        accountRepo.save(sourceAccountNotFound);
        accountRepo.save(target);

        return new TransferResponse("Completed", request.getIdempotencyKey());
    }

    public void validateTransfer(Accounts accounts, TransferRequest request) {
        BigDecimal limit = request.getChannel().equalsIgnoreCase("SME") ? new
        BigDecimal("50000") : new BigDecimal("1000");
        if (request.getAmount().compareTo(limit) > 0) {
            throw new RuntimeException("Amount exceeds channel limit");
        }
        if (accounts.getBalance().compareTo(request.getAmount()) < 0){
            throw new RuntimeException("Balance to low");
        }
    }

}
