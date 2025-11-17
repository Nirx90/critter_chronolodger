package com.udacity.jdnd.course3.critter.service;

import com.udacity.jdnd.course3.critter.entity.Employee;
import com.udacity.jdnd.course3.critter.repository.EmployeeRepository;
import com.udacity.jdnd.course3.critter.user.EmployeeDTO;
import com.udacity.jdnd.course3.critter.user.EmployeeSkill;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@Transactional
public class EmployeeService {

    private final EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    public Employee getEmployeeById(long id) {
        return employeeRepository.findById(id).orElse(null);
    }

    public void setAvailabilityByEmployeeId(Set<DayOfWeek> daysAvailable, long employeeId ) {

        //for updating employee with schedule days we need to find employee by employeeId
        Employee existingEmployee = employeeRepository.findById(employeeId).orElse(null);

        // if employee is not null then we need to set days to employee entity
        if(existingEmployee != null){
            existingEmployee.setDaysAvailable(daysAvailable);

            // and then we need to update that employee by saving it.
            employeeRepository.save(existingEmployee);
        }

    }

    public List<Employee> findEmployeeByDaysAvailable(LocalDate date, Set<EmployeeSkill> skills) {
        DayOfWeek day = date.getDayOfWeek();

        List<Employee> availableEmployees = employeeRepository.findEmployeeByDaysAvailable(day);

//        System.out.println("employee skills: " + skills);
//        System.out.println("employee available: " + availableEmployees);
//        availableEmployees.forEach(e ->
//                System.out.println("employee " + e.getId() + " skills=" + e.getSkills())
//        );

        return availableEmployees
                .stream()
                .filter(e -> e.getSkills().containsAll(skills)).collect(Collectors.toList());
    }

    public Employee save(Employee employee) {
        return employeeRepository.save(employee);
    }

    public Employee update(Employee employee) {
        return employeeRepository.save(employee);
    }

    public void deleteEmployee(long id) {
        employeeRepository.deleteById(id);
    }
}
