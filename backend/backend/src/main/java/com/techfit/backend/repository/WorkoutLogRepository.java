package com.techfit.backend.repository;

import com.techfit.backend.model.*;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface WorkoutLogRepository extends JpaRepository<WorkoutLog, Long> {

    // "هات لي أول واحد، ورتبهم بالتاريخ من الجديد للقديم"
    Optional<WorkoutLog> findTopByTraineeAndMachineOrderByCreatedAtDesc(Trainee trainee, Machine machine);

}