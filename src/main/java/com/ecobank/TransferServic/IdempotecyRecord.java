package com.ecobank.TransferServic;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@AllArgsConstructor
@NoArgsConstructor
public class IdempotecyRecord {

    @Id
    private String appKey;
    private LocalDateTime processedTime;


    public IdempotecyRecord(String idempotencyKey) {
    }
}
