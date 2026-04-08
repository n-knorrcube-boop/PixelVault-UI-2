package com.example.pixelvault;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import androidx.cardview.widget.CardView;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);
        // DASHBOARD PROJECTS CARD TO PROJECTS SCREEN
        CardView cardProjects = findViewById(R.id.cardProjects);
        cardProjects.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, ProjectsActivity.class);
            startActivity(intent);
        });
    }


}