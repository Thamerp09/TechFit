package com.techfit.backend.model;

import java.time.LocalDateTime;

import jakarta.persistence.*;

@Entity
public class WorkoutLog {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // الربط: من لعب هذا التمرين؟
    @ManyToOne
    @JoinColumn(name = "trainee_id")
    private Trainee trainee;

    // الربط: على أي جهاز لعب؟
    @ManyToOne
    @JoinColumn(name = "machine_id")
    private Machine machine;

    // 6. البيانات المتغيرة
    private Double weight; // الوزن
    private Integer sets; // الجلسات
    private Integer repetitions; // التكرارات

    private LocalDateTime createdAt; // متى لعب؟ (مهم جداً عشان نعرف "آخر" وزن)

    public void setTrainee(Trainee trainee) {
        this.trainee = trainee;
    }

    public void setMachine(Machine machine) {
        this.machine = machine;
    }

    public void setWeight(Double weight) {
        this.weight = weight;
    }

    public void setSets(Integer sets) {
        this.sets = sets;
    }

    public void setReps(Integer repetitions) {
        this.repetitions = repetitions;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public Long getId() {
        return id;
    }

    public Trainee getTrainee() {
        return trainee;
    }

    public Machine getMachine() {
        return machine;
    }

    public Double getWeight() {
        return weight;
    }

    public Integer getSets() {
        return sets;
    }

    public Integer getRepetitions() {
        return repetitions;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

}