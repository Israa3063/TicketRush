package com.ticketrush.ticketrush.entity;
import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "events")
public class Event {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private LocalDateTime date;
    private String organization;
    private String description;
  //  private int totalNumberOfTickets;

    public Event() {}
    public Event(String name, LocalDateTime date, String organization, String description,
                 int totalNumberOfTickets, Set<Booking> bookings,
                 Set<OrganizerResponsibility> organizerResponsibilities,
                 Location location, Set<EventTicketType> eventTicketTypes)
    {
        this.name = name;
        this.date = date;
        this.organization = organization;
        this.description = description;
    //    this.totalNumberOfTickets = totalNumberOfTickets;
        this.bookings = bookings;
        this.organizerResponsibilities = organizerResponsibilities;
        this.location = location;
        this.eventTicketTypes = eventTicketTypes;
    }

    public Long getId() {return id;}
    public void setId(Long id) {this.id = id;}
    public String getName() {return name;}
    public void setName(String name) {this.name = name;}
    public LocalDateTime getDate() {return date;}
    public void setDate(LocalDateTime date) {this.date = date;}
    public String getOrganization() {return organization;}
    public void setOrganization(String organization) {this.organization = organization;}
    public String getDescription() {return description;}
    public void setDescription(String description) {this.description = description;}
  //  public int getTotalNumberOfTickets() {return totalNumberOfTickets;}
  //  public void setTotalNumberOfTickets(int totalNumberOfTickets) {this.totalNumberOfTickets = totalNumberOfTickets;}
    public Set<Booking> getBookings() {return bookings;}
    public void setBookings(Set<Booking> bookings) {this.bookings = bookings;}
    public Set<OrganizerResponsibility> getOrganizerResponsibilities() {return organizerResponsibilities;}
    public void setOrganizerResponsibilities(Set<OrganizerResponsibility> organizerResponsibilities) {this.organizerResponsibilities = organizerResponsibilities;}
    public Location getLocation() {return location;}
    public void setLocation(Location location) {this.location = location;}
    public Set<EventTicketType> getEventTicketTypes() {return eventTicketTypes;}
    public void setEventTicketTypes(Set<EventTicketType> eventTicketTypes) {this.eventTicketTypes = eventTicketTypes;}

    @OneToMany(mappedBy = "event")
    private Set<Booking> bookings = new HashSet<>();
    @OneToMany(mappedBy = "event")
    private Set<OrganizerResponsibility> organizerResponsibilities = new HashSet<>();
    @ManyToOne
    @JoinColumn(name = "location_id")
    private Location location;
    @OneToMany(mappedBy = "event")
    private Set<EventTicketType> eventTicketTypes = new HashSet<>();



}
