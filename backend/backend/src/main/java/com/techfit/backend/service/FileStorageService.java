package com.techfit.backend.service;

import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.net.MalformedURLException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.UUID;

@Service
public class FileStorageService {

    // مسار المجلد الذي ستحفظ فيه الفيديوهات
    private final String UPLOAD_DIR = "uploads/videos/";

    public FileStorageService() {
        // إنشاء المجلد لو لم يكن موجوداً عند تشغيل السيرفر
        File directory = new File(UPLOAD_DIR);
        if (!directory.exists()) {
            directory.mkdirs();
        }
    }

    // دالة لحفظ الملف وإرجاع "اسم الملف الجديد"
    public String storeFile(MultipartFile file) throws IOException {
        // نغير اسم الملف لاسم عشوائي عشان ما تتكرر الأسماء
        String fileName = UUID.randomUUID().toString() + "_" + file.getOriginalFilename();
        
        Path targetLocation = Paths.get(UPLOAD_DIR + fileName);
        Files.copy(file.getInputStream(), targetLocation, StandardCopyOption.REPLACE_EXISTING);

        return fileName;
    }

    // --- هذه هي الدالة التي كانت ناقصة عندك ---
    // دالة لجلب ملف الفيديو كـ Resource للتحميل أو المشاهدة
    public Resource loadFileAsResource(String fileName) {
        try {
            Path filePath = Paths.get(UPLOAD_DIR).resolve(fileName).normalize();
            Resource resource = new UrlResource(filePath.toUri());
            
            if(resource.exists()) {
                return resource;
            } else {
                throw new RuntimeException("File not found " + fileName);
            }
        } catch (MalformedURLException e) {
            throw new RuntimeException("File not found " + fileName, e);
        }
    }
}