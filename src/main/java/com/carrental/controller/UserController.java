package com.carrental.controller;

import com.carrental.model.User;
import com.carrental.model.Subscription;
import com.carrental.service.UserService;
import com.carrental.service.SubscriptionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class UserController {
    @Autowired
    private UserService userService;
    @Autowired
    private SubscriptionService subscriptionService;

    @GetMapping("/")
    public String home() {
        return "index";
    }

    @GetMapping("/register")
    public String showRegistrationForm(Model model) {
        model.addAttribute("user", new User());
        return "register";
    }

    @PostMapping("/register")
    public String registerUser(User user) {
        userService.registerUser(user);
        return "redirect:/login";
    }

    @GetMapping("/login")
    public String showLoginForm() {
        return "login";
    }

    @GetMapping("/subscription")
    public String showSubscriptionForm(Model model) {
        model.addAttribute("subscription", new Subscription());
        return "subscription";
    }

    @PostMapping("/subscribe")
    public String subscribe(Subscription subscription, org.springframework.security.core.Authentication auth) {
        subscription.setUser(userService.findByUsername(auth.getName()));
        subscriptionService.saveSubscription(subscription);
        return "redirect:/cars";
    }
}