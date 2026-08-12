package com.ipr.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class OrderRequest {

    private String product;

    private Long count;

    private BigDecimal price;
}
