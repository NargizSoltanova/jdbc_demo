package com.example.jdbc_demo.controller;

import com.example.jdbc_demo.dto.CardRequestDto;
import com.example.jdbc_demo.dto.CardResponseDto;
import com.example.jdbc_demo.dto.IncreaseBalanceRequestDto;
import com.example.jdbc_demo.dto.UpdateExpireDateRequestDto;
import com.example.jdbc_demo.service.CardService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("v1/cards")
public class CardController {
    private final CardService cardService;

    @GetMapping
    public ResponseEntity<List<CardResponseDto>> getAllCards() {
        var cards = cardService.getAllCards();
        return new ResponseEntity<>(cards, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CardResponseDto> getCardById(@PathVariable int id) {
        var card = cardService.getCardById(id);
        return new ResponseEntity<>(card, HttpStatus.OK);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public void createCard(@RequestBody CardRequestDto cardRequestDto) {
        cardService.createCard(cardRequestDto);
    }

    @PutMapping("/block/{id}")
    public ResponseEntity<Boolean> blockCard(@PathVariable int id) {
        boolean result = cardService.blockCard(id);
        return ResponseEntity.ok(result);
    }

    @PutMapping("/unblock/{id}")
    public ResponseEntity<Boolean> unblockCard(@PathVariable int id) {
        boolean result = cardService.unblockCard(id);
        return ResponseEntity.ok(result);
    }

    @PutMapping("/increaseBalance")
    public ResponseEntity<Boolean> increaseBalance(@RequestBody IncreaseBalanceRequestDto dto) {
        boolean result = cardService.increaseBalance(dto.getId(), dto.getAmount());
        return ResponseEntity.ok(result);
    }

    @PutMapping("/updateExpireDate")
    public ResponseEntity<Boolean> updateExpireDate(@RequestBody UpdateExpireDateRequestDto dto) {
        boolean result = cardService.updateExpireDate(dto.getId(),dto.getExpireDate());
        return ResponseEntity.ok(result);
    }
}