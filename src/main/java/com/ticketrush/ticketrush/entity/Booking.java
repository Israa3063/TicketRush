package com.ticketrush.ticketrush.entity;

import jakarta.persistence.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "bookings", uniqueConstraints = @UniqueConstraint(columnNames = {"user_id","event_id"}))
public class Booking {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long Id;
    public Booking() {}
    public Booking(User user, Event event, Payment payment, Set<BookingTicketType> bookingTicketTypes) {
        this.user = user;
        this.event = event;
        this.payment = payment;
        this.bookingTicketTypes = bookingTicketTypes;
    }
    public Long getId() {return Id;}
    public void setId(Long id) {Id = id;}
    public User getUser() {return user;}
    public void setUser(User user) {this.user = user;}
    public Event getEvent() {return event;}
    public void setEvent(Event event) {this.event = event;}
    public Payment getPayment() {return payment;}
    public void setPayment(Payment payment) {this.payment = payment;}
    public Set<BookingTicketType> getBookingTicketTypes() {return bookingTicketTypes;}
    public void setBookingTicketTypes(Set<BookingTicketType> bookingTicketTypes) {this.bookingTicketTypes = bookingTicketTypes;}

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user ;
    @ManyToOne
    @JoinColumn(name = "event_id")
    private Event event ;
    @OneToOne
    @JoinColumn(name = "payment_id")
    private Payment payment;
    @OneToMany(mappedBy = "booking")
    private Set<BookingTicketType> bookingTicketTypes = new HashSet<>();




}
