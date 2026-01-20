package com.interview.interviewdemo.service;

import com.interview.interviewdemo.dao.TicketRepository;
import com.interview.interviewdemo.entity.Ticket;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
@Service
public class TicketServiceImpl  implements  TicketService{
    private TicketRepository ticketRepository;

    public TicketServiceImpl(TicketRepository ticketRepository) {
        this.ticketRepository = ticketRepository;
    }

    @Override
    public List<Ticket> findAll() {
        return ticketRepository.findAll();
    }

    @Override
    public Ticket findById(int id) {
        Optional<Ticket> result = ticketRepository.findById(id);

        Ticket theTicket = null;

        if (result.isPresent()) {
            theTicket = result.get();
        }
        else {
            // we didn't find the employee
            throw new RuntimeException("Did not find employee id - " + id);
        }

        return theTicket;
    }

    @Override
    public Ticket save(Ticket theEmployee) {
        return ticketRepository.save(theEmployee);
    }
}
