package com.example.typingTest.service;

import com.example.typingTest.dto.TypingTestRequest;
import com.example.typingTest.dto.TypingTestResponse;
import com.example.typingTest.entity.TypingTestResult;
import com.example.typingTest.entity.User;
import com.example.typingTest.exception.ResourceNotFoundException;
import com.example.typingTest.repository.TypingTestResultRepository;
import com.example.typingTest.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TypingTestResultService {

    private final TypingTestResultRepository resultRepository;
    private final UserRepository userRepository;

    public TypingTestResultService(
            TypingTestResultRepository resultRepository,
            UserRepository userRepository) {

        this.resultRepository = resultRepository;
        this.userRepository = userRepository;
    }

    public TypingTestResult saveResult(
            TypingTestRequest request, String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found"));

        TypingTestResult result = new TypingTestResult();

        result.setWpm(request.getWpm());
        result.setAccuracy(request.getAccuracy());
        result.setErrors(request.getErrors());
        result.setDuration(request.getDuration());
        result.setUser(user);

        return resultRepository.save(result);
    }


    public List<TypingTestResponse> getUserHistory(String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found"));

        List<TypingTestResult> results =
                resultRepository.findByUserIdOrderByCreatedAtDesc(
                        user.getId()
                );

        return results.stream()
                .map(result -> new TypingTestResponse(
                        result.getId(),
                        result.getWpm(),
                        result.getAccuracy(),
                        result.getErrors(),
                        result.getDuration(),
                        result.getCreatedAt()
                ))
                .collect(Collectors.toList());
    }

}
