package com.example.hms.Screen;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.hms.Networking.ApiService;
import com.example.hms.Networking.RetrofitClient;
import com.example.hms.R;

import com.example.hms.model.RegisterRequest;
import com.example.hms.model.RegisterResponse;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class RegisterScreen extends AppCompatActivity {

    TextInputEditText etUsername, etEmail, etPhone, etPassword;
    RadioGroup radioGroup;
    MaterialButton btnRegister;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register_screen);
        TextView tvLogin = findViewById(R.id.tvLogin);
        initViews();

        btnRegister.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                registerUser();
            }
        });

        tvLogin.setOnClickListener(v -> {
            Intent intent = new Intent(RegisterScreen.this, LoginActivity.class);
            startActivity(intent);
            finish(); // Optional (Register screen close ho jayega)
        });
    }

    private void initViews() {

        etUsername = findViewById(R.id.usernameEt);
        etEmail = findViewById(R.id.emailEt);
        etPhone = findViewById(R.id.phoneEt);
        etPassword = findViewById(R.id.passwordEt);
        radioGroup = findViewById(R.id.radioGroupGender);
        btnRegister = findViewById(R.id.btnRegister);

    }

    private void registerUser() {

        String username = etUsername.getText().toString().trim();
        String email = etEmail.getText().toString().trim();
        String phone = etPhone.getText().toString().trim();
        String password = etPassword.getText().toString().trim();

        int selectedId = radioGroup.getCheckedRadioButtonId();

        if (TextUtils.isEmpty(username) ||
                TextUtils.isEmpty(email) ||
                TextUtils.isEmpty(phone) ||
                TextUtils.isEmpty(password) ||
                selectedId == -1) {

            Toast.makeText(this, "All fields are required", Toast.LENGTH_SHORT).show();
            return;
        }

        RadioButton selectedRadio = findViewById(selectedId);
        String gender = selectedRadio.getText().toString();

        RegisterRequest request = new RegisterRequest(
                username,
                email,
                phone,
                password,
                gender
        );

        ApiService apiInterface = RetrofitClient.getClient().create(ApiService.class);
        Call<RegisterResponse> call = apiInterface.registerUser(request);

        call.enqueue(new Callback<RegisterResponse>() {
            @Override
            public void onResponse(Call<RegisterResponse> call, Response<RegisterResponse> response) {

                if (response.isSuccessful() && response.body() != null) {

                    if (response.body().isStatus()) {

                        Intent intent = new Intent(RegisterScreen.this, LoginActivity.class);
                        startActivity(intent);

                        Toast.makeText(RegisterScreen.this,
                                response.body().getMessage(),
                                Toast.LENGTH_LONG).show();

                        clearFields();

                    } else {

                        Toast.makeText(RegisterScreen.this,
                                response.body().getMessage(),
                                Toast.LENGTH_LONG).show();
                    }

                } else {
                    Toast.makeText(RegisterScreen.this,
                            "Server Error",
                            Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<RegisterResponse> call, Throwable t) {

                Toast.makeText(RegisterScreen.this,
                        "Network Error: " + t.getMessage(),
                        Toast.LENGTH_LONG).show();
            }
        });
    }

    private void clearFields() {
        etUsername.setText("");
        etEmail.setText("");
        etPhone.setText("");
        etPassword.setText("");
        radioGroup.clearCheck();
    }
}