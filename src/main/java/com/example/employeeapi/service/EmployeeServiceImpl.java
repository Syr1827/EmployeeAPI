/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.employeeapi.service;

import com.example.employeeapi.dto.EmployeeRequest;
import com.example.employeeapi.dto.EmployeeResponse;
import com.example.employeeapi.model.Employee;
import com.example.employeeapi.repository.EmployeeRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 *
 * @author silvana
 */
@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {
    
    private final EmployeeRepository employeeRepository;
    
    @Override
    public List<EmployeeResponse> findAll() {
        return employeeRepository.findAll().stream()
                .map(this::mapToResponse)
                .toList();
    }
    
    @Override
    public List<EmployeeResponse> findAllActive() {
        return employeeRepository.findAllActive().stream()
                .map(this::mapToResponse)
                .toList();
    }
    
    @Override
    public EmployeeResponse findById(Long id) {
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Empleado no encontrado."));
        return mapToResponse(employee);
    }
    
    @Override
    public List<EmployeeResponse> findByPuesto(String puesto) {
        return employeeRepository.findByPuesto(puesto).stream()
                .map(this::mapToResponse)
                .toList();
    }
    
    @Override
    public EmployeeResponse create(EmployeeRequest employeeRequest) {
        Employee employee = Employee.builder()
                .nombre(employeeRequest.getNombre())
                .puesto(employeeRequest.getPuesto())
                .salario(employeeRequest.getSalario())
                .build();
        
        Employee savedEmployee = employeeRepository.save(employee);
        return mapToResponse(savedEmployee);
    }
    
    @Override
    public EmployeeResponse terminateEmployee(Long id) {
        Employee employee = employeeRepository.terminateEmployee(id);
        return mapToResponse(employee);
    }
    
    @Override
    public EmployeeResponse activateEmployee(Long id) {
        Employee employee = employeeRepository.activateEmployee(id);
        return mapToResponse(employee);
    }
    
    private EmployeeResponse mapToResponse(Employee employee) {
        return EmployeeResponse.builder()
                .id(employee.getId())
                .nombre(employee.getNombre())
                .puesto(employee.getPuesto())
                .salario(employee.getSalario())
                .activo(employee.getActivo())
                .build();
    }
}