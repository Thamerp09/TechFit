package com.techfit.backend.service;

import com.techfit.backend.repository.MachineRepository;
import com.techfit.backend.repository.TraineeRepository;
import com.techfit.backend.repository.WorkoutLogRepository;
import com.techfit.backend.model.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class WorkoutLogService {

    @Autowired
    private WorkoutLogRepository logRepository;

    @Autowired
    private TraineeRepository traineeRepository; // عشان نجيب المتدرب رقم 1

    @Autowired
    private MachineRepository machineRepository;

    // 1. تسجيل جلسة جديدة
    public WorkoutLog logSet(Long machineId, double weight, int reps, int sets) {
        // "الحيلة": نعتبر المستخدم دائماً هو رقم 1
        Trainee trainee = traineeRepository.findById(1L)
                .orElseThrow(() -> new RuntimeException("Trainee not found (Make sure ID 1 exists)"));

        Machine machine = machineRepository.findById(machineId)
                .orElseThrow(() -> new RuntimeException("Machine not found"));

        WorkoutLog log = new WorkoutLog();
        log.setTrainee(trainee);
        log.setMachine(machine);
        log.setWeight(weight);
        log.setReps(reps);
        log.setSets(sets);
        log.setCreatedAt(LocalDateTime.now()); // وقت التمرين الآن

        return logRepository.save(log);
    }

    // 2. ميزة "ذكرني بآخر وزن"
    public WorkoutLog getLastLogForMachine(Long machineId) {
        // نفس الحيلة: المستخدم رقم 1
        Trainee trainee = traineeRepository.findById(1L).orElseThrow();
        Machine machine = machineRepository.findById(machineId).orElseThrow();

        // نستخدم الاستعلام السحري اللي سويناه في Repository
        return logRepository.findTopByTraineeAndMachineOrderByCreatedAtDesc(trainee, machine)
                .orElse(null); // لو أول مرة يلعب، نرجع null
    }
}