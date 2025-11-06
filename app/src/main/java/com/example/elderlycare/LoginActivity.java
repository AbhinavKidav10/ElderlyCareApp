package com.example.elderlycare;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.util.Log;
import android.util.Patterns;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.regex.Pattern;

public class LoginActivity extends AppCompatActivity {

    private SQLiteDatabase db;
    private static final String PASSWORD_PATTERN = "^(?=.*[A-Z])(?=.*[a-z])(?=.*\\d)(?=.*[@#$%^&+=!]).{8,}$";

    @Override
    @SuppressLint("MissingInflatedId")
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        DBHelper objDatabase = new DBHelper(this);
        db = objDatabase.getReadableDatabase();
        setContentView(R.layout.activity_login);

        EditText ed1 = findViewById(R.id.emailLogin);
        EditText ed2 = findViewById(R.id.passwordLogin);

        Button login = findViewById(R.id.loginButton);
        login.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                String email = ed1.getText().toString().trim();
                String password = ed2.getText().toString().trim();
                if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                    ed1.setError("Please enter a valid email address.");
                    ed1.requestFocus();
                    return;
                }
                if (!Pattern.matches(PASSWORD_PATTERN, password)) {
                    ed2.setError("Password must be at least 8 characters long, include uppercase, lowercase, numbers, and symbols.");
                    ed2.requestFocus();
                    return;
                }
                if (isPasswordCorrect(email, password)) {
                    Toast.makeText(LoginActivity.this, "Login successful!", Toast.LENGTH_SHORT).show();
                    startActivity(new Intent(LoginActivity.this, HomeActivity.class).putExtra("email", email));
                } else
                    new AlertDialog.Builder(LoginActivity.this).setTitle("User Not Found")
                            .setMessage("Incorrect email address or password. Please try again.")
                            .setNeutralButton("OK", null)
                            .create()
                            .show();

            }
        });


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    private boolean isPasswordCorrect(String email, String password) {
        String hashedPassword = hashPassword(password);
        if (hashedPassword == null) return false;

        try (Cursor cursor = db.rawQuery("SELECT Password FROM users WHERE Email=?", new String[]{email})) {
            if (cursor != null && cursor.moveToFirst()) {
                String storedHash = cursor.getString(0);
                return hashedPassword.equals(storedHash);
            }
        } catch (Exception e) {
            Log.e("LoginActivity", "Database query failed", e);
        }
        return false;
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
            Log.e("LoginActivity", "Error hashing password", e);
            return null;
        }
    }
}
