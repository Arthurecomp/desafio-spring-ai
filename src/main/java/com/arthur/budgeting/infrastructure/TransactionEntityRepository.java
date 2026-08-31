package com.arthur.budgeting.infrastructure;

import com.arthur.budgeting.domain.Category;
import com.arthur.budgeting.domain.Transaction;
import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface TransactionEntityRepository
        extends CrudRepository<Transaction, Long> {

    List<Transaction> findAllByCategory(Category category);
}