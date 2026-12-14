package com.example.trade_empire.repository;

import com.example.trade_empire.model.Position;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PositionRepository extends JpaRepository<Position, Long> {

}
