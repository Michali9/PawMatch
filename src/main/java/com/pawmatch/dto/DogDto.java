package com.pawmatch.dto;


public record DogDto(
        Long id,
        Long ownerId,
        String name,
        Integer age,
        String breed,
        String gender,
        String size,
        String description,
        Integer energyLevel,
        String lookingFor,
        String city,
        String photoUrl
) {}
