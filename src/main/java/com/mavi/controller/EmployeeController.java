package com.mavi.controller;

import com.mavi.model.Employee;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@CrossOrigin("*")
public class EmployeeController {

    @Autowired
    JdbcTemplate jdbcTemplate;


    @PostMapping("/employee")
    public String create(@RequestBody Employee employee){

        jdbcTemplate.update(
                "insert into employees(name,role) values(?,?)",
                employee.getName(),
                employee.getRole()
        );

        return "inserted";
    }


    @GetMapping("/employee")
    public List<Map<String,Object>> getAll(){

        return jdbcTemplate.queryForList(
                "select * from employees"
        );
    }


    @DeleteMapping("/employee/{id}")
    public String delete(@PathVariable int id){

        jdbcTemplate.update(
                "delete from employees where id=?",
                id
        );

        return "deleted";
    }

}