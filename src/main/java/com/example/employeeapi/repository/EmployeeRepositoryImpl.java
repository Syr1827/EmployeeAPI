/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.example.employeeapi.repository;

import com.example.employeeapi.model.Employee;
import jakarta.annotation.PostConstruct;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;
import org.springframework.stereotype.Repository;

/**
 *
 * @author silvana
 */
@Repository
public class EmployeeRepositoryImpl implements EmployeeRepository {
    
    private final List<Employee> employees = new ArrayList<>();
    private final AtomicLong idCounter = new AtomicLong(1);
    
    @PostConstruct
    public void init() {
        // Datos hardcodeados iniciales
        employees.add(Employee.builder()
                .id(idCounter.getAndIncrement())
                .nombre("Juan Pérez")
                .puesto("Desarrollador")
                .salario(new BigDecimal("50000"))
                .activo(Boolean.TRUE)
                .build());
                
        employees.add(Employee.builder()
                .id(idCounter.getAndIncrement())
                .nombre("María García")
                .puesto("Gerente de Proyecto")
                .salario(new BigDecimal("75000"))
                .activo(Boolean.TRUE)
                .build());
                
        employees.add(Employee.builder()
                .id(idCounter.getAndIncrement())
                .nombre("Carlos López")
                .puesto("Analista de Sistemas")
                .salario(new BigDecimal("60000"))
                .activo(Boolean.TRUE)
                .build());
        
        employees.add(Employee.builder()
                .id(idCounter.getAndIncrement())
                .nombre("Jessica Rodrigez")
                .puesto("Auxiliar de Talento Humano")
                .salario(new BigDecimal("45000"))
                .activo(Boolean.TRUE)
                .build());
        
        employees.add(Employee.builder()
                .id(idCounter.getAndIncrement())
                .nombre("Roberto Machado")
                .puesto("Desarrollador")
                .salario(new BigDecimal("59000"))
                .activo(Boolean.TRUE)
                .build());
    }
    
    @Override
    public List<Employee> findAll() {
        return new ArrayList<>(employees);
    }
    
    @Override
    public List<Employee> findAllActive() {
        return employees.stream()
                .filter(employee -> employee.getActivo() == null || employee.getActivo())
                .toList();
    }
    
    @Override
    public Optional<Employee> findById(Long id) {
        return employees.stream()
                .filter(employee -> employee.getId().equals(id))
                .findFirst();
    }
    
    @Override
    public List<Employee> findByPuesto(String puesto) {
        return employees.stream()
                .filter(employee -> employee.getPuesto().equalsIgnoreCase(puesto))
                .toList();
    }
    
    @Override
    public Employee save(Employee employee) {
        if(employee.getActivo() == null) {
            employee.setActivo(Boolean.TRUE);
        }
        
        if (employee.getId() == null) {
            employee.setId(idCounter.getAndIncrement());
            employees.add(employee);
        } else {
            employees.removeIf(emp -> emp.getId().equals(employee.getId()));
            employees.add(employee);
        }
        return employee;
    }
    
    @Override
    public boolean existsById(Long id) {
        return employees.stream().anyMatch(employee -> employee.getId().equals(id));
    }
    
    @Override
    public Employee terminateEmployee(Long id) {
        Employee employee = findById(id)
                 .orElseThrow(() -> new RuntimeException("Empleado no encontrador."));
        employee.setActivo(Boolean.FALSE);
        return employee;
    }
    
    @Override
    public Employee activateEmployee(Long id) {
        Employee employee = findById(id)
                 .orElseThrow(() -> new RuntimeException("Empleado no encontrador."));
        employee.setActivo(Boolean.TRUE);
        return employee;
    }
}