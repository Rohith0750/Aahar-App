package com.example.aahar_app;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.EditText;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

public class Logup extends AppCompatActivity {

    private static final String TAG = "LogupActivity";
    EditText mEmail, mPassword;
    Button mLoginBtn;
    TextView mRegisterBtn;
    FirebaseAuth fAuth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_logup);

        // Initialize UI
        mEmail = findViewById(R.id.email);
        mPassword = findViewById(R.id.password);
        mLoginBtn = findViewById(R.id.login);
        mRegisterBtn = findViewById(R.id.register);

        fAuth = FirebaseAuth.getInstance();

        // If already logged in, go to main
        if (fAuth.getCurrentUser() != null) {
            Intent intent = new Intent(Logup.this, MainActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_CLEAR_TASK | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intent);
            finish();
        }

        // Login button
        mLoginBtn.setOnClickListener(v -> loginUser());

        // Register redirect
        mRegisterBtn.setOnClickListener(v -> {
            Intent intent = new Intent(getApplicationContext(), Signup.class);
            startActivity(intent);
        });
    }

    private void loginUser() {
        String email = mEmail.getText().toString().trim();
        String password = mPassword.getText().toString().trim();

        // Validation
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

        // Disable button temporarily
        mLoginBtn.setEnabled(false);

        // Firebase Authentication
        fAuth.signInWithEmailAndPassword(email, password)
                .addOnCompleteListener(this, new OnCompleteListener<AuthResult>() {
                    @Override
                    public void onComplete(@NonNull Task<AuthResult> task) {
                        mLoginBtn.setEnabled(true);

                        if (task.isSuccessful()) {
                            Log.d(TAG, "signInWithEmail:success");
                            FirebaseUser user = fAuth.getCurrentUser();

                            // Optional: Require verified email
                            if (user != null && user.isEmailVerified()) {
                                Toast.makeText(Logup.this, "Login successful!", Toast.LENGTH_SHORT).show();
                                goToMain();
                            } else if (user != null && !user.isEmailVerified()) {
                                Toast.makeText(Logup.this, "Please verify your email before logging in.", Toast.LENGTH_LONG).show();
                                user.sendEmailVerification();
                            } else {
                                Toast.makeText(Logup.this, "User not found.", Toast.LENGTH_SHORT).show();
                            }
                        } else {
                            Log.w(TAG, "signInWithEmail:failure", task.getException());
                            Toast.makeText(Logup.this, "Error: " + task.getException().getMessage(), Toast.LENGTH_LONG).show();
                        }
                    }
                });
    }

    private void goToMain() {
        Intent intent = new Intent(Logup.this, MainActivity.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_CLEAR_TASK | Intent.FLAG_ACTIVITY_NEW_TASK);
        startActivity(intent);
        finish();
    }
}
