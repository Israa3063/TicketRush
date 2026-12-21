package com.ticketrush.ticketrush.entity;
import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "event_ticketTypes",uniqueConstraints = @UniqueConstraint(columnNames = {"event_id","ticketType_id"}))
public class EventTicketType {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private BigDecimal ticketPrice;
    private int numberOfTickets;

    public EventTicketType(BigDecimal ticketPrice, Event event, TicketType ticketType, int numberOfTickets) {
        this.ticketPrice = ticketPrice;
        this.event = event;
        this.ticketType = ticketType;
        this.numberOfTickets = numberOfTickets;
    }
    public EventTicketType() {}
    public Long getId() {return id;}
    public void setId(Long id) {this.id = id;}
    public BigDecimal getTicketPrice() {return ticketPrice;}
    public void setTicketPrice(BigDecimal ticketPrice) {this.ticketPrice = ticketPrice;}
    public int getNumberOfTickets() {return numberOfTickets;}
    public void setNumberOfTickets(int numberOfTickets) {this.numberOfTickets = numberOfTickets;}
    public Event getEvent() {return event;}
    public void setEvent(Event event) {this.event = event;}
    public TicketType getTicketType() {return ticketType;}
    public void setTicketType(TicketType ticketType) {this.ticketType = ticketType;}


    @ManyToOne
    @JoinColumn(name = "event_id")
    private Event event;
    @ManyToOne
    @JoinColumn(name = "ticketType_id")
    private TicketType ticketType;
}
