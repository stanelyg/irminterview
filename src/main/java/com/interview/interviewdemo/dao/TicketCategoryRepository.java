package com.interview.interviewdemo.dao;

import com.interview.interviewdemo.entity.TicketCategory;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TicketCategoryRepository  extends JpaRepository<TicketCategory ,Integer> {
}
