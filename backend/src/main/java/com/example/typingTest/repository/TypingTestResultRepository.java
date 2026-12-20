package com.example.typingTest.repository;

import com.example.typingTest.entity.TypingTestResult;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TypingTestResultRepository extends JpaRepository<TypingTestResult, Long> {

    List<TypingTestResult> findByUserIdOrderByCreatedAtDesc(Long userId);
}
