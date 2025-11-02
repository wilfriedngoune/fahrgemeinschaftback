package com.groupg.fahrgemeinschafft;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {
    @RequestMapping("/home")
    public String index () {
        return String.format("Welcome to Fahrgemeinschafft!");
    }
}
