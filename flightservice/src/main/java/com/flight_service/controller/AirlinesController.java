package com.flight_service.controller;

import com.flight_service.dto.APIResponse;
import com.flight_service.dto.AirlinesDto;
import com.flight_service.service.AirlinesService;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/airlines")
public class AirlinesController {

    private AirlinesService airlinesService;

    public AirlinesController(AirlinesService airlinesService) {
        this.airlinesService = airlinesService;
    }

    @PostMapping("/addAirline")
    public ResponseEntity<APIResponse<String>> addAirlines(@RequestBody AirlinesDto airlinesDto){
        APIResponse<String> response = airlinesService.addAirlines(airlinesDto);
        return new ResponseEntity<>(response, HttpStatusCode.valueOf(response.getStatus()));
    }
}
