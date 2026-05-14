package com.mavi.controller;

import com.mavi.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin("*")
public class UserController {

    @Autowired
    JdbcTemplate jdbcTemplate;

    @PostMapping("/login")
    public String login(@RequestBody User user){

        jdbcTemplate.update(
                "insert into users(email,password) values(?,?)",
                user.getEmail(),
                user.getPassword()
        );

        return "saved";
    }
}