package com.ticketrush.ticketrush.entity;
import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "ticket_types")
public class Ticket_Type {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;

    public Ticket_Type() {}
    public Ticket_Type(String name, Set<eventTicketType> eventTicketTypes, Set<BookingTicketType> bookingTicketTypes) {
        this.name = name;
        this.eventTicketTypes = eventTicketTypes;
        this.bookingTicketTypes = bookingTicketTypes;
    }

    public Long getId() {return id;}
    public void setId(Long id) {this.id = id;}
    public String getName() {return name;}
    public void setName(String name) {this.name = name;}
    public Set<eventTicketType> getEventTicketTypes() {return eventTicketTypes;}
    public void setEventTicketTypes(Set<eventTicketType> eventTicketTypes) {this.eventTicketTypes = eventTicketTypes;}
    public Set<BookingTicketType> getBookingTicketTypes() {return bookingTicketTypes;}
    public void setBookingTicketTypes(Set<BookingTicketType> bookingTicketTypes) {this.bookingTicketTypes = bookingTicketTypes;}

    @OneToMany(mappedBy = "ticketType")
    private Set<eventTicketType> eventTicketTypes = new HashSet<>();
    @OneToMany(mappedBy = "ticketType")
    private Set<BookingTicketType> bookingTicketTypes = new HashSet<>();

}
