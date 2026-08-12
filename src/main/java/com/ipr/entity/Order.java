package com.ipr.entity;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.UUID;

@Getter
@Setter
public class Order {

    private UUID uuid;

    private String product;

    private Long count;

    private BigDecimal price;

    public Order(String product, Long count, BigDecimal price) {
        this.uuid = UUID.randomUUID();
        this.product = product;
        this.count = count;
        this.price = price;
    }
}
