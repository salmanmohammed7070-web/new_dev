package com.example.demo;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@Controller
public class HomeController {

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("message", "Hello from the Java DevOps demo app!");
        return "index";
    }
}

@RestController
class HealthController {

    @GetMapping("/health")
    public String health() {
        return "OK";
    }
}
