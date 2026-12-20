package com.example.typingTest.controller;

import com.example.typingTest.dto.TypingTestRequest;
import com.example.typingTest.dto.TypingTestResponse;
import com.example.typingTest.service.TypingTestResultService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/results")
public class TypingTestResultController {


    private final TypingTestResultService resultService;

    public TypingTestResultController(
            TypingTestResultService resultService) {
        this.resultService = resultService;
    }

    @PostMapping
    public ResponseEntity<String> saveResult(
            @Valid @RequestBody TypingTestRequest request,
            Authentication authentication) {

        resultService.saveResult(
                request, authentication.getName());

        return ResponseEntity.ok("Typing test result saved successfully");
    }


    @GetMapping("/history")
    public ResponseEntity<List<TypingTestResponse>> getHistory(
            Authentication authentication) {

        List<TypingTestResponse> history =
                resultService.getUserHistory(authentication.getName());

        return ResponseEntity.ok(history);
    }
}
