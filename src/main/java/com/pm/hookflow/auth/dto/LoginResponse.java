package com.pm.hookflow.auth.dto;

public class LoginResponse {
    private String token;

    public LoginResponse(String tokern) {
        this.token = tokern;
    }
    public LoginResponse() {}

    public String getToken() {
        return token;
    }

    public void setToken(String tokern) {
        this.token = tokern;
    }
}
