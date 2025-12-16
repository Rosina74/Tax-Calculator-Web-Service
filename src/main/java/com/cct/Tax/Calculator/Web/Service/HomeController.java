package com.cct.Tax.Calculator.Web.Service;  // <-- use your actual package name

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @GetMapping("/")
    public String home() {
        return "Tax Calculator Web Service is running!";
    }
}
