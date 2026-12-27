package com.umc.study.controller;

import com.umc.study.service.RentalService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.Map;

@RestController
@RequestMapping("/rentals")
@RequiredArgsConstructor
public class RentalController {

    private final RentalService rentalService;

    public record RentalRequest(Long userId, Long bookId) {}

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Map<String, Object> createRental(
            @RequestBody RentalRequest body) {

        if (body.userId() == null || body.bookId() == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "userId and bookId are required"
            );
        }

        rentalService.createRental(
                body.userId(),
                body.bookId()
        );

        return Map.of(
                "message", "Rental created successfully",
                "userId", body.userId(),
                "bookId", body.bookId()
        );
    }
}