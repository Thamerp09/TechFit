package com.techfit.backend.model;

import jakarta.persistence.*;

@Entity
public class Machine {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name; // 1. الاسم
    private String videoUrl; // 2. رابط الفيديو (اسم الملف)

    private String targetMuscle; // 3. يستهدف إيش؟ (مثلاً: أرجل، صدر)

    @Column(columnDefinition = "TEXT")
    private String description; // 4. الوصف

    // 5. العضلات (ممكن تكون نصوص مفصولة بفواصل)
    private String primaryMuscles; // Quadriceps
    private String secondaryMuscles; // Glutes, Calves

    public void setId(Long id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setVideoUrl(String videoUrl) {
        this.videoUrl = videoUrl;
    }

    public void setTargetMuscle(String targetMuscle) {
        this.targetMuscle = targetMuscle;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setPrimaryMuscles(String primaryMuscles) {
        this.primaryMuscles = primaryMuscles;
    }

    public void setSecondaryMuscles(String secondaryMuscles) {
        this.secondaryMuscles = secondaryMuscles;
    }

}