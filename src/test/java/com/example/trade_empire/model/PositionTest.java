package com.example.trade_empire.model;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;

class PositionTest {

    @Test
    void montantEstPrixFoisQuantite() {
        Position position = new Position(null, "AIR", new BigDecimal("120.50"), 5, "user");
        BigDecimal resultat = position.montant();
        assertThat(resultat).isEqualByComparingTo(new BigDecimal("602.50"));
    }

    @Test
    void montantAvecQuantiteNulleEstZero() {
        Position position = new Position(null, "AIR", new BigDecimal("120.50"), 0, "user");
        BigDecimal resultat = position.montant();
        assertThat(resultat).isEqualByComparingTo(BigDecimal.ZERO);
    }
}