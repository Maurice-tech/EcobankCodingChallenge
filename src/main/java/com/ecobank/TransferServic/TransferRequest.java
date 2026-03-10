package com.ecobank.TransferServic;

import lombok.Data;
import org.hibernate.annotations.processing.Pattern;


import java.math.BigDecimal;

@Data
public class TransferRequest {
    public String IdempotencyKey;
    public long SourceAccountId;
    public long targetAccountId;
    public BigDecimal amount;
    public String channel;
}
