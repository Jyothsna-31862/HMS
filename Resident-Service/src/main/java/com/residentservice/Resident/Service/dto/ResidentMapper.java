package com.residentservice.Resident.Service.dto;

import com.residentservice.Resident.Service.entity.Resident;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ResidentMapper {

    Resident toEntity(ResidentDTO dto);

    ResidentDTO toDTO(Resident resident);
}
