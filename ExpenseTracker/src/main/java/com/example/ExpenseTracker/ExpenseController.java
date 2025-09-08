package com.example.ExpenseTracker;

import com.example.ExpenseTracker.entity.ExpenseTrackerObj;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/expenses")
@CrossOrigin(origins = "*")
public class ExpenseController {
    List<ExpenseTrackerObj>currentExpenses;

    public ExpenseController()
    {
        currentExpenses = new ArrayList<>();
    }
    @GetMapping
    public ResponseEntity<List<ExpenseTrackerObj>> GetAllExpenses()
    {
        return ResponseEntity.ok(currentExpenses);
    }

    @GetMapping("/{date}")
    public ResponseEntity<List<ExpenseTrackerObj>> GetExpensesForDate(@PathVariable String date)
    {
        List<ExpenseTrackerObj>currentExpenseList = new ArrayList<>();
        for(ExpenseTrackerObj obj : currentExpenses)
        {
            if(date.equalsIgnoreCase(obj.date))
            {
                currentExpenseList.add(obj);
            }
        }
        return ResponseEntity.ok(currentExpenseList);
    }

    @PostMapping
    public ResponseEntity<ExpenseTrackerObj> AddNewExpense(@RequestBody ExpenseTrackerObj expenseTrackerObj)
    {
        return ResponseEntity.status(HttpStatus.CREATED).body(AddExpense(expenseTrackerObj));
    }

    public ExpenseTrackerObj AddExpense(ExpenseTrackerObj expenseTrackerObj)
    {
        currentExpenses.add(expenseTrackerObj);
        return currentExpenses.getLast();
    }

}
