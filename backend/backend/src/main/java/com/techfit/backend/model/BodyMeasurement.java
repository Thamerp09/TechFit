package com.techfit.backend.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

@Entity
@Data
public class BodyMeasurement {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Double weight; // الوزن المسجل

    // ممكن مستقبلاً تضيف: نسبة الدهون، محيط الخصر، الخ
    // private Double bodyFatPercentage;

    private LocalDate date; // متى سجل هذا الوزن؟

    @ManyToOne
    @JoinColumn(name = "trainee_id")
    private Trainee trainee; // تبع مين هذا القياس؟
}