package com.example.typingTest.dto;

public class LoginResponse {

    private String message;
    private String token;
    private String username;
    private String email;

    public LoginResponse(String message, String token,
                         String username, String email) {
        this.message = message;
        this.token = token;
        this.username = username;
        this.email = email;
    }

    public String getMessage() {
        return message;
    }

    public String getToken() {
        return token;
    }

    public String getUsername() {
        return username;
    }

    public String getEmail() {
        return email;
    }
}
