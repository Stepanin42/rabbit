package com.ipr.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

@Data
public class BillingRequest {

    private BigDecimal sum;

    private String currencyCode;

    private OffsetDateTime date;

    private String comment;
}
