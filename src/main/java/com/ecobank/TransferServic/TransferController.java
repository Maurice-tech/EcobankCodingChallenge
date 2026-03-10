package com.ecobank.TransferServic;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/transfers")
public class TransferController {

    private final TransferService transferService;

    public TransferController(TransferService transferService) {
        this.transferService = transferService;
    }

    public ResponseEntity<TransferResponse>transfer (@RequestBody TransferRequest request){
        return ResponseEntity.ok(transferService.processTransfer(request));
    }
}
