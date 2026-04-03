package com.zorvyn.finance.controller;

import com.zorvyn.finance.model.DashboardSummary;
import com.zorvyn.finance.model.Transaction;
import com.zorvyn.finance.repository.TransactionRepository;
import com.zorvyn.finance.service.FinanceService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/finance")
public class FinanceController {

    private final TransactionRepository repository;
    private final FinanceService service;

    public FinanceController(TransactionRepository repository, FinanceService service) {
        this.repository = repository;
        this.service = service;
    }

    @GetMapping("/summary")
    @PreAuthorize("hasAnyRole('VIEWER', 'ANALYST', 'ADMIN')")
    public DashboardSummary getSummary() {
        return service.getSummary();
    }

    @GetMapping("/transactions")
    @PreAuthorize("hasAnyRole('ANALYST', 'ADMIN')")
    public List<Transaction> getAll() {
        return repository.findAll();
    }

    @PostMapping("/transactions")
    @PreAuthorize("hasRole('ADMIN')")
    public Transaction create(@RequestBody Transaction t) {
        return repository.save(t);
    }
}
