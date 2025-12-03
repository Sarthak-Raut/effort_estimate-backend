package vt.edu.effort_estimatebackend.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import vt.edu.effort_estimatebackend.model.Profile;
import vt.edu.effort_estimatebackend.model.Task;
import vt.edu.effort_estimatebackend.repository.ProfileRepository;
import vt.edu.effort_estimatebackend.repository.TaskRepository;

import java.util.List;

@RestController
@RequestMapping("/api") // All endpoints start with /api
public class DataController {

    @Autowired
    private ProfileRepository profileRepository;

    @Autowired
    private TaskRepository taskRepository;

    // --- 1. POST /api/profile Endpoint ---
    /**
     * Implement POST /api/profile endpoint to save skill profile to DB.
     */
    @PostMapping("/profile")
    public ResponseEntity<Profile> saveProfile(@RequestBody Profile profile) {
        // You save the profile using the repository. Simple!
        Profile savedProfile = profileRepository.save(profile);

        // Then, you return the saved profile with a 201 Created status.
        return new ResponseEntity<>(savedProfile, HttpStatus.CREATED);
    }


    // --- 2. GET /api/tasks Endpoint ---
    /**
     * Implement GET /api/tasks endpoint to retrieve all tasks from DB.
     */
    @GetMapping("/tasks")
    public ResponseEntity<List<Task>> getAllTasks() {
        // Find all the tasks from your repository.
        List<Task> tasks = taskRepository.findAll();

        // If the list is not empty, send it back with a 200 OK.
        if (!tasks.isEmpty()) {
            return new ResponseEntity<>(tasks, HttpStatus.OK);
        }

        // If there are no tasks, send a 204 No Content.
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}