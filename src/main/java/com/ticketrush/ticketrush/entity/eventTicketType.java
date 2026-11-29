package com.ticketrush.ticketrush.entity;
import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "event_ticketTypes",uniqueConstraints = @UniqueConstraint(columnNames = {"event_id","ticketType_id"}))
public class eventTicketType {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private BigDecimal ticketPrice;
    private int numberOfTickets;

    public eventTicketType(BigDecimal ticketPrice, Event event, Ticket_Type ticketType, int numberOfTickets) {
        this.ticketPrice = ticketPrice;
        this.event = event;
        this.ticketType = ticketType;
        this.numberOfTickets = numberOfTickets;
    }
    public eventTicketType() {}
    public Long getId() {return id;}
    public void setId(Long id) {this.id = id;}
    public BigDecimal getTicketPrice() {return ticketPrice;}
    public void setTicketPrice(BigDecimal ticketPrice) {this.ticketPrice = ticketPrice;}
    public int getNumberOfTickets() {return numberOfTickets;}
    public void setNumberOfTickets(int numberOfTickets) {this.numberOfTickets = numberOfTickets;}
    public Event getEvent() {return event;}
    public void setEvent(Event event) {this.event = event;}
    public Ticket_Type getTicketType() {return ticketType;}
    public void setTicketType(Ticket_Type ticketType) {this.ticketType = ticketType;}


    @ManyToOne
    @JoinColumn(name = "event_id")
    private Event event;
    @ManyToOne
    @JoinColumn(name = "ticketType_id")
    private Ticket_Type ticketType;
}
