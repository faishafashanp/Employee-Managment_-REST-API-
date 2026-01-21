package com.project.assigment_day27.service;

import com.project.assigment_day27.dto.EmployeeRequestDTO;
import com.project.assigment_day27.dto.EmployeeResponseDTO;

import java.util.List;

public interface EmployeeService {
    EmployeeResponseDTO create(EmployeeRequestDTO request);
    EmployeeResponseDTO getById(Long id);
    List<EmployeeResponseDTO> getAll();
    EmployeeResponseDTO update(Long id, EmployeeRequestDTO request);
    void delete(Long id);
}
