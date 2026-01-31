package com.techfit.backend.repository;

import com.techfit.backend.model.Machine;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface MachineRepository extends JpaRepository<Machine, Long> {

    // دوال إضافية قد تحتاجها مستقبلاً (اختياري):

    // البحث عن جهاز باسمه (مثلاً للتأكد من عدم التكرار)
    Optional<Machine> findByName(String name);
}