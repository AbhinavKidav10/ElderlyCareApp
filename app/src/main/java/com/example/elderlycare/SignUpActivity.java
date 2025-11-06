package com.example.elderlycare;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.util.Log;
import android.util.Patterns;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.regex.Pattern;

public class SignUpActivity extends AppCompatActivity {

    private final String passwordPattern = "^(?=.*[A-Z])(?=.*[a-z])(?=.*\\d)(?=.*[@#$%^&+=!]).{8,}$";
    private SQLiteDatabase db;

    @Override
    @SuppressLint("MissingInflatedId")
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        DBHelper dbHelper = new DBHelper(this);
        db = dbHelper.getWritableDatabase();
        setContentView(R.layout.activity_sign_up);

        EditText ed1 = findViewById(R.id.usernameRegister);
        EditText ed2 = findViewById(R.id.emailRegister);
        EditText ed3 = findViewById(R.id.passwordRegister);

        Button signup = findViewById(R.id.registerButton);
        signup.setOnClickListener(v -> {
            String username = ed1.getText().toString().trim();
            if (username.isEmpty()) {
                ed1.setError("Enter a username");
                ed1.requestFocus();
                return;
            }

            String email = ed2.getText().toString().trim();
            if(!Patterns.EMAIL_ADDRESS.matcher(email).matches()){
                ed2.setError("Invalid Email");
                ed2.requestFocus();
                return;
            }

            String password = ed3.getText().toString().trim();
            if (!Pattern.matches(passwordPattern, password)) {
                ed3.setError("Enter password in proper format");
                ed3.requestFocus();
                return;
            }

            if (isEmailExists(email)) {
                Toast.makeText(SignUpActivity.this, "User already exists. Please login.", Toast.LENGTH_LONG).show();
                return;
            }

            String hashPassword = hashPassword(password);
            Log.d("SignUpActivity", "Hashed Password: " + hashPassword);

            if (hashPassword != null && addUserToDatabase(username, email, hashPassword)) {
                Toast.makeText(SignUpActivity.this, "Signup successful!", Toast.LENGTH_SHORT).show();
                Intent I = new Intent(SignUpActivity.this, HomeActivity.class);
                I.putExtra("email", email);
                I.putExtra("username", username);
                startActivity(I);
                finish();
            } else {
                Toast.makeText(SignUpActivity.this, "Signup failed. Please try again.", Toast.LENGTH_LONG).show();
            }
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    private boolean addUserToDatabase(String username, String email, String hashPassword) {
        ContentValues values = new ContentValues();
        values.put("Username", username);
        values.put("Email", email);
        values.put("Password", hashPassword);
        try {
            long id = db.insert("users", null, values);
            Log.d("SignUpActivity", "User insert ID: " + id);
            return id != -1;
        } catch (Exception e) {
            Log.e("SignUpActivity", "Error adding user to database", e);
            return false;
        }
    }

    private String hashPassword(String password) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hashBytes = digest.digest(password.getBytes());
            StringBuilder hexString = new StringBuilder();
            for (byte b : hashBytes) {
                String hex = Integer.toHexString(0xff & b);
                if (hex.length() == 1) hexString.append('0');
                hexString.append(hex);
            }
            return hexString.toString();
        } catch (NoSuchAlgorithmException e) {
            Log.e("SignUpActivity", "Error hashing password", e);
            return null;
        }
    }

    private boolean isEmailExists(String email) {
        try (Cursor cursor = db.rawQuery("SELECT * FROM users WHERE Email=?", new String[]{email})) {
            boolean exists = cursor.getCount() > 0;
            Log.d("SignUpActivity", "User exists: " + exists);
            return exists;
        } catch (Exception e) {
            Log.e("SignUpActivity", "Error checking user existence", e);
            return false;
        }
    }
}