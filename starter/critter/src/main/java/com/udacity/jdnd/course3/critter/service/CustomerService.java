package com.udacity.jdnd.course3.critter.service;

import com.udacity.jdnd.course3.critter.entity.Customer;
import com.udacity.jdnd.course3.critter.entity.Pet;
import com.udacity.jdnd.course3.critter.repository.CustomerRepository;
import com.udacity.jdnd.course3.critter.repository.PetRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class CustomerService {
    private final CustomerRepository customerRepository;
    private final PetRepository petRepository;

    public CustomerService(CustomerRepository customerRepository, PetRepository petRepository) {
        this.customerRepository = customerRepository;
        this.petRepository = petRepository;
    }

    public Customer save(Customer customer, List<Long> petIds) {

        //  to save customer we need customer entity from request and pet ids which belongs to
        //  our customer

        //i'm initiating empty pet list
        List<Pet> petsListForCustomer = new ArrayList<>();

        // and here im checking if petids are not empty
        if(petIds != null &&  !petIds.isEmpty()) {

            //then we need to find all pets by their ids and add them to above array list if they are not null
            for(Long petId : petIds) {
                Pet pet =  petRepository.findById(petId).orElse(null);
                if(pet != null) {
                    petsListForCustomer.add(pet);
                }
            }
        }

        // after that we need to set found pet ids to that customer
        // as customer have one to many relation with pets
        customer.setPetIds(petsListForCustomer);

        //and then return response after saving that customer
        return customerRepository.save(customer);
    }

    public Customer findOwnerByPet(Long id) {
        return petRepository.getOne(id).getOwner();
    }

    public List<Customer> getAllCustomers() {
        return customerRepository.findAll();
    }

}
