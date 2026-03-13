package com.example.jdbc_demo.dto;

import lombok.Getter;

import java.util.Date;

@Getter
public class UpdateExpireDateRequestDto {
    private int id;
    private Date expireDate;
}
