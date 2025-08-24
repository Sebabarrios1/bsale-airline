package com.bsaleAirline.bsale.controller;

import com.bsaleAirline.bsale.dto.CheckinResponseDTO;
import com.bsaleAirline.bsale.service.CheckinService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/flights")
public class CheckinController {

    private final CheckinService checkinService;

    public CheckinController(CheckinService checkinService) {
        this.checkinService = checkinService;
    }

    @GetMapping("/{id}/passengers")
    public ResponseEntity<CheckinResponseDTO> getCheckinSimulation(@PathVariable("id") Integer flightId) {
        return checkinService.simulateCheckin(flightId);
    }
}