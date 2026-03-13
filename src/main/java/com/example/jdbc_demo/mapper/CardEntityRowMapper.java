package com.example.jdbc_demo.mapper;

import com.example.jdbc_demo.entities.CardEntity;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;

public class CardEntityRowMapper implements RowMapper<CardEntity> {
    @Override
    public CardEntity mapRow(ResultSet rs, int rowNum) throws SQLException {
        return CardEntity.builder()
                .id(rs.getInt("id"))
                .holderName(rs.getString("holder_name"))
                .pan(rs.getString("pan"))
                .cvv(rs.getString("cvv"))
                .status(rs.getString("status"))
                .balance(rs.getBigDecimal("balance"))
                .expiryDate(rs.getDate("expiry_date"))
                .build();
    }
}
