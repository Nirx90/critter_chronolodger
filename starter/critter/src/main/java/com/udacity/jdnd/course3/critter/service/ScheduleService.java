package com.udacity.jdnd.course3.critter.service;

import com.udacity.jdnd.course3.critter.entity.Employee;
import com.udacity.jdnd.course3.critter.entity.Pet;
import com.udacity.jdnd.course3.critter.entity.Schedule;
import com.udacity.jdnd.course3.critter.repository.CustomerRepository;
import com.udacity.jdnd.course3.critter.repository.EmployeeRepository;
import com.udacity.jdnd.course3.critter.repository.PetRepository;
import com.udacity.jdnd.course3.critter.repository.ScheduleRepository;
import com.udacity.jdnd.course3.critter.user.EmployeeSkill;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;

@Service
@Transactional
public class ScheduleService {
    private final ScheduleRepository scheduleRepository;
    private final EmployeeRepository employeeRepository;
    private final PetRepository petRepository;
    private final CustomerRepository customerRepository;

    public ScheduleService(ScheduleRepository scheduleRepository, EmployeeRepository employeeRepository, PetRepository petRepository, CustomerRepository customerRepository) {
        this.scheduleRepository = scheduleRepository;
        this.employeeRepository = employeeRepository;
        this.petRepository = petRepository;
        this.customerRepository = customerRepository;
    }

    public List<Schedule> getSchedulesForPet(Long petId) {
        Pet petIds = petRepository.getOne(petId);
        return scheduleRepository.findAllByPetIds(petIds);
    }


    public List<Schedule> getSchedulesByEmployee(Long employeeeId) {
        Employee employeeIds = employeeRepository.getOne(employeeeId);
        return scheduleRepository.findAllByEmployeeIds(employeeIds);
    }

    public List<Schedule> getAllSchedules (){
        return scheduleRepository.findAll();
    }

    public Schedule saveSchedule(Schedule schedule , List<Long> employeeIds, List<Long> petIds) {

        // to create schedule we need to add instances of employees and pets to schedule entity

        //for that first we need to find all employee
        List<Employee> employees = employeeIds == null ?
                Collections.emptyList()
                : findAllEmployees(employeeIds);

        //and we need to find all pets
        List<Pet> pets = petIds == null ?
                Collections.emptyList()
                : findAllPets(petIds);

        // if employee list are not empty then save that instances of employees to schedule entity
        if(!employees.isEmpty()){
         schedule.setEmployees(new ArrayList<>(employees));
        }

        // same for pet we need to add all pet instances to schedule entity
        if(!pets.isEmpty()){
            schedule.setPets(new ArrayList<>(pets));
        }

        //and then we need to save that schedule entity and return to function where it was called from
        return scheduleRepository.save(schedule);
    }

    public List<Employee> findAllEmployees(List<Long> employeeIds){
        return employeeRepository.findAllById(employeeIds);
    }

    public List<Pet> findAllPets(List<Long> petIds){
        return petRepository.findAllById(petIds);
    }

    public List<Schedule> getAvailableScheduleForCustomer (long customerId) {
        List<Schedule> schedules = new ArrayList<>();
        List<Pet> pets = customerRepository.getOne(customerId).getPetIds();

        for (Pet pet : pets) {
            schedules.addAll(scheduleRepository.findAllByPetIds(pet));
        }

        return schedules;
    }

}
