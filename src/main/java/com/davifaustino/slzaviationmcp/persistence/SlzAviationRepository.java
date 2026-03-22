package com.davifaustino.slzaviationmcp.persistence;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SlzAviationRepository extends JpaRepository<FlightsEntity, Long> {
}
