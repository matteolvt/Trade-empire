package com.example.trade_empire.controller;


import com.example.trade_empire.dto.PositionDTO;
import com.example.trade_empire.model.Position;
import com.example.trade_empire.service.PositionService;
import jakarta.validation.Valid;
import org.springframework.security.core.Authentication;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

import static org.springframework.data.jpa.domain.AbstractPersistable_.id;

@RestController
@RequestMapping("/api/positions")
public class PositionController {

    private final PositionService positionService;

    public PositionController(PositionService positionService) {
        this.positionService = positionService;
    }

    @GetMapping
    public ResponseEntity<List<Position>> tous() {
        return ResponseEntity.ok(positionService.tous());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Position> parId(@PathVariable Long id) {
        Optional<Position> resultat = positionService.parId(id);
        if (resultat.isPresent()) {
            return ResponseEntity.ok(resultat.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<Position> ajouter(@Valid @RequestBody PositionDTO dto, Authentication authentication) {
        Position position = new Position(null, dto.symbole(), dto.prixAchat(), dto.quantite(), authentication.getName());
        Position enregistree = positionService.ajouter(position);
        return ResponseEntity.status(HttpStatus.CREATED).body(enregistree);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> supprimer(@PathVariable Long id) {
        boolean supprimee = positionService.supprimer(id);
        if (supprimee) {
            return  ResponseEntity.noContent().build();
        } else {
            return  ResponseEntity.notFound().build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<Position> modifier(@PathVariable Long id, @Valid @RequestBody PositionDTO dto) {
        Optional<Position> resultat = positionService.modifier(id, dto.symbole(), dto.prixAchat(), dto.quantite());
        if (resultat.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(resultat.get());
    }

}
