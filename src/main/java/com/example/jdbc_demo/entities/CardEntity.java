package com.example.jdbc_demo.entities;

import lombok.*;

import java.math.BigDecimal;
import java.util.Date;;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CardEntity {
    private int id;
    private String holderName;
    private String pan;
    private String cvv;
    private Date expiryDate;
    private BigDecimal balance;
    private String status;
}
