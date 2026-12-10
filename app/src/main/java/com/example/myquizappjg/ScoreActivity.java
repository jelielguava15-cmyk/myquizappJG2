package com.example.myquizappjg;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ScoreActivity extends AppCompatActivity {
    TextView scoreTV;
    Button emailButton;
    String scoreMessage;
    int score;
    Intent incomingIntent;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_score);
        scoreTV = findViewById(R.id.scoreText);
        emailButton = findViewById(R.id.emailButton);
        incomingIntent = getIntent();
        score = incomingIntent.getIntExtra("ScorePoints", 0);
        scoreMessage = "Your score:" + score + "/10";
        scoreTV.setText(scoreMessage);
        emailButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String [] location; location = new String[]{
                        "JelielGuava15@gmail.com"
                };
                String subjectline = "here's the score on the anime quizapp";
                String emailBody = "Congrats on getting a new score on my anime quiz:" + score + "/10";
                composeEmail(location, subjectline, emailBody );
            }
        });



    }


    public void composeEmail (String[] addresses, String subject, String body) {
        Intent intent = new Intent(Intent.ACTION_SENDTO);
        intent.setData(Uri.parse("mailto:"));// Only email apps handle this.
        intent.putExtra(Intent.EXTRA_EMAIL, addresses);
        intent.putExtra(Intent.EXTRA_SUBJECT, subject);
        intent.putExtra(Intent.EXTRA_TEXT, body);
        //if (instant.resolveActivity(getPackageManager()) != null) {
                    startActivity(intent);

    }
}