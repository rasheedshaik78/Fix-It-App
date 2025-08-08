package com.example.bottomnavigationbar;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.auth.UserProfileChangeRequest;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import com.example.bottomnavigationbar.UserData;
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

public class registration extends AppCompatActivity {

    FirebaseAuth mAuth;
    DatabaseReference databaseReference;

    TextView register_goto_signin;
    EditText rein_email,rein_pass,rein_address,rein_name;
    Button register_me_button;

    @SuppressLint({"WrongViewCast", "MissingInflatedId"})
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registration);
        mAuth= FirebaseAuth.getInstance();
         rein_email = findViewById(R.id.register_email);
         rein_address=findViewById(R.id.register_address);
         rein_name=findViewById(R.id.register_name);
         rein_pass= findViewById(R.id.register_password);
         register_goto_signin = findViewById(R.id.go_to_signin);
         register_me_button = findViewById(R.id.register_button);

        databaseReference = FirebaseDatabase.getInstance().getReference("FixIt").child("users");


        register_goto_signin.setOnClickListener(new View.OnClickListener() {
             @Override
             public void onClick(View v) {
                 Intent i4 = new Intent(registration.this, sign_in.class);
                 startActivity(i4);
                 finish();
             }
         });

        register_me_button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String reg_email, reg_pass, reg_name, reg_address;
                reg_name = rein_name.getText().toString();
                reg_address = rein_address.getText().toString();
                reg_email = rein_email.getText().toString();
                reg_pass = rein_pass.getText().toString();

                mAuth.createUserWithEmailAndPassword(reg_email, reg_pass)
                        .addOnCompleteListener(new OnCompleteListener<AuthResult>() {
                            @Override
                            public void onComplete(@NonNull Task<AuthResult> task) {
                                if (task.isSuccessful()) {
                                    FirebaseUser firebaseUser = mAuth.getCurrentUser();

                                    UserProfileChangeRequest profileUpdates = new UserProfileChangeRequest.Builder()
                                            .setDisplayName(reg_name)
                                            .build();
                                    firebaseUser.updateProfile(profileUpdates);

                                    // Sanitize email to use as DB key
                                    String emailKey = reg_email.replace(".", "_");

                                    UserData userData = new UserData(reg_name, reg_email, reg_address);
                                    databaseReference.child(emailKey).setValue(userData)
                                            .addOnCompleteListener(new OnCompleteListener<Void>() {
                                                @Override
                                                public void onComplete(@NonNull Task<Void> dbTask) {
                                                    if (dbTask.isSuccessful()) {
                                                        Toast.makeText(registration.this, "Successfully registered", Toast.LENGTH_SHORT).show();
                                                        startActivity(new Intent(registration.this, MainActivity.class));
                                                        finish();
                                                    } else {
                                                        Toast.makeText(registration.this, "Database save failed", Toast.LENGTH_SHORT).show();
                                                    }
                                                }
                                            });
                                } else {
                                    Toast.makeText(registration.this, "Registration failed. Check your internet connection.", Toast.LENGTH_SHORT).show();
                                }
                            }
                        });
            }
        });

    }
}