package com.residentservice.Resident.Service.repository;

import com.residentservice.Resident.Service.entity.Resident;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ResidentRepository extends JpaRepository<Resident,Long> {
}
