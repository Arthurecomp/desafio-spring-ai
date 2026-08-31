package com.arthur.budgeting.application;

import com.arthur.budgeting.domain.Category;
import com.arthur.budgeting.domain.Transaction;
import com.arthur.budgeting.domain.TransactionRepository;
import org.springframework.stereotype.Service;

@Service
public class PersisteTransactionUseCase {

    private final TransactionRepository transactionRepository;

    public PersisteTransactionUseCase(TransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }

    public Transaction execute(String description, long amount, Category category) {
        var transaction = new Transaction(category, amount, description);
        return transactionRepository.save(transaction);
    }
}