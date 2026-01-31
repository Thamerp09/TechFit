package com.techfit.backend.Controller;

import com.techfit.backend.model.Trainee;
import com.techfit.backend.repository.TraineeRepository;
import com.techfit.backend.service.MeasurementService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/measurements")
@CrossOrigin(origins = "*")
public class MeasurementController {

    @Autowired
    private MeasurementService measurementService;

    @Autowired
    private TraineeRepository traineeRepository;

    // 1. تسجيل وزن جديد (نستقبل ID المتدرب من الـ Body)
    @PostMapping("/track")
    public ResponseEntity<?> trackWeight(@RequestBody Map<String, Object> payload) {
        // التحويل الآمن للأرقام من JSON
        Long traineeId = Long.valueOf(payload.get("traineeId").toString());
        Double weight = Double.valueOf(payload.get("weight").toString());

        // نبحث عن المتدرب بالرقم المرسل
        Trainee trainee = traineeRepository.findById(traineeId)
                .orElseThrow(() -> new RuntimeException("Trainee not found with ID: " + traineeId));

        measurementService.trackWeight(trainee, weight);

        return ResponseEntity.ok("Weight updated successfully for trainee " + traineeId);
    }

    // 2. جلب التاريخ (نستقبل ID المتدرب من الرابط URL)
    // المثال: /api/measurements/history/5
    @GetMapping("/history/{traineeId}")
    public ResponseEntity<?> getHistory(@PathVariable Long traineeId) {

        Trainee trainee = traineeRepository.findById(traineeId)
                .orElseThrow(() -> new RuntimeException("Trainee not found with ID: " + traineeId));

        return ResponseEntity.ok(measurementService.getWeightHistory(trainee));
    }
}