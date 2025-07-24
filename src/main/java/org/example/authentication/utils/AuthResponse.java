package org.example.authentication.utils;

public class AuthResponse {
    private String message;
    private String loginToken;

    public AuthResponse(String message, String loginToken) {
        this.message = message;
        this.loginToken = loginToken;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getLoginToken() {
        return loginToken;
    }

    public void setLoginToken(String loginToken) {
        this.loginToken = loginToken;
    }
}
