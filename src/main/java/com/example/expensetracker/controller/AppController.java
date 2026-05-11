package com.example.expensetracker.controller;

import com.example.expensetracker.entity.Expense;
import com.example.expensetracker.entity.User;
import com.example.expensetracker.repository.CategoryRepository;
import com.example.expensetracker.repository.UserRepository;
import com.example.expensetracker.service.ExpenseService;
import com.example.expensetracker.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import java.security.Principal;

@Controller
public class AppController {

    @Autowired
    private UserService userService;

    @Autowired
    private ExpenseService expenseService;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    @GetMapping("/")
    public String home() {
        return "redirect:/login";
    }

    // REGISTER PAGE
    @GetMapping("/register")
    public String registerPage(Model model) {
        model.addAttribute("user", new User());
        return "register";
    }

    // REGISTER SAVE
    @PostMapping("/register")
    public String register(@ModelAttribute User user, Model model) {

        if (!user.getPassword().equals(user.getConfirmPassword())) {
            model.addAttribute("error", "Passwords do not match");
            return "register";
        }

        userService.register(user);

        return "redirect:/login";
    }


    // LOGIN PAGE
    @GetMapping("/login")
    public String login() {
        return "login";
    }

    // DASHBOARD
    @GetMapping("/dashboard")
    public String dashboard(Model model, Principal principal) {

        if (principal == null) {
            return "redirect:/login";
        }

        User user = userRepository.findByEmail(principal.getName());

        model.addAttribute("expenses",
                expenseService.getUserExpenses(user));

        model.addAttribute("expense", new Expense());

        model.addAttribute("categories",
                categoryRepository.findAll());

        return "dashboard";
    }

    // ADD EXPENSE
    @PostMapping("/add-expense")
    public String addExpense(@ModelAttribute Expense expense,
                             Principal principal) {

        User user = userRepository.findByEmail(principal.getName());

        expense.setUser(user);

        expenseService.save(expense);

        return "redirect:/dashboard";
    }

    // PROFILE PAGE
    @GetMapping("/profile")
    public String profile(Model model, Principal principal) {

        if (principal == null) {
            return "redirect:/login";
        }

        User user = userRepository.findByEmail(principal.getName());

        model.addAttribute("user", user);

        return "profile";
    }
    // EDIT PAGE
    @GetMapping("/edit-expense/{id}")
    public String editExpense(@PathVariable Long id,
                              Model model,
                              Principal principal) {

        Expense expense = expenseService.getExpenseById(id);

        model.addAttribute("expense", expense);

        model.addAttribute("categories",
                categoryRepository.findAll());

        return "edit-expense";
    }

    // UPDATE EXPENSE
    @PostMapping("/update-expense")
    public String updateExpense(@ModelAttribute Expense expense,
                                Principal principal) {

        User user = userRepository.findByEmail(principal.getName());

        expense.setUser(user);

        expenseService.save(expense);

        return "redirect:/dashboard";
    }

    // DELETE EXPENSE
    @GetMapping("/delete-expense/{id}")
    public String deleteExpense(@PathVariable Long id) {

        expenseService.deleteExpense(id);

        return "redirect:/dashboard";
    }

}