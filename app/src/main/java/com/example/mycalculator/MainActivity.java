package com.example.mycalculator;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    private static int countQuestions;
    private static int counter;
    private static int countRightQuestions = 0;
    private static int countWrongQuestions = 0;

    private static int x;
    private static int y;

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

        Random randomizer = new Random();
        TextView textViewGreeting = findViewById(R.id.textViewGreeting);
        Button buttonTenQuestions = findViewById(R.id.buttonTenQuestions);
        Button buttonThirtyQuestions = findViewById(R.id.buttonThirtyQuestions);
        Button buttonSixtyQuestions = findViewById(R.id.buttonSixtyQuestions);
        TextView textViewQuestion = findViewById(R.id.textViewQuestion);
        EditText editTextNumber = findViewById(R.id.editTextNumber);
        Button buttonAnswer = findViewById(R.id.buttonAnswer);
        TextView textViewCorrectAnswer = findViewById(R.id.textViewCorrectAnswer);
        TextView textViewIncorrectAnswer = findViewById(R.id.textViewIncorrectAnswer);
        Button buttonNext = findViewById(R.id.buttonNext);
        TextView textViewResult = findViewById(R.id.textViewResult);
        TextView textViewAll = findViewById(R.id.textViewAll);
        TextView textViewCorrectResult = findViewById(R.id.textViewCorrectResult);
        TextView textViewIncorrectResult = findViewById(R.id.textViewIncorrectResult);

        buttonTenQuestions.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                countQuestions = 10;
                counter = 10;
                textViewGreeting.setVisibility(View.GONE);
                buttonTenQuestions.setVisibility(View.GONE);
                buttonThirtyQuestions.setVisibility(View.GONE);
                buttonSixtyQuestions.setVisibility(View.GONE);
                x = randomizer.nextInt(101);
                y = randomizer.nextInt(101);
                textViewQuestion.setText(x + " + "
                        + y + " = ?");
                textViewQuestion.setVisibility(View.VISIBLE);
                editTextNumber.setVisibility(View.VISIBLE);
                buttonAnswer.setVisibility(View.VISIBLE);
            }
        });

        buttonThirtyQuestions.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                countQuestions = 30;
                counter = 30;
                textViewGreeting.setVisibility(View.GONE);
                buttonTenQuestions.setVisibility(View.GONE);
                buttonThirtyQuestions.setVisibility(View.GONE);
                buttonSixtyQuestions.setVisibility(View.GONE);
                x = randomizer.nextInt(101);
                y = randomizer.nextInt(101);
                textViewQuestion.setText(x + " + "
                        + y + " = ?");
                textViewQuestion.setVisibility(View.VISIBLE);
                editTextNumber.setVisibility(View.VISIBLE);
                buttonAnswer.setVisibility(View.VISIBLE);
            }
        });

        buttonSixtyQuestions.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                countQuestions = 60;
                counter = 60;
                textViewGreeting.setVisibility(View.GONE);
                buttonTenQuestions.setVisibility(View.GONE);
                buttonThirtyQuestions.setVisibility(View.GONE);
                buttonSixtyQuestions.setVisibility(View.GONE);
                x = randomizer.nextInt(101);
                y = randomizer.nextInt(101);
                textViewQuestion.setText(x + " + "
                        + y + " = ?");
                textViewQuestion.setVisibility(View.VISIBLE);
                editTextNumber.setVisibility(View.VISIBLE);
                buttonAnswer.setVisibility(View.VISIBLE);
            }
        });

        buttonAnswer.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int answer = Integer.parseInt(editTextNumber.getText().toString());
                if (x + y == answer) {
                    countRightQuestions++;
                    textViewCorrectAnswer.setVisibility(View.VISIBLE);
                    textViewIncorrectAnswer.setVisibility(View.GONE);
                } else {
                    countWrongQuestions++;
                    textViewIncorrectAnswer.setVisibility(View.VISIBLE);
                    textViewCorrectAnswer.setVisibility(View.GONE);
                }
                counter--;
                editTextNumber.setVisibility(View.GONE);
                buttonAnswer.setVisibility(View.GONE);
                buttonNext.setVisibility(View.VISIBLE);
            }
        });

        buttonNext.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (counter == 0) {
                    textViewQuestion.setVisibility(View.GONE);
                    buttonNext.setVisibility(View.GONE);
                    textViewCorrectAnswer.setVisibility(View.GONE);
                    textViewIncorrectAnswer.setVisibility(View.GONE);
                    textViewResult.setVisibility(View.VISIBLE);
                    textViewAll.setText("All questions: " + countQuestions);
                    textViewCorrectResult.setText("Right answers: " + countRightQuestions);
                    textViewIncorrectResult.setText("Wrong answers: " + countWrongQuestions);
                    textViewAll.setVisibility(View.VISIBLE);
                    textViewCorrectResult.setVisibility(View.VISIBLE);
                    textViewIncorrectResult.setVisibility(View.VISIBLE);
                } else {
                    x = randomizer.nextInt(101);
                    y = randomizer.nextInt(101);
                    textViewQuestion.setText(x + " + "
                            + y + " = ?");
                    textViewQuestion.setVisibility(View.VISIBLE);
                    editTextNumber.setVisibility(View.VISIBLE);
                    buttonAnswer.setVisibility(View.VISIBLE);
                    textViewIncorrectAnswer.setVisibility(View.GONE);
                    textViewCorrectAnswer.setVisibility(View.GONE);
                    buttonNext.setVisibility(View.GONE);
                }
            }
        });

    }
}