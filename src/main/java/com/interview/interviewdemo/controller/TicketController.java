package com.interview.interviewdemo.controller;

import com.interview.interviewdemo.entity.Ticket;
import com.interview.interviewdemo.entity.TicketCategory;
import com.interview.interviewdemo.entity.TicketPriority;
import com.interview.interviewdemo.service.CategoryService;
import com.interview.interviewdemo.service.PriorityService;
import com.interview.interviewdemo.service.StatusService;
import com.interview.interviewdemo.service.TicketService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@Controller
@RequestMapping("/tickets")
public class TicketController {

    private TicketService ticketService;
    private CategoryService categoryService;
    private PriorityService priorityService;
    private StatusService statusService;

    public TicketController(TicketService ticketService, CategoryService categoryService, PriorityService priorityService, StatusService statusService) {
        this.ticketService = ticketService;
        this.categoryService = categoryService;
        this.priorityService = priorityService;
        this.statusService = statusService;
    }
    @GetMapping("/list")
    public String listEmployees(Model theModel)
    {
        //get the employee from the db
        List<Ticket> theTickets = ticketService.findAll();
        theModel.addAttribute("tickets",theTickets);

        return  "tickets/ticket-list";

    }

    @GetMapping("/ticketform")
    public String showFormForAdd(Model theModel) {

        // create model attribute to bind form data
        Ticket theTicket = new Ticket();

        theModel.addAttribute("ticket", theTicket);
        theModel.addAttribute("categories", categoryService.findAll());
        theModel.addAttribute("priorities", priorityService.findAll());
        theModel.addAttribute("statuses", statusService.findAll());

        return "tickets/ticket-form";
    }

    @PostMapping("/save")
    public String saveEmployee(@ModelAttribute("employee") Ticket theTicket, @RequestParam("category.id") int catId,@RequestParam("priority.id") int priId ) {


        TicketCategory category = categoryService
                .findById(catId);
        theTicket.setCategory(category);
        TicketPriority priority =priorityService.findById(priId);
        theTicket.setPriority(priority);
        theTicket.setCreatedAt(LocalDateTime.now());
        ticketService.save(theTicket);

        // use a redirect to prevent duplicate submissions
        return "redirect:/tickets/list";
    }
}
