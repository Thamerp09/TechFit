package com.techfit.backend.repository;

import com.techfit.backend.model.Trainee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TraineeRepository extends JpaRepository<Trainee, Long> {
    // هنا ممكن تضيف دوال بحث خاصة، مثلاً البحث عن كل المتدربين المبتدئين
}