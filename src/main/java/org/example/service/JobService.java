package org.example.service;
import org.example.model.Job;
import java.util.List;

public interface JobService {
    List<Job> findAll();
    Job save(Job job);
    Job findById(Long id);
    List<Job> filterBySalary(int minSalary); // Логика из Пункта 3
}