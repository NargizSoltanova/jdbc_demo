package com.example.jdbc_demo.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.Date;

@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CardRequestDto {
    private String holderName;
    private String pan;
    private String cvv;
    private Date expiryDate;
    private BigDecimal balance;
}
