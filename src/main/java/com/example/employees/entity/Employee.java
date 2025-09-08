package com.example.employees.entity;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "employees")
public class Employee {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false) private String firstName;
    @Column(nullable = false) private String lastName;
    @Column(nullable = false) private String position;
    @Column(nullable = false) private BigDecimal salary;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "department_id")
    private Department department;

    public Employee() {}

    public Employee(Long id, String firstName, String lastName, String position,
                    BigDecimal salary, Department department) {
        this.id = id;
        this.firstName = firstName; this.lastName = lastName;
        this.position = position; this.salary = salary;
        this.department = department;
    }

    public Long getId() { return id; }            public void setId(Long id) { this.id = id; }
    public String getFirstName() { return firstName; }  public void setFirstName(String firstName) { this.firstName = firstName; }
    public String getLastName() { return lastName; }    public void setLastName(String lastName) { this.lastName = lastName; }
    public String getPosition() { return position; }    public void setPosition(String position) { this.position = position; }
    public BigDecimal getSalary() { return salary; }    public void setSalary(BigDecimal salary) { this.salary = salary; }
    public Department getDepartment() { return department; } public void setDepartment(Department department) { this.department = department; }
}
