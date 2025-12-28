package com.seurity.app.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SecurityController {

    @GetMapping("/customer")
    public String getPeople()
    {
        return "people";
    }
}
