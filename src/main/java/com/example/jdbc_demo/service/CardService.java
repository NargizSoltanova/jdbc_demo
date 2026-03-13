package com.example.jdbc_demo.service;

import com.example.jdbc_demo.dto.CardRequestDto;
import com.example.jdbc_demo.dto.CardResponseDto;
import com.example.jdbc_demo.entities.CardEntity;
import com.example.jdbc_demo.repository.CardRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CardService {
    private final CardRepository cardRepository;

    public List<CardResponseDto> getAllCards(){
        var cards = cardRepository.getAllCards();
        return cards
                .stream()
                .map(x -> CardResponseDto
                        .builder()
                        .id(x.getId())
                        .pan(x.getPan())
                        .cvv(x.getCvv())
                        .expiryDate(x.getExpiryDate())
                        .balance(x.getBalance())
                        .status(x.getStatus())
                        .holderName(x.getHolderName())
                        .build())
                .toList();
    }

    public CardResponseDto getCardById(int id){
        var card = cardRepository.getCardById(id);
        if (card == null) return null;

        return CardResponseDto.builder()
                .id(card.getId())
                .pan(card.getPan())
                .cvv(card.getCvv())
                .expiryDate(card.getExpiryDate())
                .balance(card.getBalance())
                .status(card.getStatus())
                .holderName(card.getHolderName())
                .build();
    }

    public boolean updateExpireDate(int id, Date expireDate){
        return cardRepository.updateExpireDate(id, expireDate);
    }

    public boolean unblockCard(int id){
        return cardRepository.unblockCard(id);
    }

    public boolean blockCard(int id){
        return cardRepository.blockCard(id);
    }

    public boolean increaseBalance(int id,  BigDecimal amount){
        return  cardRepository.increaseBalance(id, amount);
    }

    public boolean createCard(CardRequestDto cardRequestDto){
        var card = CardEntity.builder()
                .balance(cardRequestDto.getBalance())
                .expiryDate(cardRequestDto.getExpiryDate())
                .pan(cardRequestDto.getPan())
                .cvv(cardRequestDto.getCvv())
                .holderName(cardRequestDto.getHolderName())
                .build();

        return cardRepository.createCard(card);
    }
}
