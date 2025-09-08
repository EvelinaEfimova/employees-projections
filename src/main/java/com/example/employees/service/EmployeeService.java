package com.example.employees.service;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.employees.entity.Department;
import com.example.employees.entity.Employee;
import com.example.employees.exception.NotFoundException;
import com.example.employees.projection.EmployeeProjection;
import com.example.employees.repository.DepartmentRepository;
import com.example.employees.repository.EmployeeRepository;

@Service
public class EmployeeService {
    private final EmployeeRepository employees;
    private final DepartmentRepository departments;

    public EmployeeService(EmployeeRepository employees, DepartmentRepository departments) {
        this.employees = employees;
        this.departments = departments;
    }

    public Employee create(String firstName, String lastName, String position,
                           BigDecimal salary, Long departmentId) {
        Department dep = departmentId == null ? null :
                departments.findById(departmentId)
                        .orElseThrow(() -> new NotFoundException("Department not found: " + departmentId));
        Employee e = new Employee(null, firstName, lastName, position, salary, dep);
        return employees.save(e);
    }

    public Employee get(Long id) {
        return employees.findById(id).orElseThrow(() -> new NotFoundException("Employee not found: " + id));
    }

    public List<Employee> getAll() { return employees.findAll(); }

    public List<EmployeeProjection> getAllProjected() { return employees.findAllBy(); }

    public EmployeeProjection getProjected(Long id) {
        return employees.findProjectedById(id)
                .orElseThrow(() -> new NotFoundException("Employee not found: " + id));
    }

    public List<EmployeeProjection> getByDepartmentName(String depName) {
        return employees.findByDepartment_Name(depName);
    }

    public Employee update(Long id, String firstName, String lastName, String position,
                           BigDecimal salary, Long departmentId) {
        Employee e = get(id);
        e.setFirstName(firstName);
        e.setLastName(lastName);
        e.setPosition(position);
        e.setSalary(salary);
        if (departmentId != null) {
            Department dep = departments.findById(departmentId)
                    .orElseThrow(() -> new NotFoundException("Department not found: " + departmentId));
            e.setDepartment(dep);
        } else {
            e.setDepartment(null);
        }
        return employees.save(e);
    }

    public void delete(Long id) { employees.delete(get(id)); }
}
