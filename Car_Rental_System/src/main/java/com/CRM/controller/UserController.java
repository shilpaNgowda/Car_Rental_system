package com.CRM.controller;

import com.CRM.model.User;
import com.CRM.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.*;
import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    @Autowired
    public UserController(UserService userService) {
        this.userService = userService;
    }

    // Register User
   
    @GetMapping("/register")
    public String register(Model model) {
        model.addAttribute("user", new User());
        System.out.println("step 1");
        return "register";
    }

    @PostMapping("/register")
    public String registerUser(@Valid @ModelAttribute User user, BindingResult result, Model model) {
        if (result.hasErrors()) {
       	 System.out.println("step 2");
            return "register";
        }
        else {
        userService.createUser(user);
        System.out.println("step 3");
        return "redirect:/users/login";
        }
    }

    // Login User
    @GetMapping("/login")
    public String login() {
    
        return "login";
    }

    // User Profile
    @GetMapping("/profile")
    public String profile(Model model) {
        User user = userService.getCurrentUser();
        model.addAttribute("user", user);
        return "profile";
    }

    // Edit Profile
    @GetMapping("/edit-profile/{id}")
    public String editProfile( Model model) {
        User user = userService.getCurrentUser();
        model.addAttribute("user", user);
        return "edit-profile";
    }
    @PostMapping("/edit-profile")
    public String editProfileUser(@Valid @ModelAttribute User user, BindingResult result, Model model) {
        if (result.hasErrors()) {
            return "edit-profile";
        }
        userService.updateUser(user);
        return "redirect:/users/profile";
    }

    // User List
    @GetMapping("/list")
    public String userList(Model model) {
        List<User> users = userService.getAllUsers();
        model.addAttribute("users", users);
        return "user-list";
    }

    // Create User
    @GetMapping("/create")
    public String createUser(Model model) {
        model.addAttribute("user", new User());
        return "create-user";
    }

    @PostMapping("/create")
    public String createUser(@Valid @ModelAttribute User user, BindingResult result, Model model) {
        if (result.hasErrors()) {
            return "create-user";
        }
        userService.createUser(user);
        return "redirect:/users/list";
    }

    // Update User
    @GetMapping("/update/{id}")
    public String updateUser(@PathVariable Long id, Model model) {
        Optional<User> user = userService.getUserById(id);
        model.addAttribute("user", user);
        return "update-user";
    }

    @PostMapping("/update/{id}")
    public String updateUser(@Valid @ModelAttribute User user, BindingResult result, Model model) {
        if (result.hasErrors()) {
            return "update-user";
        }
        userService.updateUser(user);
        return "redirect:/users/list";
    }

    // Delete User
    @GetMapping("/delete/{id}")
    public String deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
        return "redirect:/users/list";
    }
}



