package com.ticketrush.ticketrush.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "organizer_responsibilities", uniqueConstraints = @UniqueConstraint(columnNames = {"user_id","event_id","name"}))
public class OrganizerResponsibility {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    public OrganizerResponsibility() {}
    public OrganizerResponsibility(String name, User user, Event event) {
        this.name = name;
        this.user = user;
        this.event = event;
    }
    public Long getId() {return id;}
    public void setId(Long id) {this.id = id;}
    public String getName() {return name;}
    public void setName(String name) {this.name = name;}
    public User getUser() {return user;}
    public void setUser(User user) {this.user = user;}
    public Event getEvent() {return event;}
    public void setEvent(Event event) {this.event = event;}

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;
    @ManyToOne
    @JoinColumn(name = "event_id")
    private Event event;



}
