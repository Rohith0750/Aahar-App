package com.example.aahar_app;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.util.Patterns;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.material.textfield.TextInputLayout;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.CollectionReference;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.FieldValue;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.HashMap;
import java.util.Map;

public class Contact extends AppCompatActivity {

    EditText name, email, message;
    Button submit;
    boolean isNameValid, isEmailValid, isMessageValid;
    FirebaseAuth fAuth;
    FirebaseFirestore fStore;
    String userID;
    public static final String TAG = "TAG";
    TextInputLayout nameError, emailError, messageError;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_contact);

        name = findViewById(R.id.name);
        email = findViewById(R.id.email);
        message = findViewById(R.id.message);
        submit = findViewById(R.id.submit);
        nameError = findViewById(R.id.nameError);
        emailError = findViewById(R.id.emailError);
        messageError = findViewById(R.id.messageError);

        fAuth = FirebaseAuth.getInstance();
        fStore = FirebaseFirestore.getInstance();

        submit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                SetValidation();
            }
        });
    }

    public void SetValidation() {

        // Validate Name
        if (name.getText().toString().trim().isEmpty()) {
            nameError.setError(getResources().getString(R.string.name_error));
            isNameValid = false;
        } else {
            isNameValid = true;
            nameError.setErrorEnabled(false);
        }

        // Validate Email
        if (email.getText().toString().trim().isEmpty()) {
            emailError.setError(getResources().getString(R.string.email_error));
            isEmailValid = false;
        } else if (!Patterns.EMAIL_ADDRESS.matcher(email.getText().toString().trim()).matches()) {
            emailError.setError(getResources().getString(R.string.error_invalid_email));
            isEmailValid = false;
        } else {
            isEmailValid = true;
            emailError.setErrorEnabled(false);
        }

        // Validate Message
        if (message.getText().toString().trim().isEmpty()) {
            messageError.setError(getResources().getString(R.string.message_error));
            isMessageValid = false;
        } else {
            isMessageValid = true;
            messageError.setErrorEnabled(false);
        }

        // If all valid, proceed
        if (isNameValid && isEmailValid && isMessageValid) {
            sendContactForm();
        }
    }

    private void sendContactForm() {
        String Name = name.getText().toString().trim();
        String Email = email.getText().toString().trim();
        String Message = message.getText().toString().trim();

        // Safely handle null user
        if (fAuth.getCurrentUser() != null) {
            userID = fAuth.getCurrentUser().getUid();
        } else {
            userID = "anonymous"; // fallback if not logged in
        }

        CollectionReference collectionReference = fStore.collection("contact data");

        Map<String, Object> user = new HashMap<>();
        user.put("timestamp", FieldValue.serverTimestamp());
        user.put("name", Name);
        user.put("email", Email);
        user.put("message", Message);
        user.put("userid", userID);

        collectionReference.add(user)
                .addOnSuccessListener(new OnSuccessListener<DocumentReference>() {
                    @Override
                    public void onSuccess(DocumentReference documentReference) {
                        Toast.makeText(getApplicationContext(), "Message sent successfully!", Toast.LENGTH_SHORT).show();
                        Log.d(TAG, "Contact message added: " + documentReference.getId());
                        Intent intent = new Intent(Contact.this, MainActivity.class);
                        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_CLEAR_TASK | Intent.FLAG_ACTIVITY_NEW_TASK);
                        startActivity(intent);
                        finish();
                    }
                })
                .addOnFailureListener(new OnFailureListener() {
                    @Override
                    public void onFailure(@NonNull Exception e) {
                        Toast.makeText(getApplicationContext(), "Error submitting form. Please try again.", Toast.LENGTH_SHORT).show();
                        Log.e(TAG, "Error adding contact message", e);
                    }
                });
    }
}
