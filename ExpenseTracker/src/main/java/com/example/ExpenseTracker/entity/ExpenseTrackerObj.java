package com.example.ExpenseTracker.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class ExpenseTrackerObj {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public String date;
    public String expenseDescription;
    public float expenseAmount;

}
