package com.zorvyn.finance.repository;

import com.zorvyn.finance.model.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction, Long> {
    java.util.List<Transaction> findByCategory(String category);
}
