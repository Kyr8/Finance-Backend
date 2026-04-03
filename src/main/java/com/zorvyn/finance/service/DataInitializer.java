package com.zorvyn.finance.service;

import com.zorvyn.finance.model.Transaction;
import com.zorvyn.finance.model.TransactionType;
import com.zorvyn.finance.repository.TransactionRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import java.time.LocalDate;

@Component
public class DataInitializer implements CommandLineRunner {
    private final TransactionRepository repository;

    public DataInitializer(TransactionRepository repository) { this.repository = repository; }

    @Override
    public void run(String... args) {
        if (repository.count() == 0) {
            Transaction t1 = new Transaction();
            t1.setAmount(5000.0);
            t1.setCategory("Salary");
            t1.setType(TransactionType.INCOME);
            t1.setDate(LocalDate.now());

            Transaction t2 = new Transaction();
            t2.setAmount(1500.0);
            t2.setCategory("Rent");
            t2.setType(TransactionType.EXPENSE);
            t2.setDate(LocalDate.now());

            repository.save(t1);
            repository.save(t2);
            System.out.println("finance Data loaded Successfully");
        }
    }
}
