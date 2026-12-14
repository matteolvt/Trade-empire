package com.example.trade_empire.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;

import java.math.BigDecimal;

@Entity
public class Position {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String symbole;

    private BigDecimal prixAchat;

    private int quantite;

    private String owner;

    public Position() {
    }

    public Position(Long id, String symbole, BigDecimal prixAchat, int quantite, String owner) {
        this.id = id;
        this.symbole = symbole;
        this.prixAchat = prixAchat;
        this.quantite = quantite;
        this.owner = owner;
    }

    public Long getId() {return id;}
    public String getSymbole() {return symbole;}
    public BigDecimal getPrixAchat() {return prixAchat;}
    public int getQuantite() {return quantite;}
    public String getOwner() {return owner;}
    public void setId(Long id) {this.id = id;}

    public void setSymbole(String symbole) {this.symbole = symbole;}
    public void setPrixAchat(BigDecimal prixAchat) {this.prixAchat = prixAchat;}
    public void setQuantite(int quantite) {this.quantite = quantite;}

    public BigDecimal montant() {
        return prixAchat.multiply(BigDecimal.valueOf(quantite));
    }
}

