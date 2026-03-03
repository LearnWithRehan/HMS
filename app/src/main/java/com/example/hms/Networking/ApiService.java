package com.example.hms.Networking;

import com.example.hms.model.LoginRequest;
import com.example.hms.model.LoginResponse;
import com.example.hms.model.RegisterRequest;
import com.example.hms.model.RegisterResponse;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.POST;

public interface ApiService {

    @POST("register.php")
    Call<RegisterResponse> registerUser(@Body RegisterRequest request);


    @POST("login.php")
    Call<LoginResponse> loginUser(@Body LoginRequest request);


}