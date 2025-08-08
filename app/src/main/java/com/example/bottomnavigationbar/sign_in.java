package com.example.bottomnavigationbar;

import static android.content.ContentValues.TAG;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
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
import com.google.android.gms.tasks.Task;
import com.google.android.material.textfield.TextInputEditText;
import com.google.firebase.Firebase;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

public class sign_in extends AppCompatActivity {

    EditText editTextEmail, editTextPassword;
    TextView signin_textView_goto;
    Button signinButton;
    FirebaseAuth mAuth;
    @SuppressLint("WrongViewCast")
    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        mAuth = FirebaseAuth.getInstance();
        FirebaseUser currentUser = mAuth.getCurrentUser();
        if (currentUser != null) {
            // User already logged in, go straight to MainActivity
            Intent i = new Intent(sign_in.this, MainActivity.class);
            startActivity(i);
            finish();
            return; // Important to stop the rest of onCreate from executing
        }
        setContentView(R.layout.activity_sign_in);
        editTextEmail = findViewById(R.id.sign_in_email);
        editTextPassword= findViewById(R.id.sign_in_password);
        signin_textView_goto= findViewById(R.id.go_to_register);
        mAuth = FirebaseAuth.getInstance();
        signinButton = findViewById(R.id.sign_in_button);

        signin_textView_goto.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i2= new Intent(sign_in.this, registration.class);
                startActivity(i2);
                finish();

            }
        });

        signinButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String email,password;
                email= editTextEmail.getText().toString();
                password= editTextPassword.getText().toString();


                if(TextUtils.isEmpty(email)){
                    Toast.makeText(sign_in.this, "Enter email", Toast.LENGTH_SHORT).show();
                    return;
                }
                if(TextUtils.isEmpty(password)){
                    Toast.makeText(sign_in.this, "Please enter password", Toast.LENGTH_SHORT).show();
                    return;
                }


                mAuth.signInWithEmailAndPassword(email, password)
                        .addOnCompleteListener( new OnCompleteListener<AuthResult>() {
                            @Override
                            public void onComplete(@NonNull Task<AuthResult> task) {
                                if (task.isSuccessful()) {
                                    Toast.makeText(sign_in.this, "Login successful", Toast.LENGTH_SHORT).show();
                                    Intent i = new Intent(getApplicationContext(), MainActivity.class);
                                    startActivity(i);
                                    finish();
                                } else {
                                    Toast.makeText(sign_in.this, "Authentication failed. Please try again",
                                            Toast.LENGTH_SHORT).show();
                                }
                            }
                        });

            }
        });


    }
}