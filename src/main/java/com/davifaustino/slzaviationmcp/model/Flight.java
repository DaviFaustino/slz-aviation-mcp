package com.davifaustino.slzaviationmcp.model;

public record Flight(
    String flight_date,
    String flight_status,
    Departure departure,
    Arrival arrival,
    Airline airline) {
}
