package com.techfit.backend.Controller;

import com.techfit.backend.model.Machine;
import com.techfit.backend.service.FileStorageService;
import com.techfit.backend.service.MachineService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api/machines")
@CrossOrigin(origins = "*") // للسماح لـ Flutter بالاتصال
public class MachineController {

    @Autowired
    private MachineService machineService;

    @Autowired
    private FileStorageService fileStorageService;

    // 1. رفع جهاز جديد (بيانات + فيديو)
    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<?> createMachine(
            @RequestParam("name") String name,
            @RequestParam("description") String description,
            @RequestParam("targetMuscle") String targetMuscle,
            @RequestParam("primaryMuscles") String primaryMuscles,
            @RequestParam("secondaryMuscles") String secondaryMuscles,
            @RequestParam("video") MultipartFile videoFile // ملف الفيديو
    ) {
        try {
            // نجمع البيانات في أوبجكت واحد
            Machine machine = new Machine();
            machine.setName(name);
            machine.setDescription(description);
            machine.setTargetMuscle(targetMuscle);
            machine.setPrimaryMuscles(primaryMuscles);
            machine.setSecondaryMuscles(secondaryMuscles);

            // نرسل الأوبجكت + الفيديو للسيرفيس
            Machine savedMachine = machineService.addMachine(machine, videoFile);
            return ResponseEntity.ok(savedMachine);

        } catch (IOException e) {
            return ResponseEntity.badRequest().body("Failed to upload video: " + e.getMessage());
        }
    }

    // 2. جلب جميع الأجهزة (JSON فقط يحتوي على رابط الفيديو)
    @GetMapping
    public List<Machine> getAllMachines() {
        return machineService.getAllMachines();
    }

    // 3. جلب جهاز واحد بالـ ID (للمسح بالكاميرا)
    @GetMapping("/{id}")
    public ResponseEntity<?> getMachineById(@PathVariable Long id) {
        try {
            Machine machine = machineService.getMachineById(id);
            return ResponseEntity.ok(machine);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // 4. رابط تشغيل الفيديو (Streaming)
    // هذا الرابط سيستخدمه Flutter داخل مشغل الفيديو
    // مثال: http://localhost:8000/api/machines/video/xyz-123.mp4
    @GetMapping("/video/{fileName:.+}")
    public ResponseEntity<Resource> downloadFile(@PathVariable String fileName) {
        Resource resource = fileStorageService.loadFileAsResource(fileName);

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=\"" + resource.getFilename() + "\"")
                .body(resource);
    }
}