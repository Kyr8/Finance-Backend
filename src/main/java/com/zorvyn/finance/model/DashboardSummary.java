package com.zorvyn.finance.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import java.util.List;

@Data
@AllArgsConstructor
public class DashboardSummary {
    private Double totalIncome;
    private Double totalExpense;
    private Double netBalance;
    private List<Transaction> recentTransactions;
}
