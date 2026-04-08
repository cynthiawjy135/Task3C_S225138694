package com.example.task3c_s225138694;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ResultPage extends AppCompatActivity {

    TextView txtViewResTitle;
    TextView txtViewScore;

    Button btnRedoQuiz;
    Button btnFinish;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_result_page);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        String userName = getIntent().getStringExtra("user_name"); // get the name from previous page;
        int score = getIntent().getIntExtra("finalscore",0); // get the score from previous page;

        txtViewResTitle = findViewById(R.id.textViewResPageTitle);
        txtViewResTitle.setText("Congratulations " + userName);

        btnRedoQuiz = findViewById(R.id.btnNewQuiz);
        btnFinish = findViewById(R.id.btnFinish);
        txtViewScore = findViewById(R.id.textViewShowScore);

        if(score != 0){
            txtViewScore.setText(score + "/5");
        }else{
            txtViewScore.setText("0/5");
        }


        //Open the first page but automatically fill the name in the input
        btnRedoQuiz.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Move to Main Page and parsing the name
                Intent intent = new Intent(ResultPage.this, MainActivity.class);
                intent.putExtra("user_name", userName);
                startActivity(intent);
            }
        });

        //Close the app entirely
        btnFinish.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finishAffinity();// to close all of the activity in this app
            }
        });
    }
}