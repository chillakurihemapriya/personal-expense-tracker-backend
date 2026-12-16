package org.example.controller;

import org.example.model.Expense;
import org.example.service.ExpenseService;
import org.example.utils.ExpenseDataLoader;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

//import static com.sun.org.apache.xalan.internal.lib.ExsltSets.distinct;

@CrossOrigin(origins = "*")
@RestController
public class ExpenseController {

    private final ExpenseService expenseService;

    public ExpenseController(ExpenseService expenseService) {
        this.expenseService = expenseService;
    }

    @GetMapping("/expenses/categories")
    public ResponseEntity<List<String>> getAllExpenseCategories()
    {
        List<String> categories = expenseService.getAllExpenseCategories();

        if(categories.isEmpty())
        {
            return ResponseEntity.status(HttpStatus.NO_CONTENT).body(null);
        }
        return ResponseEntity.ok(categories);
    }

    @GetMapping("/expenses/day/{date}")
        public ResponseEntity<List<Expense>> getExpenseByDay(@PathVariable String date)
    {
         return ResponseEntity.ok(expenseService.getExpenseByDay(date));
    }

    @GetMapping("/expenses/category/{category}/month")
    public ResponseEntity<List<Expense>> getExpenseByCategoryAndMonth(@PathVariable String category,
                                                                      @RequestParam String month)
    {
        return ResponseEntity.ok(expenseService.getExpenseByCategoryAndMonth(category,month));
    }

    @GetMapping("/expenses/{id}")
    public ResponseEntity<Optional<Expense>> getExpenseById(@PathVariable Long id) //optional returns null if there is no
            //expense else will retrieve the data with matched id
    {
        return ResponseEntity.ok(expenseService.getExpenseById(id));
    }

    @PostMapping("/expenses")
    public ResponseEntity<Expense> addExpense(@RequestBody Expense expense)
    {
        Expense newExpense = expenseService.addExpense(expense);
        return new ResponseEntity<>(newExpense, HttpStatus.CREATED);
    }

    @PutMapping("/expenses/{id}")
    public ResponseEntity<Expense> updateExpense(@PathVariable Long id, @RequestBody Expense expense)
    {
        expense.setId(id);
        boolean isUpdated=expenseService.updateExpense(expense);
        if(isUpdated)
        {
            return new ResponseEntity<>(expense, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @DeleteMapping("/expenses/{id}")
    public ResponseEntity<Void> updateExpense(@PathVariable Long id)
    {
        boolean isDeleted=expenseService.deleteExpense(id);
        if(isDeleted)
        {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
}
