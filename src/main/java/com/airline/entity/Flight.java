package com.airline.entity;

import lombok.Data;
import javax.persistence.*;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "flights")
@Data
public class Flight {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@NotBlank
	@Column(name = "flight_number", unique = true)
	private String flightNumber;

	@NotBlank
	@Column(name = "airline_name")
	private String airlineName;

	@NotBlank
	@Column(name = "departure_airport")
	private String departureAirport;

	@NotBlank
	@Column(name = "destination_airport")
	private String destinationAirport;

	@NotNull
	@Column(name = "departure_time")
	private LocalDateTime departureTime;

	@NotNull
	@Column(name = "arrival_time")
	private LocalDateTime arrivalTime;

	@NotNull
	@Column(name = "economy_seats")
	private Integer economySeats;

	@NotNull
	@Column(name = "business_seats")
	private Integer businessSeats;

	@NotNull
	@Column(name = "economy_price")
	private BigDecimal economyPrice;

	@NotNull
	@Column(name = "business_price")
	private BigDecimal businessPrice;

	@Enumerated(EnumType.STRING)
	private FlightStatus status = FlightStatus.ACTIVE;

	public enum FlightStatus {
		ACTIVE, CANCELLED
	}

	// Constructors
	public Flight() {}

	public Flight(String flightNumber, String airlineName, String departureAirport, 
			String destinationAirport, LocalDateTime departureTime, LocalDateTime arrivalTime) {
		this.flightNumber = flightNumber;
		this.airlineName = airlineName;
		this.departureAirport = departureAirport;
		this.destinationAirport = destinationAirport;
		this.departureTime = departureTime;
		this.arrivalTime = arrivalTime;
	}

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

	public Integer getEconomySeats() {
		return economySeats;
	}

	public void setEconomySeats(Integer economySeats) {
		this.economySeats = economySeats;
	}

	public Integer getBusinessSeats() {
		return businessSeats;
	}

	public void setBusinessSeats(Integer businessSeats) {
		this.businessSeats = businessSeats;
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

	public FlightStatus getStatus() {
		return status;
	}

	public void setStatus(FlightStatus status) {
		this.status = status;
	}
	
	
}