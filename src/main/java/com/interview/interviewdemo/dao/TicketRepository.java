package com.interview.interviewdemo.dao;

import com.interview.interviewdemo.entity.Ticket;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TicketRepository  extends JpaRepository<Ticket,Integer> {
}
