package com.ticketrush.ticketrush.entity;

import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity
@Table(name = "payments")
public class Payment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String method;
    private BigDecimal amount;

    public Payment() {}
    public Payment(String method, BigDecimal amount, Booking booking) {
        this.method = method;
        this.amount = amount;
        this.booking = booking;
    }

    public Long getId() {return id;}
    public void setId(Long id) {this.id = id;}
    public String getMethod() {return method;}
    public void setMethod(String method) {this.method = method;}
    public BigDecimal getAmount() {return amount;}
    public void setAmount(BigDecimal amount) {this.amount = amount;}
    public Booking getBooking() {return booking;}
    public void setBooking(Booking booking) {this.booking = booking;}

    @OneToOne(mappedBy = "payment")
    private Booking booking;
}
