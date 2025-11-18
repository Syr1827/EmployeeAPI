/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.example.employeeapi.repository;

import com.example.employeeapi.model.Employee;
import java.util.List;
import java.util.Optional;

/**
 *
 * @author silvana
 */
public interface EmployeeRepository {
    List<Employee> findAll();
    List<Employee> findAllActive();
    Optional<Employee> findById(Long id);
    List<Employee> findByPuesto(String puesto);
    Employee save(Employee employee);
    boolean existsById(Long id);
    Employee terminateEmployee(Long id);
    Employee activateEmployee(Long id);
}