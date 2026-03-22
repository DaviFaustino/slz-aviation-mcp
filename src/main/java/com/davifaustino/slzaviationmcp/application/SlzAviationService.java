package com.davifaustino.slzaviationmcp.application;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.sql.Timestamp;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;
import org.springframework.util.StreamUtils;

import com.davifaustino.slzaviationmcp.enums.Direction;
import com.davifaustino.slzaviationmcp.enums.Status;
import com.davifaustino.slzaviationmcp.model.Flight;
import com.davifaustino.slzaviationmcp.persistence.FlightsEntity;
import com.davifaustino.slzaviationmcp.persistence.SlzAviationRepository;

import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

@Service
public class SlzAviationService {

    @Autowired
    private SlzAviationRepository repository;
    @Autowired
    private ObjectMapper objectMapper;
    private final Long thirtyMinutesMillis = 1000l * 60 * 30;

    @Value("classpath:departing-flights.txt")
    private Resource refreshedDepartingFlightsResource;
    @Value("classpath:arriving-flights.txt")
    private Resource refreshedArrivingFlightsResource;

    public List<Flight> getFlightsByStatus(Status status, Direction direction) throws IOException {
        handleFlightsUpdate(direction);
        var flightsOpt = repository.findFirstByDirectionOrderByIdDesc(direction);
        var flights = flightsOpt.orElse(null);

        return objectMapper.readValue(flights.getFlights(), new TypeReference<List<Flight>>() {}).stream()
                                .filter(flight -> flight.flight_status().equals(status.toString().toLowerCase()))
                                // add day filter
                                .toList();
    }

    public Integer getTotalFlights(Direction direction) throws IOException {
        handleFlightsUpdate(direction);
        var flightsOpt = repository.findFirstByDirectionOrderByIdDesc(direction);
        var flights = flightsOpt.orElse(null);
        // add day filter
        return objectMapper.readValue(flights.getFlights(), new TypeReference<List<Flight>>() {}).size();
    }

    private void handleFlightsUpdate(Direction direction) throws IOException {
        var flightsOpt = repository.findFirstByDirectionOrderByIdDesc(direction);

        if (flightsOpt.isPresent()) {
            var lastUpdate = flightsOpt.get().getUpdateTime();
            var limitLastUpdate = new Timestamp(System.currentTimeMillis() - thirtyMinutesMillis);

            if (lastUpdate.after(limitLastUpdate)) return;
        }

        String newFlights;
        if (direction.equals(Direction.ARRIVING)) {
            newFlights = StreamUtils.copyToString(refreshedArrivingFlightsResource.getInputStream(), StandardCharsets.UTF_8);
        } else {
            newFlights = StreamUtils.copyToString(refreshedDepartingFlightsResource.getInputStream(), StandardCharsets.UTF_8);
        }

        repository.save(new FlightsEntity(direction, newFlights));
    }
}
