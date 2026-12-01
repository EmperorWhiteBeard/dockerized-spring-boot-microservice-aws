package com.mizsaaecs.dockermicroservice.dto.impl;

import com.mizsaaecs.dockermicroservice.dto.EmployeeDto;
import com.mizsaaecs.dockermicroservice.service.EmpolyeeService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class EmployeeServiceImpl implements EmpolyeeService {

    List<EmployeeDto> employeeData = new ArrayList<>();

    public EmployeeServiceImpl() {
        employeeData = new ArrayList<>();
        
        EmployeeDto dto1 = new EmployeeDto();
        dto1.setId(1L);
        dto1.setName("Mizhab");
        dto1.setEmail("mizhab@example.com");
        dto1.setDept("IT");

        EmployeeDto dto2 = new EmployeeDto();
        dto2.setId(2L);
        dto2.setName("Wikky");
        dto2.setEmail("wikky@example.com");
        dto2.setDept("Operations");

        employeeData.add(dto1);
        employeeData.add(dto2);
    }

    @Override
    public EmployeeDto getEmployee(Long id) {
        return employeeData.stream().filter((emp) -> emp.getId() == id).findAny().get();
    }
}
