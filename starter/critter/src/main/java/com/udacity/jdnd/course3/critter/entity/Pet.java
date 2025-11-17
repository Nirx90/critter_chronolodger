package com.udacity.jdnd.course3.critter.entity;

import com.udacity.jdnd.course3.critter.pet.PetType;
import jakarta.persistence.*;
import org.hibernate.annotations.Nationalized;

import java.time.LocalDate;

@Entity
public class Pet {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @Enumerated(EnumType.STRING)
    private PetType type;

    private LocalDate birthDate;
    private String notes;

    @ManyToOne(targetEntity = Customer.class)
    private Customer owner;

    public Long getPetId() {
        return id;
    }

    public void setPetId(Long petId) {
        this.id = petId;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public LocalDate getBirthDate() {
        return birthDate;
    }
    public void setBirthDate(LocalDate birthDate) {
        this.birthDate = birthDate;
    }
    public String getNotes() {
        return notes;
    }
    public void setNotes(String notes) {
        this.notes = notes;
    }
    public void setPetType(PetType petType) {
        this.type = petType;
    }
    public PetType getPetType() {
        return type;
    }

    public void setOwner(Customer owner) {
        this.owner = owner;
    }
    public Customer getOwner() {
        return owner;
    }
}
