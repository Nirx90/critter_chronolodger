package com.udacity.jdnd.course3.critter.entity;

import com.udacity.jdnd.course3.critter.user.EmployeeSkill;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Set;

@Entity
public class Schedule {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToMany(targetEntity =  Employee.class)
    private List<Employee> employeeIds;

    @ManyToMany(targetEntity = Pet.class)
    private List<Pet> petIds;

    @ElementCollection
    private Set<EmployeeSkill> activities;

    private LocalDate date;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public List<Employee> getEmployees() {
        return employeeIds;
    }

    public void setEmployees(List<Employee> employees) {
        this.employeeIds = employees;
    }

    public List<Pet> getPets() {
        return petIds;
    }

    public void setPets(List<Pet> pets) {
        this.petIds = pets;
    }

    public Set<EmployeeSkill> getActivities() {
        return activities;
    }

    public void setActivities(Set<EmployeeSkill> activities) {
        this.activities = activities;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }
}
