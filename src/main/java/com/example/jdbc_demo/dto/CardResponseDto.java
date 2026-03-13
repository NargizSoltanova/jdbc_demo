package com.example.jdbc_demo.dto;

import lombok.*;

import java.math.BigDecimal;
import java.util.Date;

@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CardResponseDto {
    private int id;
    private String holderName;
    private String pan;
    private String cvv;
    private Date expiryDate;
    private BigDecimal balance;
    private String status;
}
