package com.interview.interviewdemo.entity;

import jakarta.persistence.*;
@Entity
@Table(name="ticket_priority")
public class TicketPriority {

    @Id
    private Integer id;

    @Column(length = 45)
    private String name;

    public TicketPriority() {}

    public TicketPriority(Integer id, String name) {
        this.id = id;
        this.name = name;
    }

    // Getters & Setters
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Priority{" +
                "id=" + id +
                ", name='" + name + '\'' +
                '}';
    }
}
