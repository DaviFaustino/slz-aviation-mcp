package com.davifaustino.slzaviationmcp.application;

import java.io.IOException;
import java.util.List;

import org.springframework.ai.mcp.annotation.McpTool;
import org.springframework.ai.mcp.annotation.McpToolParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.davifaustino.slzaviationmcp.enums.Direction;
import com.davifaustino.slzaviationmcp.enums.Status;
import com.davifaustino.slzaviationmcp.model.Flight;

@Component
public class SlzAviationTools {

    @Autowired
    private SlzAviationService slzAviationService;

    @McpTool(name = "departing-flights-get-by-status", description = "Get the flights scheduled to depart today from the city of São Luís in the state of Maranhão in Brazil by flight status")
    public List<Flight> getDepartingFlightsByStatus(
            @McpToolParam(description = "The flight status (SCHEDULED, ACTIVE or LANDED)")
            Status status) throws IOException {

        return slzAviationService.getFlightsByStatus(status, Direction.DEPARTING);
    }

    @McpTool(name = "arriving-flights-get-by-status", description = "Get the flights scheduled to arrive today in the city of São Luís in the state of Maranhão in Brazil by flight status")
    public List<Flight> getArrivingFlightsByStatus(
            @McpToolParam(description = "The flight status (SCHEDULED, ACTIVE or LANDED)")
            Status status) throws IOException {

        return slzAviationService.getFlightsByStatus(status, Direction.ARRIVING);
    }

    @McpTool(name = "total-departing-flights-get", description = "Get the total flights scheduled to depart today from the city of São Luís in the state of Maranhão in Brazil")
    public String getTotalDepartingFlights() throws IOException {
        var total = slzAviationService.getTotalFlights(Direction.DEPARTING);

        return String.format("The today's total departing flights from the city of São Luís in the state of Maranhão in Brazil is %d.", total);
    }

    @McpTool(name = "total-arriving-flights-get", description = "Get the total flights scheduled to arrive today in the city of São Luís in the state of Maranhão in Brazil")
    public String getTotalArrivingFlights() throws IOException {
        var total = slzAviationService.getTotalFlights(Direction.DEPARTING);

        return String.format("The today's total arriving flights from the city of São Luís in the state of Maranhão in Brazil is %d.", total);
    }
}
