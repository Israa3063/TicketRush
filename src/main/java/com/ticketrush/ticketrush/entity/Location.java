package com.ticketrush.ticketrush.entity;
import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name="locations")
public class Location {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    public Location() {}
    public Location(String name, Set<Event> events) {
        this.name = name;
        this.events = events;
    }
    public String getName() {return name;}
    public void setName(String name) {this.name = name;}
    public Long getId() {return id;}
    public void setId(Long id) {this.id = id;}
    public Set<Event> getEvents() {return events;}
    public void setEvents(Set<Event> events) {this.events = events;}

    @OneToMany(mappedBy = "location")
    private Set<Event> events = new HashSet<>();

}
