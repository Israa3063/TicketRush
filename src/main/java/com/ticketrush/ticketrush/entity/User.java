package com.ticketrush.ticketrush.entity;
import jakarta.persistence.*;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
@Entity
@Table(name = "users",uniqueConstraints = @UniqueConstraint(columnNames = "email"))
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String email;
    private String phoneNumber;
    private String password;
    public User() {}
    public User(String name, String email, String phoneNumber, String password, Set<Booking> bookings, Set<UserRole> userRoles, Set<OrganizerResponsibility> organizerResponsibilities) {
        this.name = name;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.password = password;
        this.bookings = bookings;
        this.userRoles = userRoles;
        this.organizerResponsibilities = organizerResponsibilities;
    }
    public Long getId() {return id;}
    public void setId(Long id) {this.id = id;}
    public String getName() {return name;}
    public void setName(String name) {this.name = name;}
    public String getEmail() {return email;}
    public void setEmail(String email) {this.email = email;}
    public String getPhoneNumber() {return phoneNumber;}
    public void setPhoneNumber(String phoneNumber) {this.phoneNumber = phoneNumber;}
    public String getPassword() {return password;}
    public void setPassword(String password) {this.password = password;}
    public Set<Booking> getBookings() {return bookings;}
    public void setBookings(Set<Booking> bookings) {this.bookings = bookings;}
    public Set<UserRole> getUserRoles() {return userRoles;}
    public void setUserRoles(Set<UserRole> userRoles) {this.userRoles = userRoles;}
    public Set<OrganizerResponsibility> getOrganizerResponsibilities() {return organizerResponsibilities;}
    public void setOrganizerResponsibilities(Set<OrganizerResponsibility> organizerResponsibilities) {this.organizerResponsibilities = organizerResponsibilities;}
    @OneToMany(mappedBy = "user")
    private Set<Booking> bookings = new HashSet<>();
    @OneToMany(mappedBy = "user")
    private Set<UserRole> userRoles = new HashSet<>();
    @OneToMany(mappedBy = "user")
    private Set<OrganizerResponsibility> organizerResponsibilities = new HashSet<>();

}
