package com.residentservice.Resident.Service.service;

import com.residentservice.Resident.Service.dto.ResidentDTO;

public interface ResidentService {

    ResidentDTO addResident(ResidentDTO residentDTO);
    ResidentDTO getResident(int id);
}
