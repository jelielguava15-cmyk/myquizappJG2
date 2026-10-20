package com.example.myquizappjg;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.myquizappjg.R;
import com.example.myquizappjg.ScoreActivity;

public class MainActivity extends AppCompatActivity {

    private boolean selectedAnswer = false;
    private boolean answerSelected = false;
    Intent outgoingIntent;
    int score;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button trueButton = findViewById(R.id.trueButton);
        Button falseButton = findViewById(R.id.falseButton);
        Button submitButton = findViewById(R.id.submitButton);
        score=0;

        trueButton.setOnClickListener(v -> {

            Toast.makeText(this, "incorrect",
                    Toast.LENGTH_SHORT).show();
        });

        falseButton.setOnClickListener(v -> {

                  Toast.makeText(this, "Correct",
                    Toast.LENGTH_SHORT).show();
                  score++;
        });

        submitButton.setOnClickListener(v -> {
            outgoingIntent= new Intent(MainActivity.this, ScoreActivity.class);
            outgoingIntent.putExtra("ScorePoints", score);
            startActivity(outgoingIntent);

        });
    }
}