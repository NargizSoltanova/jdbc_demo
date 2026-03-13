package com.example.jdbc_demo.repository;

import com.example.jdbc_demo.constants.CardStatus;
import com.example.jdbc_demo.entities.CardEntity;
import com.example.jdbc_demo.mapper.CardEntityRowMapper;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

@Repository
@RequiredArgsConstructor
public class CardRepository {
    private final JdbcTemplate jdbcTemplate;

    @PostConstruct
    public void init(){
        var sql = """
            CREATE TABLE IF NOT EXISTS cards (
                id SERIAL PRIMARY KEY,
                holder_name VARCHAR(100) NOT NULL,
                pan VARCHAR(20) NOT NULL UNIQUE,
                cvv VARCHAR(4) NOT NULL,
                expiry_date DATE NOT NULL,
                balance NUMERIC(15,2) DEFAULT 0,
                status VARCHAR(10) CHECK (status IN ('ACTIVE','BLOCKED','STOLEN')) NOT NULL
            );
        """;

        jdbcTemplate.execute(sql);
    }

    public boolean createCard(CardEntity card){
        var sql = """
                INSERT INTO cards (holder_name, pan, cvv, expiry_date, balance, status)
                VALUES (?, ?, ?, ?, ?, ?)
                """;

        var result = jdbcTemplate.update(sql,
                card.getHolderName(),card.getPan(),
                card.getCvv(), card.getExpiryDate(),
                card.getBalance(), CardStatus.ACTIVE.name());

        return result > 0;
    }

    public CardEntity getCardById(int id){
        var sql = """
                SELECT * FROM cards WHERE id = ?;
                """;

        return jdbcTemplate.queryForObject(sql,
                new CardEntityRowMapper(),
                id);
    }

    public boolean blockCard(int id){
        var sql = """
                UPDATE cards SET status = 'BLOCKED' WHERE id = ?;
                """;

        var result = jdbcTemplate.update(sql,id);
        return result > 0;
    }

    public boolean unblockCard(int id){
        var sql = """
                UPDATE cards SET status = 'ACTIVE' WHERE id = ?;
                """;

        var result= jdbcTemplate.update(sql,id);
        return result > 0;
    }

    public boolean increaseBalance(int id, BigDecimal amount){
        var sql = """
                UPDATE cards SET balance = balance + ? WHERE id = ?;
                """;

        var result= jdbcTemplate.update(sql,amount,id);
        return result > 0;
    }

    public boolean updateExpireDate(int id, Date expireDate){
        var sql = """
                UPDATE cards SET expiry_date = ? WHERE id = ?;
                """;

        var result= jdbcTemplate.update(sql,expireDate,id);
        return result > 0;
    }

    public List<CardEntity> getAllCards(){
        var sql = """
                SELECT * FROM  cards;
                """;

        return jdbcTemplate.query(sql, new CardEntityRowMapper());
    }
}
