package com.shubham.jobtracker.repository;

import com.shubham.jobtracker.entity.Job;
import com.shubham.jobtracker.entity.JobStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface JobRepository extends JpaRepository<Job, Long> {

    List<Job> findByStatus(String status);

    List<Job> findByUserEmail(String email);
    List<Job> findByUserEmailAndStatus(String email, JobStatus status);
}