package com.project2030.expense_tracker;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ExpenseService {

    private final ExpenseRepository repository;
    private int nextExpenseId = 1;

    public ExpenseService(ExpenseRepository repository) {
        this.repository = repository;
    }

    public List<Expense> getExpenses() {
        return repository.findAll();
    }

    public Expense addExpense(Expense expense) {
        expense.setId(nextExpenseId);
        repository.save(expense);
        nextExpenseId++;
        return expense;
    }

}
