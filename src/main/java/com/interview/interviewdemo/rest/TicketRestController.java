package com.interview.interviewdemo.rest;

import com.interview.interviewdemo.entity.Ticket;
import com.interview.interviewdemo.service.TicketService;
import org.hibernate.mapping.Map;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
public class TicketRestController {
     private TicketService ticketService;

    public TicketRestController(TicketService ticketService) {
        this.ticketService = ticketService;
    }

    @GetMapping("/tickets")
    public List<Ticket> findAll() {
        return ticketService.findAll();
    }
    @GetMapping("/tickets/{ticketId}")
    public Ticket getEmployee(@PathVariable int ticketId) {

        Ticket theTicket = ticketService.findById(ticketId);

        if (theTicket == null) {
            throw new RuntimeException("Ticket id not found - " + ticketId);
        }

        return theTicket;
    }
    @PostMapping("/tickets")
    public  Ticket addTicket(@RequestBody Ticket theTicket)
    {
        return ticketService.save(theTicket);
    }
    @PutMapping("/tickets")
    public  Ticket updateEmployee (@RequestBody Ticket theEmployee)
    {
        return ticketService.save(theEmployee);
    }

    @PatchMapping("/tickets/{ticketId}")
    public  Ticket patchEmployee(@PathVariable int ticketId)
    {

        Ticket theTicket =ticketService.findById(ticketId);
//

        //check that the id isn't included in the patchpayload
        return  null;
    }

}
