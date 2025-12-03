package vt.edu.effort_estimatebackend.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data // Thanks, Lombok!
@Table(name = "skill_profile")
public class Profile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Based on the 'Overall Experience Level' from the image
    private String overallExperienceLevel; // e.g., "Intermediate"

    // This will store the key/value pairs of skills and levels
    // In a real app, you might make this a separate table,
    // but a String is simple for this example.
    @Column(columnDefinition = "TEXT")
    private String skillData; // e.g., JSON string of {"JavaScript": "3", "Python": "3"}
}