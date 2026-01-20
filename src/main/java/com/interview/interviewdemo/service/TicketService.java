package com.interview.interviewdemo.service;

import com.interview.interviewdemo.entity.Ticket;

import java.util.List;

public interface TicketService {
    List<Ticket> findAll();
    Ticket findById(int id);
    Ticket save(Ticket theEmployee);
}
