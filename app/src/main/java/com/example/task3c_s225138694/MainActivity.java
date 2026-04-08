package com.example.task3c_s225138694;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    EditText editTextName;
    Button btnStart;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        editTextName = findViewById(R.id.editTextName);
        btnStart = findViewById(R.id.btnStart);

        if(getIntent().getStringExtra("user_name") != null); // check if there is parsed user name for Redo Quiz
        {
            String userName = getIntent().getStringExtra("user_name");
            editTextName.setText(userName);
        }

        btnStart.setOnClickListener(v -> {
            String name = editTextName.getText().toString().trim();

            if (name.isEmpty()) {
                editTextName.setError("Please enter your name");
                return;
            }

            // Move to questionPage Activity and parsing name
            Intent intent = new Intent(MainActivity.this, QuestionPage.class);
            intent.putExtra("user_name", name);
            startActivity(intent);
        });
    }
}