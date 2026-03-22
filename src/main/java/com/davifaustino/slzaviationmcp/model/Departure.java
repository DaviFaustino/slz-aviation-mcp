package com.davifaustino.slzaviationmcp.model;

public record Departure(
    String airport,
    String timezone,
    String iata,
    String icao,
    String terminal,
    String gate,
    Long delay,
    String scheduled,
    String estimated,
    String actual,
    String estimated_runaway,
    String actual_runaway,
    String baggage) {
}
