package com.techfit.backend.Controller;

import com.techfit.backend.service.WorkoutLogService;
import com.techfit.backend.model.WorkoutLog;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/logs")
@CrossOrigin(origins = "*")
public class WorkoutLogController {

    @Autowired
    private WorkoutLogService logService;

    // 1. تسجيل جلسة (POST)
    @PostMapping("/add")
    public ResponseEntity<?> addLog(@RequestBody Map<String, Object> payload) {
        // نستقبل البيانات كـ Map لأننا لا نملك DTO حالياً
        Long machineId = Long.valueOf(payload.get("machineId").toString());
        int weight = Integer.parseInt(payload.get("weight").toString());
        int reps = Integer.parseInt(payload.get("reps").toString());
        int sets = Integer.parseInt(payload.get("sets").toString());

        WorkoutLog savedLog = logService.logSet(machineId, weight, reps, sets);
        return ResponseEntity.ok(savedLog);
    }

    // 2. جلب آخر تمرين (GET)
    @GetMapping("/last/{machineId}")
    public ResponseEntity<?> getLastLog(@PathVariable Long machineId) {
        WorkoutLog lastLog = logService.getLastLogForMachine(machineId);

        if (lastLog == null) {
            return ResponseEntity.ok("First time playing this machine!");
        }
        return ResponseEntity.ok(lastLog);
    }
}