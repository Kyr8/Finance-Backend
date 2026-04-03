package com.zorvyn.finance.service;

import com.zorvyn.finance.model.DashboardSummary;
import com.zorvyn.finance.model.Transaction;
import com.zorvyn.finance.model.TransactionType;
import com.zorvyn.finance.repository.TransactionRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class FinanceService {
    private final TransactionRepository repository;

    public FinanceService(TransactionRepository repository) {
        this.repository = repository;
    }

    public DashboardSummary getSummary() {
        List<Transaction> all = repository.findAll();

        double income = all.stream()
                .filter(t -> t.getType() == TransactionType.INCOME)
                .mapToDouble(Transaction::getAmount).sum();

        double expense = all.stream()
                .filter(t -> t.getType() == TransactionType.EXPENSE)
                .mapToDouble(Transaction::getAmount).sum();
        List<Transaction> recent = all.stream()
                .sorted((a, b) -> b.getDate().compareTo(a.getDate()))
                .limit(5)
                .toList();

        return new DashboardSummary(income, expense, (income - expense), recent);
    }
}
