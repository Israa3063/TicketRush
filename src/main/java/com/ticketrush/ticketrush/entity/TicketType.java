package com.ticketrush.ticketrush.entity;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "ticket_types")
public class TicketType {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    public TicketType() {}
    public TicketType(String name , Set<EventTicketType> eventTicketTypes, Set<BookingTicketType> bookingTicketTypes) {
        this.name = name;
        this.eventTicketTypes = eventTicketTypes;
        this.bookingTicketTypes = bookingTicketTypes;
    }
    public Long getId() {return id;}
    public void setId(Long id) {this.id = id;}
    public String getName() {return name;}
    public void setName(String name) {this.name = name;}
    public Set<EventTicketType> getEventTicketTypes() {return eventTicketTypes;}
    public void setEventTicketTypes(Set<EventTicketType> eventTicketTypes) {this.eventTicketTypes = eventTicketTypes;}
    public Set<BookingTicketType> getBookingTicketTypes() {return bookingTicketTypes;}
    public void setBookingTicketTypes(Set<BookingTicketType> bookingTicketTypes) {this.bookingTicketTypes = bookingTicketTypes;}
    @OneToMany(mappedBy = "ticketType")
    private Set<EventTicketType> eventTicketTypes = new HashSet<>();
    @OneToMany(mappedBy = "ticketType")
    private Set<BookingTicketType> bookingTicketTypes = new HashSet<>();

}
