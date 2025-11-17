package com.udacity.jdnd.course3.critter.service;

import com.udacity.jdnd.course3.critter.entity.Customer;
import com.udacity.jdnd.course3.critter.entity.Pet;
import com.udacity.jdnd.course3.critter.repository.CustomerRepository;
import com.udacity.jdnd.course3.critter.repository.PetRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@Transactional
public class PetService {
    private final PetRepository petRepository;
    private final CustomerRepository customerRepository;

    public PetService(PetRepository petRepository, CustomerRepository customerRepository) {
        this.petRepository = petRepository;
        this.customerRepository = customerRepository;
    }

    public Pet save(Pet pet, Long ownerId) {

        // for saving pet as we need instance of owner with pet so that we can identify that which pet
        // is belong to which owner

        //for that first we need to find owner/customer with provided id from body of request
        Customer customer = findCustomerById(ownerId);

        //and then we have also one to many relation to pets so we need to set
        // that pet to found customer
        customer.addPet(pet);

        //and also we need save pet with customer instance
        pet.setOwner(customer);

        //and then save pet as well as customer and return for response
        Pet savedPet = petRepository.save(pet);
        customerRepository.save(customer);
        return savedPet;
    }

    public void setPetAndCustomerRelation(Pet pet, Customer customer) {
        pet.setOwner(customer);
        customer.addPet(pet);
    }

    public Customer findCustomerById(Long ownerId) {
        return customerRepository.findById(ownerId).orElse(null);
    }

    public List<Pet> getAllPets() {
        return petRepository.findAll();
    }
    public Pet getPetById(Long id) {
        return petRepository.findById(id).orElse(null);
    }
    public void deletePetById(Long id) {
        petRepository.deleteById(id);
    }

    public List<Pet> getPetByOwner(Long ownerId) {
        return petRepository.findAllPetByOwnerId(ownerId);
    }
}
