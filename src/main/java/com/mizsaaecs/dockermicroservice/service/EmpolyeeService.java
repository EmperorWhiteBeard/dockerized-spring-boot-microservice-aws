package com.mizsaaecs.dockermicroservice.service;

import  com.mizsaaecs.dockermicroservice.dto.EmployeeDto;

public interface EmpolyeeService {

    EmployeeDto getEmployee(Long id);

}
