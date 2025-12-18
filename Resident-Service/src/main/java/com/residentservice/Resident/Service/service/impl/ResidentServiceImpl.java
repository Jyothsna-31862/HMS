package com.residentservice.Resident.Service.service.impl;

import com.residentservice.Resident.Service.dto.ResidentDTO;
import com.residentservice.Resident.Service.dto.ResidentMapper;
import com.residentservice.Resident.Service.entity.Resident;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.residentservice.Resident.Service.repository.ResidentRepository;
import com.residentservice.Resident.Service.service.ResidentService;

@Service
@RequiredArgsConstructor
public class ResidentServiceImpl implements ResidentService {

    private final ResidentRepository residentRepository;
    private final ResidentMapper residentMapper;

    @Override
    public ResidentDTO addResident(ResidentDTO residentDTO) {
        Resident resident=residentMapper.toEntity(residentDTO);
        Resident savedResident=residentRepository.save(resident);
        return residentMapper.toDTO(savedResident);

    }

    @Override
    public ResidentDTO getResident(int id) {
        return null;
    }
}
