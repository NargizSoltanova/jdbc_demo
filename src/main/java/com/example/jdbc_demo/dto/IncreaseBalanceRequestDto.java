package com.example.jdbc_demo.dto;

import lombok.Getter;

import java.math.BigDecimal;

@Getter
public class IncreaseBalanceRequestDto {
    private int id;
    private BigDecimal amount;
}
