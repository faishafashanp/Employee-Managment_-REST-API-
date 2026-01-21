package com.project.assigment_day27.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class EmployeeRequestDTO {
    private String name;
    private String email;
    private String position;
    private Double salary;
    private String status;
}
