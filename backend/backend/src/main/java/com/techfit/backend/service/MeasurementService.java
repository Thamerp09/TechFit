package com.techfit.backend.service;

import java.time.LocalDate;
import java.util.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.techfit.backend.model.*;
import com.techfit.backend.repository.*;

@Service
public class MeasurementService {

    @Autowired
    private BodyMeasurementRepository measurementRepository;

    @Autowired
    private TraineeRepository traineeRepository; // عشان نحدث الوزن الحالي في البروفايل

    public void trackWeight(Trainee trainee, Double newWeight) {
        LocalDate today = LocalDate.now();

        //  هل يوجد قياس لهذا الشخص اليوم؟
        Optional<BodyMeasurement> existingMeasurement = measurementRepository.findByTraineeAndDate(trainee, today);

        if (existingMeasurement.isPresent()) {
            // سيناريو التعديل: وجدنا سجل لليوم، نحدث القيمة فقط
            BodyMeasurement measurement = existingMeasurement.get();
            measurement.setWeight(newWeight);
            measurementRepository.save(measurement);
        } else {
            // سيناريو: أول مرة يقيس وزنه اليوم
            BodyMeasurement measurement = new BodyMeasurement();
            measurement.setTrainee(trainee);
            measurement.setDate(today);
            measurement.setWeight(newWeight);
            measurementRepository.save(measurement);
        }

        //    تحديث الوزن في البروفايل الأساسي   (Calories, BMI)
        trainee.setWeight(newWeight);
        traineeRepository.save(trainee);
    }

    // دالة تجيب البيانات للرسم البياني
    public List<BodyMeasurement> getWeightHistory(Trainee trainee) {
        return measurementRepository.findByTraineeOrderByDateAsc(trainee);
    }
}