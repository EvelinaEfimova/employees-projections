package com.example.employees.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.employees.entity.Employee;
import com.example.employees.projection.EmployeeProjection;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {
    List<EmployeeProjection> findAllBy();

    Optional<EmployeeProjection> findProjectedById(Long id);

    List<EmployeeProjection> findByDepartment_Name(String departmentName);
}
