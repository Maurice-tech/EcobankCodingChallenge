package com.ecobank.TransferServic;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
public class TransferResponse {

    public String status;
    public String message;
    public String TransactionId;
    public String referenceNumber;
    public LocalDateTime dateTime;

    public TransferResponse(String completed, String idempotencyKey) {
    }


    public TransferResponse TransferResponse(String referenceNumber) {
        return new TransferResponse("SUCCESS", referenceNumber, "Transaction processed successfully", LocalDateTime.now(), "ECOBANK-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase());
    }

    public TransferResponse(String success, String referenceNumber, String transactionProcessedSuccessfully, LocalDateTime now, String s) {
    }
}
