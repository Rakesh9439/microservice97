package com.flight_service.service;

import com.flight_service.dto.APIResponse;
import com.flight_service.dto.AirlinesDto;

public interface AirlinesService {

    APIResponse<String> addAirlines(AirlinesDto airlinesDto);
}
