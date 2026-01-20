package com.interview.interviewdemo.service;


import com.interview.interviewdemo.entity.TicketCategory;

import java.util.List;

public interface CategoryService {
    List<TicketCategory> findAll();
    TicketCategory findById(int theId);
}
