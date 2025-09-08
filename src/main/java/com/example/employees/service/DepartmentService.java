package com.example.employees.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.employees.entity.Department;
import com.example.employees.exception.NotFoundException;
import com.example.employees.repository.DepartmentRepository;

@Service
public class DepartmentService {
    private final DepartmentRepository repo;

    public DepartmentService(DepartmentRepository repo) {
        this.repo = repo;
    }

    public Department create(Department d) { return repo.save(d); }

    public Department get(Long id) {
        return repo.findById(id).orElseThrow(() -> new NotFoundException("Department not found: " + id));
    }

    public List<Department> getAll() { return repo.findAll(); }

    public Department update(Long id, Department changes) {
        Department d = get(id);
        d.setName(changes.getName());
        return repo.save(d);
    }

    public void delete(Long id) { repo.delete(get(id)); }
}
