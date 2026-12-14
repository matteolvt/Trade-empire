package com.example.trade_empire.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

public record PositionDTO (
    @NotBlank String symbole,
    @NotNull @Positive BigDecimal prixAchat,
    @Min(1) int quantite
    ) {

}
