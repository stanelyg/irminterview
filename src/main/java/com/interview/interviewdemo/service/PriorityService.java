package com.interview.interviewdemo.service;

import com.interview.interviewdemo.entity.TicketCategory;
import com.interview.interviewdemo.entity.TicketPriority;

import java.util.List;

public interface PriorityService {
    List<TicketPriority> findAll();
    TicketPriority findById(int theId);
}
