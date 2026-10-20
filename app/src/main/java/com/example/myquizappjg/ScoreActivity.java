package com.example.myquizappjg;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ScoreActivity extends AppCompatActivity {
    TextView scoreTV;
    String scoreMessage;
    int score;
    Intent incomingIntent;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_score);
        scoreTV = findViewById(R.id.scoreText);
        score = 0;
        scoreMessage = "Your score:" + score + "/1";
        incomingIntent = getIntent();
        score = incomingIntent.getIntExtra("ScorePoints", 0);
        scoreMessage = "Your score:" + score + "/1";
        scoreTV.setText(scoreMessage);


    }
}