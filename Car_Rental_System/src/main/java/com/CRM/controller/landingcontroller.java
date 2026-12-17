package com.CRM.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@RequestMapping("/welcome")
@Controller
public class landingcontroller {

    @GetMapping
    public String land(Model model) {
        model.addAttribute("title", "Car Rental System");
        model.addAttribute("header", "Welcome to Car Rental System");
        model.addAttribute("subheader", "Rent your dream car today!");
        model.addAttribute("description", "Lorem ipsum dolor sit amet, consectetur adipiscing elit. Sed sit amet nulla auctor, vestibulum magna sed, convallis ex.");
        return "landingpage";
    }
}

