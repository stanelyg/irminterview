package com.interview.interviewdemo.service;

import com.interview.interviewdemo.entity.TicketCategory;
import com.interview.interviewdemo.entity.TicketPriority;
import com.interview.interviewdemo.entity.TicketStatus;

import java.util.List;

public interface StatusService {
    List<TicketStatus> findAll();
    TicketStatus findById(int theId);
}
