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
    //declaring variables
    private boolean selectedAnswer = false;
    private boolean answerSelected = false;
    TextView questionstv;
    Intent outgoingIntent;
    Button trueButton; Button falseButton; Button submitButton;
    Question question1;
    Question question2;
    Question question3;
    Question question4;
    Question question5;
    Question question6;
    Question question7;
    Question question8;
    Question question9;
    Question question10;
    Question currentQ;
    Question[] questions;

    int score;
    int questionindex;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // initilizing my variables
        question1 = new Question("Eren Jaeger is the main protagonist of Attack on Titan.", true, "He vows to wipe out every last Titan from the earth.");
        question2 = new Question("The names of the three defensive walls are Wall Maria, Wall Rose, and Wall Sina.", true, "They are named after the three daughters of King Fritz.");
        question3 = new Question("The Armored Titan has the unique ability to see into the future memories of its future inheritors.", false,"Think about which Titan's name represents fighting for freedom across time.");
        question4 = new Question("Erwin Smith is widely known as 'Humanity's Strongest Soldier'.", false, "This title belongs to an Ackerman who is feared by titans themselves.");
        question5 = new Question("Eren, Mikasa, and Armin all join the Military Police division after graduating.", false, "They join the branch that goes outside the walls to fight Titans.");
        question6 = new Question("Armin Arlert inherits the Colossal Titan after defeating Bertholdt Hoover.", true, "It was a decision between Armin Arlert and Captain Erwin Smith.");
        question7 = new Question("Pure Titans are actually transformed human beings.", true, "Conny's village (Ragako) is a major clue to their origin.");
        question8 = new Question("The main story takes place primarily on an isolated landmass called Marley Island.", false, "The walls are located on this island, named after 'Paradise'.");
        question9 = new Question("Keith Shadis was the commander of the Scout Regiment immediately before Erwin Smith.", true, "He later becomes the e 104th Cadet Corps.");
        question10 = new Question("Grisha Jaeger left behind a photograph and diaries hidden in his basement.", true, "He wanted to show Eren what humanity outside the walls tried to erase.");


        trueButton = findViewById(R.id.trueButton);
        falseButton = findViewById(R.id.falseButton);
        submitButton = findViewById(R.id.submitButton);
        questionstv = findViewById(R.id.questionText);
        score=0;
        questionindex=0;
        questions = new Question[]{

                question1, question2, question3, question4, question5, question6, question7, question8, question9, question10
        };
        currentQ = questions [0];


        trueButton.setOnClickListener(v -> {
            boolean userAnswer = true;
            if (userAnswer == currentQ.getCorrectAnswer()) {
                Toast.makeText(this, "Correct",
                        Toast.LENGTH_SHORT).show();
                score +=1;
            }
            else {
                Toast.makeText(this, "incorrect",
                        Toast.LENGTH_SHORT).show();
            }

            
        });

        falseButton.setOnClickListener(v -> {
            boolean userAnswer = false;
            if (userAnswer == currentQ.getCorrectAnswer()) {
                Toast.makeText(this, "Correct,",
                        Toast.LENGTH_SHORT).show();
                score += 1;

            }
            else {
                Toast.makeText(this, "incorrect",
                        Toast.LENGTH_SHORT).show();
            }



        });

        submitButton.setOnClickListener(v -> {
            if (questionindex <9){
                questionindex ++;
                currentQ = questions [questionindex];
                questionstv.setText(currentQ.getQuestionPromt());

            } else {
                outgoingIntent= new Intent(MainActivity.this, ScoreActivity.class);
                outgoingIntent.putExtra("ScorePoints", score);
                startActivity(outgoingIntent);

            }

        });
    }
}