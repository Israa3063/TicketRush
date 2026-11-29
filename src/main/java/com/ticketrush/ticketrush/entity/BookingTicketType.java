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
    private BigDecimal totalPrice;

    public BookingTicketType() {}
    public BookingTicketType(int numberOfTickets, BigDecimal totalPrice, Ticket_Type ticketType, Booking booking) {
        this.numberOfTickets = numberOfTickets;
        this.totalPrice = totalPrice;
        this.ticketType = ticketType;
        this.booking = booking;
    }

    public Long getId() {return id;}
    public void setId(Long id) {this.id = id;}
    public int getNumberOfTickets() {return numberOfTickets;}
    public void setNumberOfTickets(int numberOfTickets) {this.numberOfTickets = numberOfTickets;}
    public BigDecimal getTotalPrice() {return totalPrice;}
    public void setTotalPrice(BigDecimal totalPrice) {this.totalPrice = totalPrice;}
    public Ticket_Type getTicketType() {return ticketType;}
    public void setTicketType(Ticket_Type ticketType) {this.ticketType = ticketType;}
    public Booking getBooking() {return booking;}
    public void setBooking(Booking booking) {this.booking = booking;}

    @ManyToOne
    @JoinColumn(name = "ticketType_id")
    private Ticket_Type ticketType;
    @ManyToOne
    @JoinColumn(name ="booking_id")
    private Booking booking;

}
