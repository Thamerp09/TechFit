package com.techfit.backend.model;

import com.techfit.backend.model.enums.Specialization;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "coaches")
@PrimaryKeyJoinColumn(name = "user_id")
@Data
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
public class Coach extends User {

    @Column(columnDefinition = "TEXT")
    private String bio; // نبذة عن المدرب

    private Integer experienceYears; // سنوات الخبرة

    @Enumerated(EnumType.STRING)
    private Specialization specialization; // التخصص (بناء أجسام، يوغا، علاج طبيعي)

    private Double rating; // تقييم المدرب (من 5)

    private String certification; // اسم الشهادة المعتمدة (اختياري)
}