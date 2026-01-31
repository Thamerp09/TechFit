package com.techfit.backend.service;

import com.techfit.backend.repository.MachineRepository;
import com.techfit.backend.model.Machine;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import java.util.List;
import java.util.Optional;

@Service
public class MachineService {

    @Autowired
    private MachineRepository machineRepository;

    @Autowired
    private FileStorageService fileStorageService; // استدعاء خدمة الملفات

    // 1. إضافة جهاز جديد مع فيديو
    public Machine addMachine(Machine machine, MultipartFile videoFile) throws IOException {
        // أطلب من خدمة الملفات حفظ الفيديو وأعطيني الاسم
        String videoFileName = fileStorageService.storeFile(videoFile);

        // خزن الاسم في المودل
        machine.setVideoUrl(videoFileName);

        // احفظ البيانات في MySQL
        return machineRepository.save(machine);
    }

    // 2. جلب جهاز بالـ ID (عشان الـ QR Code)
    public Machine getMachineById(Long id) {
        return machineRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Device not found with id: " + id));
    }

    // 3. جلب كل الأجهزة (عشان قائمة التمارين)
    public List<Machine> getAllMachines() {
        return machineRepository.findAll();
    }
}
