package com.example.batchdemo.web;

import org.springframework.batch.core.Job;
import org.springframework.batch.core.JobExecution;
import org.springframework.batch.core.JobParameters;
import org.springframework.batch.core.JobParametersBuilder;
import org.springframework.batch.core.launch.JobLauncher;

import org.springframework.batch.core.explore.JobExplorer;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Date;

@RestController
@RequestMapping("/api/jobs")
public class JobController {

    private final JobLauncher jobLauncher;
    private final Job importUserJob;
    private final JobExplorer jobExplorer;

    public JobController(JobLauncher jobLauncher, Job importUserJob, JobExplorer jobExplorer) {
        this.jobLauncher = jobLauncher;
        this.importUserJob = importUserJob;
        this.jobExplorer = jobExplorer;
    }

    @PostMapping("/run")
    public ResponseEntity<String> runJob() throws Exception {
        JobParameters params = new JobParametersBuilder()
                .addLong("time", new Date().getTime())
                .toJobParameters();
        JobExecution exec = jobLauncher.run(importUserJob, params);
        return ResponseEntity.ok("Job started. Execution id: " + exec.getId());
    }

    @GetMapping("/status/{executionId}")
    public ResponseEntity<String> status(@PathVariable Long executionId) {
        JobExecution jobExecution = jobExplorer.getJobExecution(executionId);
        if (jobExecution == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok("Status: " + jobExecution.getStatus().toString());
    }
}
