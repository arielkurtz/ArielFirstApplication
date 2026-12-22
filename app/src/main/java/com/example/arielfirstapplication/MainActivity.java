package com.example.arielfirstapplication;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;
import android.widget.TextView;
import android.widget.EditText;
import android.graphics.Color;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import android.widget.ImageView;

public class MainActivity extends AppCompatActivity {

    private EditText etGuess;

    private TextView tvGuess;
    private Button btnCheck;
    private Button btnRestart;
    private TextView tvAttempts;
    private TextView tvResult;

    private EditText etMin;
    private EditText etMax;
    private TextView tvHistory;

    private int secretNumber;
    private int attempts = 0;

    private int min = 1;
    private int max = 100;
    private String history = "";

    private int defaultColor;

    private Button btnPlus;
    private Button btnMinus;
    private Button btnPlus10;
    private Button btnMinus10;

    private int guess = 1;

    private ImageView imgTrophy;


    private void changeGuess(int change) {

        int guess;

        try {
            guess = Integer.parseInt(etGuess.getText().toString());
        } catch (NumberFormatException e) {
            guess = min;
        }

        if (guess > max) {
            guess = max;
        }

        if (guess < min) {
            guess = min;
        }

        guess = guess + change;

        if (guess > max) {
            guess = max;
        }

        if (guess < min) {
            guess = min;
        }

        etGuess.setText("" + guess);
    }


    //פעולה שמשביטה את הכפתורים בסיום המשחק

    private void endGame() {

        btnCheck.setEnabled(false);

        btnPlus.setEnabled(false);
        btnMinus.setEnabled(false);

        btnPlus10.setEnabled(false);
        btnMinus10.setEnabled(false);

        etGuess.setEnabled(false);
    }



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(
                findViewById(R.id.main),
                (v, insets) -> {
                    Insets systemBars = insets.getInsets(
                            WindowInsetsCompat.Type.systemBars()
                    );

                    v.setPadding(
                            systemBars.left,
                            systemBars.top,
                            systemBars.right,
                            systemBars.bottom
                    );

                    return insets;


                }


        );

        // קישור הרכיבים למסך
        etGuess = findViewById(R.id.etGuess);
        btnCheck = findViewById(R.id.btnCheck);
        btnRestart = findViewById(R.id.btnRestart);
        tvAttempts = findViewById(R.id.tvAttempts);
        tvResult = findViewById(R.id.tvResult);
        defaultColor = tvResult.getCurrentTextColor();

        etMin = findViewById(R.id.etMin);
        etMax = findViewById(R.id.etMax);
        tvHistory = findViewById(R.id.tvHistory);

        // הכפתורים החדשים של פלוס ומינוס
        btnPlus = findViewById(R.id.btnPlus);
        btnMinus = findViewById(R.id.btnMinus);
        btnPlus10 = findViewById(R.id.btnPlus10);
        btnMinus10 = findViewById(R.id.btnMinus10);

        imgTrophy = findViewById(R.id.imgTrophy);
        imgTrophy.setVisibility(View.GONE);

        // הגרלת מספר
        secretNumber = (int)(Math.random() * (max - min + 1L)) + min;

//תכנות הכפתורים וקריאה לפעולה changeGuess
        btnPlus.setOnClickListener(v -> {
            changeGuess(1);
        });

        btnMinus.setOnClickListener(v -> {
            changeGuess(-1);
        });

        btnPlus10.setOnClickListener(v -> {
            changeGuess(10);
        });

        btnMinus10.setOnClickListener(v -> {
            changeGuess(-10);
        });


        // כפתור בדיקת ניחוש
        btnCheck.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                int guess;

                // בדיקת תקינות הקלט
                try {
                    guess = Integer.parseInt(etGuess.getText().toString());
                } catch (NumberFormatException e) {
                    tvResult.setText("אנא הכנס מספר חוקי");
                    return;
                }

                // בדיקה שהמספר נמצא בטווח
                if (guess < min || guess > max) {
                    tvResult.setText("אנא הכנס מספר בין " + min + " ל-" + max);
                    return;
                }

                // הגדלת מספר הניסיונות
                attempts++;
                tvAttempts.setText("מספר ניסיונות: " + attempts + "/10");

                // עדכון היסטוריית הניחושים
                history = history + guess + " ";
                tvHistory.setText("היסטוריית ניחושים: " + history);

                int distance = Math.abs(secretNumber - guess);

                String hint = "";

                if (distance <= 5) {
                    hint = "🔥 רותח";

                } else if (distance <= 10) {
                    hint = "☀️ חם";

                } else if (distance <= 20) {
                    hint = "💧 קר";

                } else {
                    hint = "❄️ קפוא";
                }

                // בדיקת הניחוש
                // בדיקת הניחוש
                if (guess == secretNumber) {

                    tvResult.setText("כל הכבוד! גילית את המספר הנכון ב-"
                            + attempts + " צעדים!");

                    tvResult.setTextColor(Color.GREEN);
                    imgTrophy.setVisibility(View.VISIBLE);

                    endGame();

                } else if (attempts == 10) {

                    tvResult.setText("הפסדת! המספר הנכון היה: " + secretNumber);
                    tvResult.setTextColor(Color.RED);

                    endGame();

                } else if (guess > secretNumber) {

                    tvResult.setText("המספר גדול מדי! " + hint);
                    tvResult.setTextColor(Color.RED);

                } else {

                    tvResult.setText("המספר קטן מדי! " + hint);
                    tvResult.setTextColor(Color.RED);
                }
            }
        });



        // כפתור משחק חדש
        btnRestart.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                int newMin;
                int newMax;

                // קליטת הטווח החדש
                try {
                    newMin = Integer.parseInt(etMin.getText().toString());
                    newMax = Integer.parseInt(etMax.getText().toString());

                } catch (NumberFormatException e) {
                    tvResult.setText("אנא הכנס טווח חוקי");
                    return;
                }

                // בדיקת תקינות הטווח
                if (newMin < 0 || newMin >= newMax || newMax > 100) {
                    tvResult.setText("טווח לא תקין");
                    return;
                }

                min = newMin;
                max = newMax;

                // הגרלת מספר חדש
                secretNumber = (int)(Math.random() * (max - min + 1L)) + min;

                Toast.makeText(MainActivity.this,
                        "מינימום: " + min + " מקסימום: " + max,
                        Toast.LENGTH_LONG).show();

                // איפוס המשתנים
                attempts = 0;
                history = "";

                // איפוס התצוגה
                tvAttempts.setText("מספר ניסיונות: 0/10");
                tvResult.setText("");
                etGuess.setText("");
                tvHistory.setText("היסטוריית ניחושים: ");
                tvResult.setTextColor(defaultColor);
                imgTrophy.setVisibility(View.GONE);

                // הפעלת המשחק מחדש
                btnCheck.setEnabled(true);

                btnPlus.setEnabled(true);
                btnMinus.setEnabled(true);
                btnPlus10.setEnabled(true);
                btnMinus10.setEnabled(true);

                etGuess.setEnabled(true);

            }
        });
    }
}