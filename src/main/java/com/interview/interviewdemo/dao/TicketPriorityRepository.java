package com.interview.interviewdemo.dao;

import com.interview.interviewdemo.entity.TicketPriority;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TicketPriorityRepository  extends JpaRepository<TicketPriority,Integer> {
}
