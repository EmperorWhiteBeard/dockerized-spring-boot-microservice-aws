package com.mizsaaecs.dockermicroservice.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.mizsaaecs.dockermicroservice.dto.EmployeeDto;
import com.mizsaaecs.dockermicroservice.service.EmpolyeeService;

import lombok.AllArgsConstructor;

@RestController
@RequestMapping("api/employees")
@AllArgsConstructor
public class EmployeeController {

    private EmpolyeeService employeeService;

    @GetMapping("{emp-id}")
    public ResponseEntity<EmployeeDto> getEmployees(@PathVariable("emp-id") Long id) {
        return ResponseEntity.ok(employeeService.getEmployee(id));
    }
}
