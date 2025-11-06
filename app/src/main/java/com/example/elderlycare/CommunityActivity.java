package com.example.elderlycare;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;

public class CommunityActivity extends AppCompatActivity {

    private PostsDBHelper databaseHelper;
    private ArrayList<PostsModel> postList;
    private PostAdapter postAdapter;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        databaseHelper = new PostsDBHelper(this);
        setContentView(R.layout.activity_community);

        ListView lv = findViewById(R.id.lvCommunityPosts);
        postList = new ArrayList<>();
        loadPosts();
        postAdapter = new PostAdapter(this, postList);
        lv.setAdapter(postAdapter);

        Button addPost = findViewById(R.id.btnAddPost);
        addPost.setOnClickListener(v -> showAddPostDialog());

        Button help = findViewById(R.id.btnRequestHelp);
        help.setOnClickListener(v -> {
            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setTitle("Request Help");
            builder.setMessage("Are you sure you want to send a help request?");
            builder.setPositiveButton("Yes", (dialog, which) -> {
                String phoneNumber = "tel:7907454482";
                Intent I = new Intent(Intent.ACTION_DIAL, Uri.parse(phoneNumber));
                startActivity(I);
            });
            builder.setNegativeButton("Cancel", (dialog, which) -> dialog.dismiss());
            builder.create().show();
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    private void loadPosts() {
        postList.clear();
        Cursor cursor = databaseHelper.getAllPosts();
        while (cursor.moveToNext()) {
            int id = cursor.getInt(0);
            String title = cursor.getString(1);
            String content = cursor.getString(2);
            String date = cursor.getString(3);
            postList.add(new PostsModel(id, title, content, date));
        }
        cursor.close();
    }

    private void showAddPostDialog() {
        Dialog dialog = new Dialog(this);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialog.setContentView(R.layout.dialog_add_post);
        dialog.show();

        EditText titleEditText = dialog.findViewById(R.id.title);
        EditText contentEditText = dialog.findViewById(R.id.content);

        Button postButton = dialog.findViewById(R.id.btnPost);
        postButton.setOnClickListener(v -> {
            String title = titleEditText.getText().toString().trim();
            String content = contentEditText.getText().toString().trim();

            if (!title.isEmpty() && !content.isEmpty()) {
                String currentDate = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault()).format(new Date());
                if (databaseHelper.addPost(title, content, currentDate)) {
                    Toast.makeText(this, "Post added!", Toast.LENGTH_SHORT).show();
                    loadPosts();
                    postAdapter.notifyDataSetChanged();
                    dialog.dismiss();
                } else {
                    Toast.makeText(this, "Failed to add post", Toast.LENGTH_SHORT).show();
                }
            } else {
                Toast.makeText(this, "Please enter valid text", Toast.LENGTH_SHORT).show();
            }
        });
        Button cancelButton = dialog.findViewById(R.id.btnCancel);
        cancelButton.setOnClickListener(v -> dialog.dismiss());
    }
}