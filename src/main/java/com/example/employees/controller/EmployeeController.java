package com.example.employees.controller;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.example.employees.entity.Employee;
import com.example.employees.projection.EmployeeProjection;
import com.example.employees.service.EmployeeService;

import jakarta.validation.Valid;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {
    private final EmployeeService service;

    public EmployeeController(EmployeeService service) { this.service = service; }

    public record EmployeeRequest(
            @NotBlank String firstName,
            @NotBlank String lastName,
            @NotBlank String position,
            @NotNull @DecimalMin("0.0") BigDecimal salary,
            Long departmentId
    ) {}

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Employee create(@RequestBody @Valid EmployeeRequest req) {
        return service.create(req.firstName(), req.lastName(), req.position(), req.salary(), req.departmentId());
    }

    @GetMapping public List<Employee> all() { return service.getAll(); }

    @GetMapping("/projections")
    public List<EmployeeProjection> allProjected() { return service.getAllProjected(); }

    @GetMapping("/{id}") public Employee one(@PathVariable Long id) { return service.get(id); }

    @GetMapping("/by-department")
    public List<EmployeeProjection> byDepartment(@RequestParam String name) {
        return service.getByDepartmentName(name);
    }

    @GetMapping("/{id}/projection")
    public EmployeeProjection oneProjected(@PathVariable Long id) { return service.getProjected(id); }

    @PutMapping("/{id}")
    public Employee update(@PathVariable Long id, @RequestBody @Valid EmployeeRequest req) {
        return service.update(id, req.firstName(), req.lastName(), req.position(), req.salary(), req.departmentId());
    }

    @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) { service.delete(id); }
}
