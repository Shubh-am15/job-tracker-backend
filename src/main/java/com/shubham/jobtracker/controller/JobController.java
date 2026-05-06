package com.shubham.jobtracker.controller;

import com.shubham.jobtracker.dto.JobRequestDTO;
import com.shubham.jobtracker.dto.JobResponseDTO;
import com.shubham.jobtracker.entity.Job;
import com.shubham.jobtracker.entity.JobStatus;
import com.shubham.jobtracker.service.JobService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/jobs")
@RequiredArgsConstructor
public class JobController {

    private final JobService jobService;

    @PostMapping
    public JobResponseDTO createJob(@Valid @RequestBody JobRequestDTO request) {
        return jobService.createJob(request);
    }

    @GetMapping
    public List<JobResponseDTO> getJobs(@RequestParam(required = false) JobStatus status) {

        if (status != null) {
            return jobService.getJobsByStatus(status);
        }

        return jobService.getAllJobs();
    }

    @PutMapping("/{id}")
    public Job updateJob(@PathVariable Long id, @RequestBody Job job) {
        return jobService.updateJob(id, job);
    }


    @GetMapping("/{id}")
    public Job getJobById(@PathVariable Long id) {
        System.out.println("Controller hit with id: " + id);
        return jobService.getJobById(id);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteJob(@PathVariable Long id) {
        jobService.deleteJob(id);
        return ResponseEntity.ok("Job deleted successfully");
    }


}