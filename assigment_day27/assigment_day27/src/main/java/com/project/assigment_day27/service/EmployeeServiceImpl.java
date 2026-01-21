package com.project.assigment_day27.service;

import com.project.assigment_day27.dto.EmployeeRequestDTO;
import com.project.assigment_day27.dto.EmployeeResponseDTO;
import com.project.assigment_day27.entity.EmployeeEntity;
import com.project.assigment_day27.exception.EmployeeNotFoundException;
import com.project.assigment_day27.repository.EmployeeRepository;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository repository;

    public EmployeeServiceImpl(EmployeeRepository repository) {
        this.repository = repository;
    }

    private static final Logger log =
            LoggerFactory.getLogger(EmployeeServiceImpl.class);

    // CREATE
    @Override
    @CacheEvict(value = {"employee", "employees"}, allEntries = true)
    public EmployeeResponseDTO create(EmployeeRequestDTO request) {
        log.info("Creating employee with email={}", request.getEmail());

        EmployeeEntity entity = mapToEntity(request);
        EmployeeEntity saved = repository.save(entity);

        log.info("Employee created with id={}", saved.getId());

        return mapToResponse(saved);
    }


    // GET BY ID
    @Override
    @Cacheable(value = "employees", key = "#id")
    public EmployeeResponseDTO getById(Long id) {

        log.info("Fetching employee with id={}", id);

        EmployeeEntity employee = repository.findById(id)
                .orElseThrow(() -> {
                    log.warn("Employee not found with id={}", id);
                    return new EmployeeNotFoundException(id);
                });

        return mapToResponse(employee);
    }

    // GET ALL
    @Override
    @Cacheable(value = "employees")
    public List<EmployeeResponseDTO> getAll() {
        return repository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    // UPDATE
    @Override
    @CacheEvict(value = {"employee", "employees"}, allEntries = true)
    public EmployeeResponseDTO update(Long id, EmployeeRequestDTO request) {
        EmployeeEntity employee = repository.findById(id)
                .orElseThrow(() -> new EmployeeNotFoundException(id));

        employee.setName(request.getName());
        employee.setEmail(request.getEmail());
        employee.setPosition(request.getPosition());
        employee.setSalary(request.getSalary());
        employee.setStatus(request.getStatus());

        return mapToResponse(repository.save(employee));
    }

    // DELETE
    @Override
    @CacheEvict(value = {"employee", "employees"}, allEntries = true)
    public void delete(Long id) {
        log.info("Deleting employee with id={}", id);

        EmployeeEntity employee = repository.findById(id)
                .orElseThrow(() -> new EmployeeNotFoundException(id));

        repository.delete(employee);

        log.info("Employee deleted with id={}", id);
    }

    private EmployeeEntity mapToEntity(EmployeeRequestDTO dto) {
        EmployeeEntity employee = new EmployeeEntity();
        employee.setName(dto.getName());
        employee.setEmail(dto.getEmail());
        employee.setPosition(dto.getPosition());
        employee.setSalary(dto.getSalary());
        employee.setStatus(dto.getStatus());
        return employee;
    }

    private EmployeeResponseDTO mapToResponse(EmployeeEntity employee) {
        EmployeeResponseDTO dto = new EmployeeResponseDTO();
        dto.setId(employee.getId());
        dto.setName(employee.getName());
        dto.setEmail(employee.getEmail());
        dto.setPosition(employee.getPosition());
        dto.setStatus(employee.getStatus());
        return dto;
    }
}
