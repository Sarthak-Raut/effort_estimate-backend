package vt.edu.effort_estimatebackend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import vt.edu.effort_estimatebackend.model.Profile;

@Repository
public interface ProfileRepository extends JpaRepository<Profile, Long> {
    // Spring Data JPA automatically provides save(), findById(), etc.
}