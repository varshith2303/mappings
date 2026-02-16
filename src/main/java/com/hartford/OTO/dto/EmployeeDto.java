package com.hartford.OTO.dto;

import com.hartford.OTO.entity.Policy;
import jakarta.persistence.Entity;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;


@Data
@NoArgsConstructor
@AllArgsConstructor

public class EmployeeDto {
    private Long id;
    private String name;
    private String location;
    private List<PolicyDto> policy;
}
