/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.example.employeeapi.service;

import com.example.employeeapi.dto.EmployeeRequest;
import com.example.employeeapi.dto.EmployeeResponse;
import java.util.List;

/**
 *
 * @author silvana
 */
public interface EmployeeService {
    List<EmployeeResponse> findAll();
    List<EmployeeResponse> findAllActive();
    EmployeeResponse findById(Long id);
    List<EmployeeResponse> findByPuesto(String puesto);
    EmployeeResponse create(EmployeeRequest employeeRequest);
    EmployeeResponse terminateEmployee(Long id);
    EmployeeResponse activateEmployee(Long id);
}