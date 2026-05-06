package com.shubham.jobtracker.dto;

import com.shubham.jobtracker.entity.JobStatus;
import lombok.Builder;
import lombok.Data;
import java.time.LocalDate;

@Data
@Builder
public class JobResponseDTO {

    private Long id;
    private String company;
    private String role;
    private JobStatus status;
    private LocalDate appliedDate;
    private String notes;
}