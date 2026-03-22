package com.davifaustino.slzaviationmcp.persistence;

import java.sql.Timestamp;

import org.hibernate.annotations.CreationTimestamp;

import com.davifaustino.slzaviationmcp.enums.Direction;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
public class FlightsEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Long id;

    @Enumerated(EnumType.STRING)
    private Direction direction;

    @CreationTimestamp
    private Timestamp updateTime;

    @Lob
    @Column(columnDefinition = "TEXT")
    private String flights;

    public FlightsEntity(Direction direction, String flights) {
        this.direction = direction;
        this.flights = flights;
    }
}
