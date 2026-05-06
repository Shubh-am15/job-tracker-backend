package com.shubham.jobtracker.dto;

import com.shubham.jobtracker.entity.JobStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;

@Data
public class JobRequestDTO {

    @NotBlank(message = "Company is required")
    private String company;

    @NotBlank(message = "Role is required")
    private String role;

    @NotNull(message = "Status is required")
    private JobStatus status;

    @NotNull(message = "Applied date is required")
    private LocalDate appliedDate;

    private String notes;
}