package com.ipr.entity;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.UUID;

@Getter
@Setter
public class Billing {

    private UUID uuid;

    private BigDecimal sum;

    private String currencyCode;

    private OffsetDateTime date;

    private String comment;

    public Billing(BigDecimal sum, String currencyCode, OffsetDateTime date, String comment) {
        this.uuid = UUID.randomUUID();
        this.sum = sum;
        this.currencyCode = currencyCode;
        this.date = date;
        this.comment = comment;
    }
}
