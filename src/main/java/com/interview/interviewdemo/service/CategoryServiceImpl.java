package com.interview.interviewdemo.service;

import com.interview.interviewdemo.dao.TicketCategoryRepository;
import com.interview.interviewdemo.entity.TicketCategory;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
@Service
public class CategoryServiceImpl  implements  CategoryService{
    private TicketCategoryRepository ticketCategoryRepository;

    public CategoryServiceImpl(TicketCategoryRepository ticketCategoryRepository) {
        this.ticketCategoryRepository = ticketCategoryRepository;
    }

    @Override
    public List<TicketCategory> findAll() {
        return ticketCategoryRepository.findAll();
    }

    @Override
    public TicketCategory findById(int theId) {

        Optional<TicketCategory> result = ticketCategoryRepository.findById(theId);

        TicketCategory theCategory = null;

        if (result.isPresent()) {
            theCategory = result.get();
        }
        else {
            // we didn't find the employee
            throw new RuntimeException("Did not find Department id - " + theId);
        }

        return theCategory;
    }
}
