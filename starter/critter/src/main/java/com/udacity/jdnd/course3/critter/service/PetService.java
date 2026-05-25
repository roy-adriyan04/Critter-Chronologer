package com.udacity.jdnd.course3.critter.service;

import com.udacity.jdnd.course3.critter.pet.Pet;
import com.udacity.jdnd.course3.critter.repository.CustomerRepository;
import com.udacity.jdnd.course3.critter.repository.PetRepository;
import com.udacity.jdnd.course3.critter.user.Customer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
@Transactional
public class PetService {

    @Autowired
    private PetRepository petRepository;

    @Autowired
    private CustomerRepository customerRepository;

    public Pet savePet(Pet pet, long ownerId) {
        java.util.Optional<Customer> optCustomer = customerRepository.findById(ownerId);
        if (optCustomer.isEmpty()) {
            throw new UnsupportedOperationException("Customer not found");
        }
        Customer customer = optCustomer.get();
        pet.setOwner(customer);
        Pet savedPet = petRepository.save(pet);
        if (customer.getPets() == null) {
            customer.setPets(new ArrayList<>());
        }
        customer.getPets().add(savedPet);
        customerRepository.save(customer);
        return savedPet;
    }

    public Pet getPet(long petId) {
        java.util.Optional<Pet> optionalPet = petRepository.findById(petId);
        if (optionalPet.isEmpty()) {
            throw new UnsupportedOperationException("Pet not found");
        }
        return optionalPet.get();
    }

    public List<Pet> getPets() {
        return petRepository.findAll();
    }

    public List<Pet> getPetsByOwner(long ownerId) {
        return petRepository.findAllByOwnerId(ownerId);
    }
}
