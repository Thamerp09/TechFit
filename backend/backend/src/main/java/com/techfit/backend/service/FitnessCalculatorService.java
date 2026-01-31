package com.techfit.backend.service;

import com.techfit.backend.model.enums.ActivityLevel;
import com.techfit.backend.model.enums.FitnessGoal;
import com.techfit.backend.model.enums.Gender;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.Period;

@Service
public class FitnessCalculatorService {

    public int calculateAge(LocalDate dateOfBirth) {
        if (dateOfBirth == null)
            return 0;
        return Period.between(dateOfBirth, LocalDate.now()).getYears();
    }

    // المعادلة: الوزن (كجم) / (الطول (متر) * الطول (متر))
    public double calculateBMI(double weightKg, double heightCm) {
        if (heightCm == 0)
            return 0;
        double heightInMeters = heightCm / 100; // تحويل السانتيمتر إلى متر
        double bmi = weightKg / (heightInMeters * heightInMeters);

        // تقريب الرقم لمنزلتين عشريتين (مثلاً 24.55)
        return Math.round(bmi * 100.0) / 100.0;
    }

    // 3. حساب السعرات الحرارية (TDEE)
    // نستخدم معادلة Mifflin-St Jeor (الأكثر دقة)
    public int calculateDailyCalories(double weight, double height, int age, Gender gender, ActivityLevel activityLevel,
            FitnessGoal goal) {

        // أ. حساب معدل الحرق الأساسي (BMR) - والجسم مرتاح
        double bmr;
        if (gender == Gender.MALE) {
            bmr = (10 * weight) + (6.25 * height) - (5 * age) + 5;
        } else { // FEMALE
            bmr = (10 * weight) + (6.25 * height) - (5 * age) - 161;
        }

        // ب. ضرب الناتج في معامل النشاط
        double tdee = bmr * getActivityMultiplier(activityLevel);

        // ج. تعديل الناتج بناءً على الهدف
        if (goal == FitnessGoal.LOSE_WEIGHT) {
            tdee -= 500; // عجز سعرات للتنحيف
        } else if (goal == FitnessGoal.BUILD_MUSCLE) {
            tdee += 300; // زيادة سعرات للتضخيم
        }
        // لو الهدف MAINTAIN (محافظة) لا نغير شيئاً

        return (int) tdee;
    }

    // دالة مساعدة لجلب رقم معامل النشاط
    private double getActivityMultiplier(ActivityLevel level) {
        switch (level) {
            case SEDENTARY:
                return 1.2; // خامل
            case LIGHTLY_ACTIVE:
                return 1.375; // خفيف
            case MODERATELY_ACTIVE:
                return 1.55; // متوسط
            case VERY_ACTIVE:
                return 1.725; // نشيط
            case EXTRA_ACTIVE:
                return 1.9; // رياضي محترف
            default:
                return 1.2;
        }
    }
}