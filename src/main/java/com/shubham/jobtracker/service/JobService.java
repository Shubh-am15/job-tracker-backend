package com.shubham.jobtracker.service;

import com.shubham.jobtracker.dto.JobRequestDTO;
import com.shubham.jobtracker.dto.JobResponseDTO;
import com.shubham.jobtracker.entity.Job;
import com.shubham.jobtracker.entity.JobStatus;
import com.shubham.jobtracker.entity.User;
import com.shubham.jobtracker.exception.ResourceNotFoundException;
import com.shubham.jobtracker.repository.JobRepository;
import com.shubham.jobtracker.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class JobService {

    private final JobRepository jobRepository;
    private final UserRepository userRepository;

    private JobResponseDTO mapToResponse(Job job) {
        return JobResponseDTO.builder()
                .id(job.getId())
                .company(job.getCompany())
                .role(job.getRole())
                .status(job.getStatus())
                .appliedDate(job.getAppliedDate())
                .notes(job.getNotes())
                .build();
    }

    public JobResponseDTO createJob(JobRequestDTO request) {

        String email = getLoggedInUserEmail();

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Job job = Job.builder()
                .company(request.getCompany())
                .role(request.getRole())
                .status(request.getStatus())
                .appliedDate(request.getAppliedDate())
                .notes(request.getNotes())
                .user(user)
                .build();

        Job savedJob = jobRepository.save(job);

        return mapToResponse(savedJob);
    }

    public List<JobResponseDTO> getAllJobs() {

        String email = getLoggedInUserEmail();

        return jobRepository.findByUserEmail(email)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    public Job updateJob(Long id, Job updatedJob) {

        Job job = jobRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Job not found with id: " + id));

        job.setCompany(updatedJob.getCompany());
        job.setRole(updatedJob.getRole());
        job.setStatus(updatedJob.getStatus());
        job.setAppliedDate(updatedJob.getAppliedDate());
        job.setNotes(updatedJob.getNotes());

        return jobRepository.save(job);
    }

    public Job getJobById(Long id) {
        return jobRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Job not found with id: " + id));
    }

    public void deleteJob(Long id) {

        Job job = jobRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Job not found with id: " + id));

        jobRepository.delete(job);
    }

    public List<JobResponseDTO> getJobsByStatus(JobStatus status) {

        String email = getLoggedInUserEmail();

        return jobRepository.findByUserEmailAndStatus(email, status)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    private String getLoggedInUserEmail() {
        return SecurityContextHolder.getContext().getAuthentication().getName();
    }
}