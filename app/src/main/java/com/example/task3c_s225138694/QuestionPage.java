package com.example.task3c_s225138694;

import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.io.Console;

public class QuestionPage extends AppCompatActivity {

    TextView txtViewWelcome;
    TextView txtViewQuestion;
    TextView txtProgressQuestion;
    TextView txtQuestionTitle;
    ProgressBar progressBar;
    Button choice1;
    Button choice2;
    Button choice3;
    Button submit;
    //Switch themeToggle; //TOGGLE THEME
    int counter = 1;
    int clicked_answer = 0;
    int score = 0;

    //SharedPreferences prefs; //TOGGLE THEME

    //TOGGLE THEME
    //boolean isInitializing = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        /*//TOGGLE THEME
        prefs = getSharedPreferences("settings", MODE_PRIVATE);
        boolean isDark = prefs.getBoolean("dark_mode", false);
        */

        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_question_page);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        progressBar = findViewById(R.id.progressBar);
        txtProgressQuestion = findViewById(R.id.textViewProgress);
        txtViewWelcome = findViewById(R.id.textViewWelcome);
        String userName = getIntent().getStringExtra("user_name"); // get the name from previous page
        txtViewWelcome.setText("Welcome, " + userName + "!");
        txtViewQuestion = findViewById(R.id.textViewQuestion);
        txtQuestionTitle = findViewById(R.id.textViewQuestionTitle);
        submit = findViewById(R.id.btnSubmit);

        choice1 =  findViewById(R.id.btnAnswer1);
        choice2 =  findViewById(R.id.btnAnswer2);
        choice3 =  findViewById(R.id.btnAnswer3);

        /* //TOGGLE THEME
        themeToggle = findViewById(R.id.switchDarkMode2);

        themeToggle.setOnCheckedChangeListener(null);
        themeToggle.setChecked(isDark);
        isInitializing = false;

        themeToggle.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isInitializing) return;

            SharedPreferences.Editor editor = prefs.edit();
            editor.putBoolean("dark_mode", isChecked);
            editor.apply();

            int currentMode = AppCompatDelegate.getDefaultNightMode();

            if (isChecked && currentMode != AppCompatDelegate.MODE_NIGHT_YES) {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES);
            } else if (!isChecked && currentMode != AppCompatDelegate.MODE_NIGHT_NO) {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);
            }

        });*/

        loadQuestion();

        // CLICK BUTTON ANSWER
        choice1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                clicked_answer = 1;
            }
        });

        choice2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                clicked_answer = 2;
            }
        });

        choice3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                clicked_answer = 3;
            }
        });

        // After click submit -> check answer and change button color
        submit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(submit.getText().toString().equals("Submit")) {
                    if(clicked_answer == 0){
                        Toast.makeText(QuestionPage.this, "Please select an answer!", Toast.LENGTH_SHORT).show();
                        return;
                    } else if(clicked_answer == 1){
                        checkAnswer(counter, clicked_answer, choice1);
                    } else if(clicked_answer == 2){
                        checkAnswer(counter, clicked_answer, choice2);
                    } else if(clicked_answer == 3){
                        checkAnswer(counter, clicked_answer, choice3);
                    }

                    //Disable buttons
                    choice1.setEnabled(false);
                    choice2.setEnabled(false);
                    choice3.setEnabled(false);

                    submit.setText("Next");
                }else if(submit.getText().toString().equals("Next")) {
                    counter++;
                    if(counter <= 5) {
                        clicked_answer = 0;  // reset choice
                        loadQuestion();       // load next question
                        submit.setText("Submit"); // set to submit button again
                    } else {
                        // Move to Result Page and parsing the score and the name
                        Intent intent = new Intent(QuestionPage.this, ResultPage.class);
                        intent.putExtra("user_name", userName);
                        intent.putExtra("finalscore", score);
                        startActivity(intent);
                    }
                }

            }
        });

    }

    // LOAD QUESTION
    private void loadQuestion() {
        progressBar.setProgress(counter);
        txtProgressQuestion.setText(counter + "/5");
        if(counter > 1){
            choice1.setEnabled(true);
            choice2.setEnabled(true);
            choice3.setEnabled(true);

            txtQuestionTitle.setText("Android Programming: Question " + counter);
        }

        // Reset buttons color to primary
        choice1.setBackgroundColor(Color.parseColor("#6200EE"));
        choice2.setBackgroundColor(Color.parseColor("#6200EE"));
        choice3.setBackgroundColor(Color.parseColor("#6200EE"));

        if(counter == 1){
            txtViewQuestion = findViewById(R.id.textViewQuestion);
            txtViewQuestion.setText(R.string.q1);

            choice1 = findViewById(R.id.btnAnswer1);
            choice1.setText(R.string.q1_choice1);

            choice2 = findViewById(R.id.btnAnswer2);
            choice2.setText(R.string.q1_choice2);

            choice3 = findViewById(R.id.btnAnswer3);
            choice3.setText(R.string.q1_choice3);

        }else if(counter == 2){
            clicked_answer = 0;
            txtViewQuestion = findViewById(R.id.textViewQuestion);
            txtViewQuestion.setText(R.string.q2);

            choice1 = findViewById(R.id.btnAnswer1);
            choice1.setText(R.string.q2_choice1);

            choice2 = findViewById(R.id.btnAnswer2);
            choice2.setText(R.string.q2_choice2);

            choice3 = findViewById(R.id.btnAnswer3);
            choice3.setText(R.string.q2_choice3);
        }else if(counter == 3){
            clicked_answer = 0;
            txtViewQuestion = findViewById(R.id.textViewQuestion);
            txtViewQuestion.setText(R.string.q3);

            choice1 = findViewById(R.id.btnAnswer1);
            choice1.setText(R.string.q3_choice1);

            choice2 = findViewById(R.id.btnAnswer2);
            choice2.setText(R.string.q3_choice2);

            choice3 = findViewById(R.id.btnAnswer3);
            choice3.setText(R.string.q3_choice3);
        }else if(counter == 4){
            clicked_answer = 0;
            txtViewQuestion = findViewById(R.id.textViewQuestion);
            txtViewQuestion.setText(R.string.q4);

            choice1 = findViewById(R.id.btnAnswer1);
            choice1.setText(R.string.q4_choice1);

            choice2 = findViewById(R.id.btnAnswer2);
            choice2.setText(R.string.q4_choice2);

            choice3 = findViewById(R.id.btnAnswer3);
            choice3.setText(R.string.q4_choice3);
        }else if(counter == 5){
            clicked_answer = 0;
            txtViewQuestion = findViewById(R.id.textViewQuestion);
            txtViewQuestion.setText(R.string.q5);

            choice1 = findViewById(R.id.btnAnswer1);
            choice1.setText(R.string.q5_choice1);

            choice2 = findViewById(R.id.btnAnswer2);
            choice2.setText(R.string.q5_choice2);

            choice3 = findViewById(R.id.btnAnswer3);
            choice3.setText(R.string.q5_choice3);
        }

        // Reset button color
        choice1.setBackgroundColor(Color.parseColor("#6200EE"));
        choice2.setBackgroundColor(Color.parseColor("#6200EE"));
        choice3.setBackgroundColor(Color.parseColor("#6200EE"));
    }

    // CHECK ANSWER
    private void checkAnswer(int counter,int selectedBtn, Button clickedButton) {
        int correctAnswer = 0;
        if(counter == 1){
            correctAnswer = getResources().getInteger(R.integer.q1_true_answer);
        }else if(counter == 2){
            correctAnswer = getResources().getInteger(R.integer.q2_true_answer);
        }else if(counter == 3){
            correctAnswer = getResources().getInteger(R.integer.q3_true_answer);
        }else if(counter == 4){
            correctAnswer = getResources().getInteger(R.integer.q4_true_answer);
        }else if(counter == 5){
            correctAnswer = getResources().getInteger(R.integer.q5_true_answer);
        }

        Log.i("QuestionPage", "selected btn and correctAnswer = " + selectedBtn + " -- " + correctAnswer);
        if (selectedBtn == correctAnswer) {
            score++;
            clickedButton.setBackgroundColor(Color.GREEN);
        } else {
            String buttonID = "btnAnswer" + correctAnswer;

            // Get the resource ID from the string
            int resID = getResources().getIdentifier(buttonID, "id", getPackageName());

            // Find the button
            Button buttonTrueAnswer = findViewById(resID);

            buttonTrueAnswer.setBackgroundColor(Color.GREEN);
            clickedButton.setBackgroundColor(Color.RED);
        }


    }

}