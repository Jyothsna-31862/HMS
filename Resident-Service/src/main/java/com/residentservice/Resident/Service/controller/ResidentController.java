package com.residentservice.Resident.Service.controller;

import com.residentservice.Resident.Service.dto.ResidentDTO;
import com.residentservice.Resident.Service.entity.Resident;
import com.residentservice.Resident.Service.service.ResidentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/residents")
public class ResidentController {

    private ResidentService residentService;
    @PostMapping
    public ResponseEntity<ResidentDTO> saveResident(@RequestBody ResidentDTO residentDTO){
        ResidentDTO savedResident=residentService.addResident(residentDTO);
        return new ResponseEntity<>(savedResident, HttpStatus.CREATED);
    }
}
