package com.example.employees.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.example.employees.entity.Department;
import com.example.employees.service.DepartmentService;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;

@RestController
@RequestMapping("/api/departments")
public class DepartmentController {
    private final DepartmentService service;

    public DepartmentController(DepartmentService service) { this.service = service; }

    public record DeptRequest(@NotBlank String name) {}

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Department create(@RequestBody @Valid DeptRequest req) {
        return service.create(new Department(null, req.name()));
    }

    @GetMapping public List<Department> all() { return service.getAll(); }

    @GetMapping("/{id}") public Department one(@PathVariable Long id) { return service.get(id); }

    @PutMapping("/{id}")
    public Department update(@PathVariable Long id, @RequestBody @Valid DeptRequest req) {
        return service.update(id, new Department(null, req.name()));
    }

    @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) { service.delete(id); }
}
