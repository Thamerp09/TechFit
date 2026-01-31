package com.techfit.backend.repository;

import java.time.LocalDate;
import java.util.*;
import com.techfit.backend.model.*;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BodyMeasurementRepository extends JpaRepository<BodyMeasurement, Long> {

    // ابحث لي عن قياس لهذا المتدرب في هذا التاريخ المحدد
    Optional<BodyMeasurement> findByTraineeAndDate(Trainee trainee, LocalDate date);

    // دالة لجلب كل التاريخ مرتباً (للرسم البياني)
    List<BodyMeasurement> findByTraineeOrderByDateAsc(Trainee trainee);
}