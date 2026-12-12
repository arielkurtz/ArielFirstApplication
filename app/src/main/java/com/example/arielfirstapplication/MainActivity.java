
package com.example.arielfirstapplication;

import android.os.Bundle;
import android.view.View;
import android.widget.Switch;

import android.widget.Switch;
import android.widget.ImageView;
import android.widget.Button;
import android.widget.SeekBar;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.widget.TextView;
import android.widget.EditText;

public class MainActivity extends AppCompatActivity {

    private Switch swYuval;
    private ImageView imgFlag;
    private Button btnBottom;

    private SeekBar seekBar;

    private TextView tvUserName;
    private Button btnSendMessage;
    private Button btnFollow;

    private EditText etGuess;
    private Button btnCheck;
    private Button btnRestart;
    private TextView tvAttempts;
    private TextView tvResult;

    private int secretNumber;
    private int attempts = 0;

    private EditText etMin;
    private EditText etMax;
    private TextView tvHistory;

    private int min = 1;
    private int max = 100;
    private String history = "";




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

        swYuval = findViewById(R.id.swYuval);
        imgFlag = findViewById(R.id.flagImage);
        btnBottom = findViewById(R.id.proudButton);


        tvUserName = findViewById(R.id.tvUserName);
        btnSendMessage = findViewById(R.id.btnSendMessage);
        btnFollow = findViewById(R.id.btnFollow);

        etGuess = findViewById(R.id.etGuess);
        btnCheck = findViewById(R.id.btnCheck);
        btnRestart = findViewById(R.id.btnRestart);
        tvAttempts = findViewById(R.id.tvAttempts);
        tvResult = findViewById(R.id.tvResult);

        etMin = findViewById(R.id.etMin);
        etMax = findViewById(R.id.etMax);
        tvHistory = findViewById(R.id.tvHistory);

// הגרלת מספר בין 1 ל-100
        secretNumber = (int)(Math.random() * (max - min + 1L)) + min;


        //ImageView image = findViewById(R.id.flagImage );

        imgFlag.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(MainActivity.this, "לחצת על התמונה!", Toast.LENGTH_SHORT).show();
            }
        });

        btnSendMessage.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(MainActivity.this,
                        R.string.opening_chat,
                        Toast.LENGTH_SHORT).show();
            }
        });

        btnFollow.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(MainActivity.this,
                        R.string.started_following,
                        Toast.LENGTH_SHORT).show();

                btnFollow.setText(R.string.following);
            }
        });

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

                if (guess < min || guess > max) {
                    tvResult.setText("אנא הכנס מספר בין " + min + " ל-" + max);
                    return;
                }

                // הגדלת מספר הניסיונות
                attempts++;
                tvAttempts.setText("מספר ניסיונות: " + attempts);
                history = history + guess + " ";
                tvHistory.setText("היסטוריית ניחושים: " + history);

                // בדיקת הניחוש
                if (guess > secretNumber) {
                    tvResult.setText("המספר גדול מדי, נסה מספר קטן יותר");

                } else if (guess < secretNumber) {
                    tvResult.setText("המספר קטן מדי, נסה מספר גדול יותר");

                } else {
                    tvResult.setText("כל הכבוד! גילית את המספר הנכון ב-"
                            + attempts + " צעדים!");

                    btnRestart.setVisibility(View.VISIBLE);
                    btnCheck.setEnabled(false);
                }
            }
        });



        ;

        swYuval.setOnCheckedChangeListener((buttonView, isChecked) -> {

            // בדיקה האם המתג מופעל
            if (isChecked) {
                imgFlag.setVisibility(View.VISIBLE); // הצגת תמונת הדגל
                btnBottom.setVisibility(View.VISIBLE); // הצגת הכפתור
            } else {
                imgFlag.setVisibility(View.INVISIBLE); // הסתרת תמונת הדגל
                btnBottom.setVisibility(View.INVISIBLE); // הסתרת הכפתור
            }

// בדיקת המצב הנוכחי של המתג
            if (swYuval.isChecked()) {
                imgFlag.setVisibility(View.VISIBLE); // הצגת תמונת הדגל
                btnBottom.setVisibility(View.VISIBLE); // הצגת הכפתור
            } else {
                imgFlag.setVisibility(View.INVISIBLE); // הסתרת תמונת הדגל
                btnBottom.setVisibility(View.INVISIBLE); // הסתרת הכפתור
            }

        });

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
                if (newMin < 0 || newMin >= newMax) {
                    tvResult.setText("טווח לא תקין");
                    return;
                }

                min = newMin;
                max = newMax;

// הגרלת מספר חדש
                secretNumber = (int)(Math.random() * (max - min + 1)) + min;

                Toast.makeText(MainActivity.this,
                        "מינימום: " + min +
                                " מקסימום: " + max,
                        Toast.LENGTH_LONG).show();

                // איפוס המשתנים
                attempts = 0;
                history = "";

                // איפוס התצוגה
                tvAttempts.setText("מספר ניסיונות: 0");
                tvResult.setText("");
                etGuess.setText("");
                tvHistory.setText("היסטוריית ניחושים: ");

                // הפעלת המשחק מחדש
                btnCheck.setEnabled(true);


            }

        }


        );
        ;


        // קישור משתנה פס הגלילה לרכיב במסך
        SeekBar seekBar = findViewById(R.id.seekBar);

// הגדרת מאזין לשינויים בפס הגלילה
        seekBar.setOnSeekBarChangeListener(
                new SeekBar.OnSeekBarChangeListener() {

                    @Override
                    // פעולה שמתבצעת בכל שינוי בערך של פס הגלילה
                    public void onProgressChanged(
                            SeekBar seekBar, int progress, boolean fromUser) {

                        // שינוי רמת השקיפות של תמונת הדגל
                        imgFlag.setAlpha(progress / 100f);
                    }

                    @Override
                    // פעולה שמתבצעת כאשר המשתמש מתחיל לגרור את פס הגלילה
                    public void onStartTrackingTouch(SeekBar seekBar) {
                    }

                    @Override
                    // פעולה שמתבצעת כאשר המשתמש מפסיק לגרור את פס הגלילה
                    public void onStopTrackingTouch(SeekBar seekBar) {
                    }
                }
        );
    }




}
