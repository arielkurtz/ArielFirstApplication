
package com.example.arielfirstapplication;

import android.os.Bundle;
import android.view.View;
import android.widget.Switch;

import android.widget.Switch;
import android.widget.ImageView;
import android.widget.Button;
import android.widget.SeekBar;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private Switch swYuval;
    private ImageView imgFlag;
    private Button btnBottom;

    private SeekBar seekBar;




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

        swYuval.setOnCheckedChangeListener((buttonView, isChecked) -> {

            if (isChecked) {
                imgFlag.setVisibility(View.VISIBLE);
                btnBottom.setVisibility(View.VISIBLE);
            } else {
                imgFlag.setVisibility(View.INVISIBLE);
                btnBottom.setVisibility(View.INVISIBLE);
            }

            if (swYuval.isChecked()) {
                imgFlag.setVisibility(View.VISIBLE);
                btnBottom.setVisibility(View.VISIBLE);
            }
            else {
                imgFlag.setVisibility(View.INVISIBLE);
                btnBottom.setVisibility(View.INVISIBLE);
            }

        });


        SeekBar seekBar = findViewById(R.id.seekBar);

        seekBar.setOnSeekBarChangeListener(
                new SeekBar.OnSeekBarChangeListener() {

                    @Override
                    public void onProgressChanged(
                            SeekBar seekBar, int progress, boolean fromUser) {

                        imgFlag.setAlpha(progress / 100f);
                    }

                    @Override
                    public void onStartTrackingTouch(SeekBar seekBar) {
                    }

                    @Override
                    public void onStopTrackingTouch(SeekBar seekBar) {
                    }
                }
        );
    }




}
