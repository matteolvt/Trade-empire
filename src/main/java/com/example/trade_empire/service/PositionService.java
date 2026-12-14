package com.example.trade_empire.service;

import com.example.trade_empire.model.Position;
import com.example.trade_empire.repository.PositionRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
public class PositionService {

    private final PositionRepository positionRepository;

    public PositionService(PositionRepository positionRepository) {
        this.positionRepository = positionRepository;
    }

    public List<Position> tous() { return positionRepository.findAll(); }

    public Optional<Position> parId(Long id) {
        return positionRepository.findById(id);
    }

    public Position ajouter(Position position) {
        return positionRepository.save(position);
    }

    public boolean supprimer(Long id) {
        if (positionRepository.existsById(id)) {
            positionRepository.deleteById(id);
            return true;
        }
        return false;
    }

    public Optional<Position> modifier(Long id, String symbole, BigDecimal prixAchat, int quantite) {
        Optional<Position> trouvee = positionRepository.findById(id);
        if (trouvee.isEmpty()) {
            return Optional.empty();
        }
        Position position = trouvee.get();
        position.setSymbole(symbole);
        position.setPrixAchat(prixAchat);
        position.setQuantite(quantite);
        return Optional.of(positionRepository.save(position));
    }
}
