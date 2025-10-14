package com.airline.dto;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Getter
@Setter
public class FlightDTO {
    private Long id;
    private String flightNumber;
    private String airlineName;
    private String departureAirport;
    private String destinationAirport;
    private LocalDateTime departureTime;
    private LocalDateTime arrivalTime;
    private BigDecimal economyPrice;
    private BigDecimal businessPrice;
    private Integer availableEconomySeats;
    private Integer availableBusinessSeats;
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getFlightNumber() {
		return flightNumber;
	}
	public void setFlightNumber(String flightNumber) {
		this.flightNumber = flightNumber;
	}
	public String getAirlineName() {
		return airlineName;
	}
	public void setAirlineName(String airlineName) {
		this.airlineName = airlineName;
	}
	public String getDepartureAirport() {
		return departureAirport;
	}
	public void setDepartureAirport(String departureAirport) {
		this.departureAirport = departureAirport;
	}
	public String getDestinationAirport() {
		return destinationAirport;
	}
	public void setDestinationAirport(String destinationAirport) {
		this.destinationAirport = destinationAirport;
	}
	public LocalDateTime getDepartureTime() {
		return departureTime;
	}
	public void setDepartureTime(LocalDateTime departureTime) {
		this.departureTime = departureTime;
	}
	public LocalDateTime getArrivalTime() {
		return arrivalTime;
	}
	public void setArrivalTime(LocalDateTime arrivalTime) {
		this.arrivalTime = arrivalTime;
	}
	public BigDecimal getEconomyPrice() {
		return economyPrice;
	}
	public void setEconomyPrice(BigDecimal economyPrice) {
		this.economyPrice = economyPrice;
	}
	public BigDecimal getBusinessPrice() {
		return businessPrice;
	}
	public void setBusinessPrice(BigDecimal businessPrice) {
		this.businessPrice = businessPrice;
	}
	public Integer getAvailableEconomySeats() {
		return availableEconomySeats;
	}
	public void setAvailableEconomySeats(Integer availableEconomySeats) {
		this.availableEconomySeats = availableEconomySeats;
	}
	public Integer getAvailableBusinessSeats() {
		return availableBusinessSeats;
	}
	public void setAvailableBusinessSeats(Integer availableBusinessSeats) {
		this.availableBusinessSeats = availableBusinessSeats;
	}
}