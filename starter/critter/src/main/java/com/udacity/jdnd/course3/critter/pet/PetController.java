package com.udacity.jdnd.course3.critter.pet;

import com.udacity.jdnd.course3.critter.entity.Pet;
import com.udacity.jdnd.course3.critter.repository.PetRepository;
import com.udacity.jdnd.course3.critter.service.PetService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Handles web requests related to Pets.
 */
@RestController
@RequestMapping("/pet")
public class PetController {

    private final PetService petService;

    public PetController( PetService petService) {
        this.petService = petService;
    }
    @PostMapping
    public PetDTO savePet(@RequestBody PetDTO petDTO) {
        Pet pet = convertPetDTOtoPetEntity(petDTO);
        pet = petService.save(pet, petDTO.getOwnerId());

        return convertPetEntityToPetDTO(pet);
    }

    @GetMapping("/{petId}")
    public PetDTO getPet(@PathVariable long petId) {
        Pet pet = petService.getPetById(petId);
        return convertPetEntityToPetDTO(pet);
    }

    @GetMapping
    public List<PetDTO> getPets(){
        return petService.getAllPets().stream().map(this::convertPetEntityToPetDTO).collect(Collectors.toList());
    }

    @GetMapping("/owner/{ownerId}")
    public List<PetDTO> getPetsByOwner(@PathVariable long ownerId) {
        return petService.getPetByOwner(ownerId).stream().map(this::convertPetEntityToPetDTO).collect(Collectors.toList());
    }

    private PetDTO convertPetEntityToPetDTO(Pet petEntity) {
        PetDTO petDTO = new PetDTO();
        petDTO.setId(petEntity.getPetId());
        petDTO.setName(petEntity.getName());
        petDTO.setBirthDate(petEntity.getBirthDate());
        petDTO.setNotes(petEntity.getNotes());
        petDTO.setType(petEntity.getPetType());
        petDTO.setOwnerId(petEntity.getOwner().getId());

        return petDTO;
    }

    private Pet convertPetDTOtoPetEntity(PetDTO petDTO) {
        Pet petEntity = new Pet();
        petEntity.setName(petDTO.getName());
        petEntity.setBirthDate(petDTO.getBirthDate());
        petEntity.setNotes(petDTO.getNotes());
        petEntity.setPetType(petDTO.getType());

        return petEntity;
    }
}
