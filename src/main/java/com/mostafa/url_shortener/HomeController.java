package com.mostafa.url_shortener;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @GetMapping("/")
    public String home() {
        return "URL Shortener API is running! Visit /swagger-ui.html for API documentation.";
    }
}