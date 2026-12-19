package com.pm.hookflow.auth.dto;

public class LoginResponse {
    private String token;

    public LoginResponse(String tokern) {
        this.token = tokern;
    }
    public LoginResponse() {}

    public String getTokern() {
        return token;
    }

    public void setTokern(String tokern) {
        this.token = tokern;
    }
}
