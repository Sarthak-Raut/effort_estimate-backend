package vt.edu.effort_estimatebackend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import vt.edu.effort_estimatebackend.model.Task;

import java.util.List;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {
    // We can add custom methods here, but JpaRepository already gives us findAll()
}