package com.ticketrush.ticketrush.entity;

import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity
@Table(name = "booking_ticketTypes")
public class BookingTicketType {
    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long id;
    private int numberOfTickets;
    private BigDecimal unitPrice;
    private BigDecimal totalPrice;
    public BookingTicketType() {}
    public BookingTicketType(int numberOfTickets, BigDecimal ticketPrice, BigDecimal totalPrice, EventTicketType eventTicketType, Booking booking) {
        this.numberOfTickets = numberOfTickets;
        this.unitPrice = ticketPrice;
        this.totalPrice = totalPrice;
        this.eventTicketType = eventTicketType;
        this.booking = booking;
    }
    public Long getId() {return id;}
    public void setId(Long id) {this.id = id;}
    public int getNumberOfTickets() {return numberOfTickets;}
    public void setNumberOfTickets(int numberOfTickets) {this.numberOfTickets = numberOfTickets;}
    public BigDecimal getUnitPrice() {return unitPrice;}
    public void setUnitPrice(BigDecimal ticketPrice) {this.unitPrice = ticketPrice;}
    public BigDecimal getTotalPrice() {return totalPrice;}
    public void setTotalPrice(BigDecimal totalPrice) {this.totalPrice = totalPrice;}
    public EventTicketType getEventTicketType() {return eventTicketType;}
    public void setEventTicketType(EventTicketType eventTicketType) { this.eventTicketType = eventTicketType;}
    public Booking getBooking() {return booking;}
    public void setBooking(Booking booking) {this.booking = booking;}
    @OneToOne
    @JoinColumn(name = "eventTicketType_id")
    private EventTicketType eventTicketType;
    @ManyToOne
    @JoinColumn(name ="booking_id")
    private Booking booking;

}
