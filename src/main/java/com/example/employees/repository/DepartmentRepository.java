package com.example.employees.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.employees.entity.Department;

public interface DepartmentRepository extends JpaRepository<Department, Long> {
    boolean existsByName(String name);
    Department findByName(String name);
}
