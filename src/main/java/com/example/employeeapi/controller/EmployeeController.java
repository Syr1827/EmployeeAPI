/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.employeeapi.controller;

import com.example.employeeapi.dto.EmployeeRequest;
import com.example.employeeapi.dto.EmployeeResponse;
import com.example.employeeapi.service.EmployeeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author silvana
 */
@RestController
@RequestMapping("/api/employees")
@RequiredArgsConstructor
@Tag(name = "Employees", description = "API para gestión de empleados")
public class EmployeeController {

    private final EmployeeService employeeService;

    @GetMapping
    @Operation(summary = "Listado completo de empleados", description = "Retorna todos los empleados del sistema")
    @ApiResponse(responseCode = "200", description = "Lista de empleados obtenida exitosamente")
    public ResponseEntity<List<EmployeeResponse>> getAllEmployees() {
        List<EmployeeResponse> employees = employeeService.findAll();
        return ResponseEntity.ok(employees);
    }

    @GetMapping("/list")
    @Operation(summary = "Listado completo de empleados activos", description = "Retorna todos los empleados activos del sistema")
    @ApiResponse(responseCode = "200", description = "Lista de empleados activos obtenida exitosamente")
    public ResponseEntity<List<EmployeeResponse>> getAllEmployeesActives() {
        List<EmployeeResponse> employees = employeeService.findAllActive();
        return ResponseEntity.ok(employees);
    }

    @GetMapping("/{employeeId}")
    @Operation(summary = "Obtener empleado por ID", description = "Retorna un empeado especifico basado en su ID")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Empleado encontrado exitosamente"),
        @ApiResponse(responseCode = "404", description = "Empleado no encontrado")
    })
    public ResponseEntity<EmployeeResponse> getEmployeeById(
            @Parameter(description = "ID del empleado", required = true, example = "1")
            @PathVariable("employeeId") Long id) {
        EmployeeResponse employee = employeeService.findById(id);
        return ResponseEntity.ok(employee);
    }

    @GetMapping("/search")
    @Operation(summary = "Listado completo de empleados filtrado por puesto", description = "Retorna un listado de empleados basado en el puesto")
    @ApiResponse(responseCode = "200", description = "Lista de empleados filtrados por puesto obtenida exitosamente")
    public ResponseEntity<List<EmployeeResponse>> getEmployeesByPuesto(
            @RequestParam String puesto) {
        List<EmployeeResponse> employees = employeeService.findByPuesto(puesto);
        return ResponseEntity.ok(employees);
    }

    @PostMapping
    @Operation(summary = "Carga un nuevo empleado", description = "Permite dar de alta a un nuevo empleado")
    @ApiResponse(responseCode = "200", description = "Empleado dado de alta exitosamente")
    public ResponseEntity<EmployeeResponse> createEmployee(@Valid @RequestBody EmployeeRequest employeeRequest) {
        EmployeeResponse createdEmployee = employeeService.create(employeeRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdEmployee);
    }

    @PatchMapping("/desactive/{employeeId}")
    @Operation(summary = "Desactivar empleado", description = "Permite dar de baja (desactivar) a un empleado")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Empleado dado de baja exitosamente"),
        @ApiResponse(responseCode = "404", description = "Empleado no encontrado")
    })
    public ResponseEntity<EmployeeResponse> desactivateEmployee(
            @Parameter(description = "ID del empleado a desactivar", required = true, example = "2")
            @PathVariable("employeeId") Long id) {
        EmployeeResponse empleadoDesactivado = employeeService.terminateEmployee(id);
        return ResponseEntity.ok(empleadoDesactivado);
    }

    @PatchMapping("/activate/{employeeId}")
    @Operation(summary = "Reactivar empleado", description = "Permite activar un empleado que fue dado de baja (desactivado)")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Empleado activado exitosamente"),
        @ApiResponse(responseCode = "404", description = "Empleado no encontrado")
    })
    public ResponseEntity<EmployeeResponse> activateEmployee(
            @Parameter(description = "ID del empleado a reactivar", required = true, example = "2")
            @PathVariable("employeeId") Long id) {
        EmployeeResponse empleadoReactivado = employeeService.activateEmployee(id);
        return ResponseEntity.ok(empleadoReactivado);
    }
}
