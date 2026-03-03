package com.example.hms.model;

public class LoginResponse {

    private boolean status;
    private String message;
    private User user;

    public boolean isStatus() {
        return status;
    }

    public String getMessage() {
        return message;
    }

    public User getUser() {
        return user;
    }

    public static class User {
        private int id;
        private String username;
        private String email;
        private String phone;
        private String gender;

        public String getUsername() {
            return username;
        }
    }
}