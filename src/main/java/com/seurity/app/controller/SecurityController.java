package com.seurity.app.controller;

import com.seurity.app.entity.UserEntity;
import com.seurity.app.repo.UserRerpository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class SecurityController {

    @Autowired
    UserRerpository userRerpository;
    @GetMapping("/customer")
    public String getPeople()
    {
        return "people";
    }
    @GetMapping("/admin")
    public String adminPage()
    {
        return " am the admin";
    }
    @GetMapping("/sale")
    public String adminSale()
    {
        return " am the admin for sales";
    }
    @GetMapping("/all")
    public ResponseEntity<List<UserEntity>>getAllUser()
    {
        return ResponseEntity.ok(userRerpository.findAll());
    }
    @PostMapping("/add")
    public ResponseEntity<UserEntity>addUser(@RequestBody UserEntity userEntity)
    {
        return ResponseEntity.ok(userRerpository.save(userEntity));
    }
}
