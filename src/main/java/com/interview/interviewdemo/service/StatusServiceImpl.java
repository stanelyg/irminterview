package com.interview.interviewdemo.service;

import com.interview.interviewdemo.dao.TicketStatusRepository;
import com.interview.interviewdemo.entity.TicketPriority;
import com.interview.interviewdemo.entity.TicketStatus;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
@Service
public class StatusServiceImpl implements  StatusService{
    private TicketStatusRepository ticketStatusRepository;

    public StatusServiceImpl(TicketStatusRepository ticketStatusRepository) {
        this.ticketStatusRepository = ticketStatusRepository;
    }

    @Override
    public List<TicketStatus> findAll() {
        return ticketStatusRepository.findAll();
    }

    @Override
    public TicketStatus findById(int theId) {
        Optional<TicketStatus> result = ticketStatusRepository.findById(theId);

        TicketStatus theStatus = null;

        if (result.isPresent()) {
            theStatus = result.get();
        }
        else {
            // we didn't find the employee
            throw new RuntimeException("Did not find Department id - " + theId);
        }

        return theStatus;
    }
}
