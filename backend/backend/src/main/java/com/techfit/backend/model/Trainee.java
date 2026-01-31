package com.techfit.backend.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import java.time.LocalDate;
import java.util.List;

import com.techfit.backend.model.enums.ActivityLevel;
import com.techfit.backend.model.enums.FitnessGoal;
import com.techfit.backend.model.enums.FitnessLevel;
import com.techfit.backend.model.enums.Gender;

@Entity
@Table(name = "trainees")
@PrimaryKeyJoinColumn(name = "user_id") // الربط مع جدول المستخدمين
@Data
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
public class Trainee extends User {

    private LocalDate dateOfBirth;

    @Enumerated(EnumType.STRING)
    private Gender gender;

    private Double height; // cm
    private Double weight; // kg

    @Enumerated(EnumType.STRING)
    private ActivityLevel activityLevel;

    @Enumerated(EnumType.STRING)
    private FitnessGoal fitnessGoal;

    @Enumerated(EnumType.STRING)
    private FitnessLevel fitnessLevel;

    @ElementCollection
    @CollectionTable(name = "trainee_injuries", joinColumns = @JoinColumn(name = "trainee_id"))
    @Column(name = "injury")
    private List<String> injuries;
}