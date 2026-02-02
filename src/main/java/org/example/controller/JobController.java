package org.example.controller;

import org.example.model.Job;
import org.example.service.JobService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/jobs")
public class JobController {
    private final JobService service; // Зависимость от интерфейса (SOLID DIP)

    public JobController(JobService service) { this.service = service; }

    @GetMapping
    public List<Job> getAll() { return service.findAll(); }

    @PostMapping
    public Job create(@RequestBody Job job) { return service.save(job); }

    @GetMapping("/{id}")
    public Job getOne(@PathVariable Long id) { return service.findById(id); }

    @GetMapping("/filter")
    public List<Job> filter(@RequestParam int minSalary) {
        return service.filterBySalary(minSalary);
    }

}