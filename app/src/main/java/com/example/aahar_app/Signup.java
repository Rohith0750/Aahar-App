package com.example.aahar_app;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.HashMap;
import java.util.Map;

public class Signup extends AppCompatActivity {

    public static final String TAG = "SignupActivity";
    EditText mFullName, mEmail, mPassword, mPhone;
    Button mRegisterBtn;
    TextView mLoginBtn;
    FirebaseAuth fAuth;
    FirebaseFirestore fStore;
    String userID;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_signup);

        // Initialize UI
        mFullName = findViewById(R.id.name);
        mEmail = findViewById(R.id.email);
        mPassword = findViewById(R.id.password);
        mPhone = findViewById(R.id.phone);
        mRegisterBtn = findViewById(R.id.register);
        mLoginBtn = findViewById(R.id.login);

        // Firebase
        fAuth = FirebaseAuth.getInstance();
        fStore = FirebaseFirestore.getInstance();

        // If already logged in, go directly to MainActivity
        if (fAuth.getCurrentUser() != null) {
            Intent intent = new Intent(Signup.this, MainActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_CLEAR_TASK | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intent);
            finish();
        }

        // Register button
        mRegisterBtn.setOnClickListener(v -> registerUser());

        // Login button
        mLoginBtn.setOnClickListener(v -> startActivity(new Intent(getApplicationContext(), Logup.class)));
    }

    private void registerUser() {
        String email = mEmail.getText().toString().trim();
        String password = mPassword.getText().toString().trim();
        String name = mFullName.getText().toString().trim();
        String phone = mPhone.getText().toString().trim();

        // Validate inputs
        if (TextUtils.isEmpty(name)) {
            mFullName.setError("Name is required.");
            return;
        }
        if (TextUtils.isEmpty(email)) {
            mEmail.setError("Email is required.");
            return;
        }
        if (TextUtils.isEmpty(password)) {
            mPassword.setError("Password is required.");
            return;
        }
        if (password.length() < 6) {
            mPassword.setError("Password must be at least 6 characters.");
            return;
        }
        if (TextUtils.isEmpty(phone)) {
            mPhone.setError("Phone number is required.");
            return;
        }

        // Disable button to prevent multiple taps
        mRegisterBtn.setEnabled(false);

        // Firebase create user
        fAuth.createUserWithEmailAndPassword(email, password)
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful()) {
                        Log.d(TAG, "createUserWithEmail:success");
                        Toast.makeText(Signup.this, "Account created successfully.", Toast.LENGTH_SHORT).show();

                        // Get user ID safely
                        if (fAuth.getCurrentUser() != null) {
                            userID = fAuth.getCurrentUser().getUid();

                            // Save additional info to Firestore
                            DocumentReference docRef = fStore.collection("users").document(userID);
                            Map<String, Object> user = new HashMap<>();
                            user.put("name", name);
                            user.put("email", email);
                            user.put("phone", phone);

                            docRef.set(user)
                                    .addOnSuccessListener(aVoid -> {
                                        Log.d(TAG, "User profile created for " + userID);
                                        Toast.makeText(Signup.this, "Registered Successfully!", Toast.LENGTH_SHORT).show();

                                        // Navigate to MainActivity
                                        Intent intent = new Intent(Signup.this, MainActivity.class);
                                        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_CLEAR_TASK | Intent.FLAG_ACTIVITY_NEW_TASK);
                                        startActivity(intent);
                                        finish();
                                    })
                                    .addOnFailureListener(e -> {
                                        Log.w(TAG, "Error writing user to Firestore", e);
                                        Toast.makeText(Signup.this, "Failed to save user data. Try again.", Toast.LENGTH_SHORT).show();
                                        mRegisterBtn.setEnabled(true);
                                    });

                        } else {
                            Toast.makeText(Signup.this, "User not logged in. Try again.", Toast.LENGTH_SHORT).show();
                            mRegisterBtn.setEnabled(true);
                        }

                    } else {
                        Log.w(TAG, "createUserWithEmail:failure", task.getException());
                        Toast.makeText(Signup.this, "Error: " + task.getException().getMessage(), Toast.LENGTH_LONG).show();
                        mRegisterBtn.setEnabled(true);
                    }
                })
                .addOnFailureListener(e -> {
                    Log.e(TAG, "Signup error: ", e);
                    Toast.makeText(Signup.this, "Something went wrong: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                    mRegisterBtn.setEnabled(true);
                });
    }
}
