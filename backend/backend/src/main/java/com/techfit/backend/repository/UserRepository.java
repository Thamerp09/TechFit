package com.techfit.backend.repository;

import com.techfit.backend.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    // دالة جاهزة للبحث عن المستخدم بالإيميل (للدخول)
    Optional<User> findByEmail(String email);
}