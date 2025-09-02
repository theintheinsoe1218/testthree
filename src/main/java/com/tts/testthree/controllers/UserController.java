package com.tts.testthree.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
@RequestMapping("/users")
public class UserController {
    @GetMapping("/login")
    public String login(Model model) {
        model.addAttribute("msg", "Hello Guest");
        return "users/login";
    }

}
