package org.example.service;

import org.example.exception.*;
import org.example.model.Job;
import org.example.repository.JobRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class JobServiceImpl implements JobService {
    private final JobRepository repo;

    public JobServiceImpl(JobRepository repo) { this.repo = repo; }

    @Override
    public List<Job> findAll() { return repo.findAll(); }

    @Override
    public Job save(Job job) {
        if (job.getSalary() < 0) throw new InvalidJobDataException("Зарплата не может быть < 0");
        return repo.save(job);
    }

    @Override
    public Job findById(Long id) {
        return repo.findById(id).orElseThrow(() -> new JobNotFoundException("ID не найден: " + id));
    }

    @Override
    public List<Job> filterBySalary(int minSalary) {
        // Пункт 8: Лямбды и Stream API
        return repo.findAll().stream()
                .filter(j -> j.getSalary() >= minSalary)
                .collect(Collectors.toList());
    }
}