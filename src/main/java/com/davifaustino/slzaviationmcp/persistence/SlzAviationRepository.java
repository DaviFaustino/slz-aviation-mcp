package com.davifaustino.slzaviationmcp.persistence;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.davifaustino.slzaviationmcp.enums.Direction;

@Repository
public interface SlzAviationRepository extends JpaRepository<FlightsEntity, Long> {

    Optional<FlightsEntity> findFirstByDirectionOrderByIdDesc(Direction direction);
}
