package com.interview.interviewdemo.dao;

import com.interview.interviewdemo.entity.TicketStatus;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TicketStatusRepository extends JpaRepository<TicketStatus,Integer> {
}
