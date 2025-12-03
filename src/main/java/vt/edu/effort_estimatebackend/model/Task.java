package vt.edu.effort_estimatebackend.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "task")
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title; // e.g., "Implement REST API"
    private String complexity; // e.g., "Medium" or "High"
    private String baseHours; // e.g., "20h base"

    // Category and technologies needed for the task
    private String category; // e.g., "Backend Development"
    @Column(columnDefinition = "TEXT")
    private String technologies; // e.g., "Node.js, Express.js, MongoDB"
}