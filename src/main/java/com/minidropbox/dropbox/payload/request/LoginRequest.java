package com.minidropbox.dropbox.payload.request;

import jakarta.validation.constraints.NotBlank;

public class LoginRequest {
    @NotBlank
    private String username;

    @NotBlank
    private String password;

    // Getters and setters
    public String getUsername() {
        return username;
    }
    public void setUsername(String username) {
        this.username = username;
    }
    public String getPassword() {
        return password;
    }
    public void setPassword(String password) {
        this.password = password;
    }

    // (Use Lombok @Data if configured)
    @Override
    public String toString() {
        return "LoginRequest{" +
                "username='" + username + '\'' +
                ", password='" + password + '\'' +
                '}';
    }
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof LoginRequest)) return false;

        LoginRequest that = (LoginRequest) o;

        if (!username.equals(that.username)) return false;
        return password.equals(that.password);
    }
    @Override
    public int hashCode() {
        int result = username.hashCode();
        result = 31 * result + password.hashCode();
        return result;
    }
    public LoginRequest() {
        // Default constructor
    }
    public LoginRequest(String username, String password) {
        this.username = username;
        this.password = password;
    }
    public static LoginRequest from(LoginRequest other) {
        LoginRequest request = new LoginRequest();
        request.setUsername(other.getUsername());
        request.setPassword(other.getPassword());
        return request;
    }
    public static LoginRequest of(String username, String password) {
        return new LoginRequest(username, password);
    }
    public static LoginRequest empty() {
        return new LoginRequest("", "");
    }
    public boolean isEmpty() {
        return username.isEmpty() && password.isEmpty();
    }
    public boolean isValid() {
        return !username.isBlank() && !password.isBlank();
    }
    public boolean isInvalid() {
        return !isValid();
    }
    public boolean isUsernameBlank() {
        return username.isBlank();
    }
    public boolean isPasswordBlank() {
        return password.isBlank();
    }
    public boolean isUsernameNotBlank() {
        return !isUsernameBlank();
    }
    public boolean isPasswordNotBlank() {
        return !isPasswordBlank();
    }
    public boolean isUsernameAndPasswordNotBlank() {
        return isUsernameNotBlank() && isPasswordNotBlank();
    }
    public boolean isUsernameOrPasswordBlank() {
        return isUsernameBlank() || isPasswordBlank();
    }
    public boolean isUsernameAndPasswordBlank() {
        return isUsernameBlank() && isPasswordBlank();
    }
    public boolean isUsernameOrPasswordNotBlank() {
        return isUsernameNotBlank() || isPasswordNotBlank();
    }
    public boolean isUsernameAndPasswordValid() {
        return isUsernameNotBlank() && isPasswordNotBlank();
    }
    public boolean isUsernameAndPasswordInvalid() {
        return isUsernameBlank() || isPasswordBlank();
    }


        


}