package com.example.hms.model;

public class RegisterRequest {

    private String username;
    private String email;
    private String phone;
    private String password;
    private String gender;

    public RegisterRequest(String username, String email, String phone, String password, String gender) {
        this.username = username;
        this.email = email;
        this.phone = phone;
        this.password = password;
        this.gender = gender;
    }

    public String getUsername() { return username; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }
    public String getPassword() { return password; }
    public String getGender() { return gender; }
}