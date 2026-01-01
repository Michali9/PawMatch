package com.pawmatch.controller;

import com.pawmatch.dto.DogDto;
import com.pawmatch.entity.Dog;
import com.pawmatch.repository.DogRepository;
import org.springframework.web.bind.annotation.*;


import java.util.List;

@RestController
@RequestMapping("/api/dogs")
public class DogController {

    private final DogRepository dogRepository;

    public DogController(DogRepository dogRepository) {
        this.dogRepository = dogRepository;
    }

    @GetMapping("/city/{city}")
    public List<DogDto> getDogsByCity(@PathVariable String city) {
        return dogRepository.findAllByCity(city).stream()
                .map(this::toDto)
                .toList();
    }

    @GetMapping("/owner-email/{email}")
    public List<DogDto> getDogsByOwnerEmail(@PathVariable String email) {
        return dogRepository.findAllByOwnerEmail(email).stream()
                .map(this::toDto)
                .toList();
    }

    private DogDto toDto(Dog d) {
        return new DogDto(
                d.getId(),
                d.getOwner().getId(),
                d.getName(),
                d.getAge(),
                d.getBreed(),
                d.getGender(),
                d.getSize(),
                d.getDescription(),
                d.getEnergyLevel(),
                d.getLookingFor(),
                d.getCity(),
                d.getPhotoUrl()
        );
    }
}
