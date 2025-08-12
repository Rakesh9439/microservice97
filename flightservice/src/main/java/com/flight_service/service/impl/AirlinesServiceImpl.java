package com.flight_service.service.impl;

import com.flight_service.dto.APIResponse;
import com.flight_service.dto.AirlinesDto;
import com.flight_service.entity.Airlines;
import com.flight_service.repository.AirlinesRepository;
import com.flight_service.service.AirlinesService;
import org.springframework.stereotype.Service;

@Service
public class AirlinesServiceImpl implements AirlinesService {

    private AirlinesRepository airlinesRepository;

    public AirlinesServiceImpl(AirlinesRepository airlinesRepository) {
        this.airlinesRepository = airlinesRepository;
    }

    @Override
    public APIResponse<String> addAirlines(AirlinesDto airlinesDto) {

        // Check if airline code already exists

        if (airlinesRepository.existsByCode(airlinesDto.getCode())) {
            APIResponse response = new APIResponse<>();
            response.setMessage("Airlines added Failed !");
            response.setStatus(500);
            response.setData("Airline with code '" + airlinesDto.getCode() + "' already exists.");

            return response;
        }


        // Check if airline name already exists

        if (airlinesRepository.existsByName(airlinesDto.getName())) {
            APIResponse response = new APIResponse<>();
            response.setMessage("Airlines added Failed !");
            response.setStatus(500);
            response.setData("Airline with name '" + airlinesDto.getName() + "' already exists.");
            return response;
        }

        // Convert DTO to entity

        // Map DTO to entity

        Airlines airline = new Airlines();
        airline.setName(airlinesDto.getName());
        airline.setCode(airlinesDto.getCode());
        airline.setHeadquarters(airlinesDto.getHeadquarters());
        airline.setContactNumber(airlinesDto.getContactNumber());
        airline.setEmail(airlinesDto.getEmail());
        airline.setLogoUrl(airlinesDto.getLogoUrl());


        // Save to DB
        Airlines savedAirline = airlinesRepository.save(airline);


        // Map saved entity back to DTO
        AirlinesDto savedDto = new AirlinesDto();
        savedDto.setId(savedAirline.getId());
        savedDto.setName(savedAirline.getName());
        savedDto.setCode(savedAirline.getCode());
        savedDto.setHeadquarters(savedAirline.getHeadquarters());
        savedDto.setContactNumber(savedAirline.getContactNumber());
        savedDto.setEmail(savedAirline.getEmail());
        savedDto.setLogoUrl(savedAirline.getLogoUrl());


        if (savedAirline == null) {
            throw new RuntimeException("Airlines added failed");
        }

        APIResponse response = new APIResponse<>();
        response.setMessage("Airline added successfully");
        response.setStatus(201);
        response.setData(savedDto);
        return response;
    }
}
