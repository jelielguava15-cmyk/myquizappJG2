package com.example.myquizappjg;

public class Question {
    // instance variables

    private String questionPromt;
    private boolean correctAnswer;
    private String questionHint;

    // constroctes
    //default constrocter
    public Question(){
        questionPromt = "unknown";
        correctAnswer = true;
        questionHint = "equals 5";

    }

    // pass through constrocter
    public Question(String newquestionPromt, boolean newcorrectAnswer, String newquestionHint){
        questionPromt = newquestionPromt;
        correctAnswer = newcorrectAnswer;
        questionHint = newquestionHint;
    }

    // methods
    // getters
    public String getQuestionPromt(){
        return questionPromt;

    }
    public boolean getCorrectAnswer(){
        return correctAnswer;
    }
    public  String getQuestionHint(){
        return questionHint;
    }
    //setters
    public void setQuestionPromt(String newquestionPromt){
        questionPromt = newquestionPromt;
    }
    public void setCorrectAnswer(boolean newcorrectAnswer){
        correctAnswer = newcorrectAnswer;
    }
    public void setQuestionHint(String newquestionHint){
        questionHint = newquestionHint;
    }
    //to String
    public String toString(){
        return questionPromt + " " + correctAnswer + " " + questionHint;
    }

}