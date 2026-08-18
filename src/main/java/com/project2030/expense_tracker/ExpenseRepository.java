package com.project2030.expense_tracker;

import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class ExpenseRepository {

    private List<Expense> expenses;

    public ExpenseRepository() {
        expenses = new ArrayList<>();
    }

    public List<Expense> findAll() {
        return expenses;
    }

    public void save(Expense expense) {
        expenses.add(expense);
    }

}
