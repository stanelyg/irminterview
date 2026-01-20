package com.interview.interviewdemo.service;

import com.interview.interviewdemo.dao.TicketPriorityRepository;
import com.interview.interviewdemo.entity.TicketCategory;
import com.interview.interviewdemo.entity.TicketPriority;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
@Service
public class PriorityServiceImpl implements  PriorityService{

    private TicketPriorityRepository ticketPriorityRepository;

    public PriorityServiceImpl(TicketPriorityRepository ticketPriorityRepository) {
        this.ticketPriorityRepository = ticketPriorityRepository;
    }


    @Override
    public List<TicketPriority> findAll() {
        return ticketPriorityRepository.findAll();
    }

    @Override
    public TicketPriority findById(int theId) {
        Optional<TicketPriority> result = ticketPriorityRepository.findById(theId);

        TicketPriority thePriority = null;

        if (result.isPresent()) {
            thePriority = result.get();
        }
        else {
            // we didn't find the employee
            throw new RuntimeException("Did not find Department id - " + theId);
        }

        return thePriority;
    }
}
