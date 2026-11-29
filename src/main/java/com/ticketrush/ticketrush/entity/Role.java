package com.ticketrush.ticketrush.entity;

import jakarta.persistence.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name ="roles")
public class Role {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;

    public Role() {}
    public Role(String name) {this.name = name;}

    public Long getId() {return id;}
    public void setId(Long id) {this.id = id;}
    public String getRole() {return name;}
    public void setRole(String name) {this.name = name;}

    @OneToMany(mappedBy = "role")
    private Set<UserRole> userRoles = new HashSet<>();
}
