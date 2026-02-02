package org.example.model;

import jakarta.persistence.*;
import java.util.Objects;

@Entity
@Table(name = "jobs")
public class Job {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String company;
    private int salary;

    // Пункт 1: Конструкторы
    public Job() {}

    // Пункт 9: Паттерн Builder (внутренний класс)
    public static class Builder {
        private final Job job = new Job();
        public Builder title(String t) { job.title = t; return this; }
        public Builder company(String c) { job.company = c; return this; }
        public Builder salary(int s) { job.salary = s; return this; }
        public Job build() { return job; }
    }

    // Пункт 1: Геттеры и сеттеры
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getCompany() { return company; }
    public void setCompany(String company) { this.company = company; }
    public int getSalary() { return salary; }
    public void setSalary(int salary) { this.salary = salary; }

    // Пункт 1: equals, hashCode, toString
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Job job)) return false;
        return salary == job.salary && Objects.equals(id, job.id) &&
                Objects.equals(title, job.title) && Objects.equals(company, job.company);
    }

    @Override
    public int hashCode() { return Objects.hash(id, title, company, salary); }

    @Override
    public String toString() {
        return String.format("Job[id=%d, title='%s', company='%s', salary=%d]", id, title, company, salary);
    }
}