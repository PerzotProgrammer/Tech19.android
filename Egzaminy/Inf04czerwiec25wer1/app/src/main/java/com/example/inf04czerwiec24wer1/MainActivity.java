package com.example.inf04czerwiec24wer1;

import android.os.Bundle;

import android.widget.ImageView;
import android.widget.TextView;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Random;
import java.util.concurrent.atomic.AtomicInteger;

public class MainActivity extends AppCompatActivity {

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

        int[] diceIds = {R.id.dice1, R.id.dice2, R.id.dice3, R.id.dice4, R.id.dice5, R.id.dice6};
        ArrayList<ImageView> dices = new ArrayList<>();
        for (int id : diceIds) {
            dices.add(findViewById(id));
        }

        TextView outputSum = findViewById(R.id.outputSum);
        TextView outputTotal = findViewById(R.id.outputTotal);

        AtomicInteger outputSumInt = new AtomicInteger();
        AtomicInteger outputTotalInt = new AtomicInteger();

        Random random = new Random();

        findViewById(R.id.buttonRoll).setOnClickListener(l -> {
                    Integer[] rolls = {0, 0, 0, 0, 0, 0};

                    outputSumInt.set(0);
                    for (ImageView dice : dices) {
                        int randInt = random.nextInt(6);
                        switch (randInt) {
                            case 0 -> {
                                dice.setImageResource(R.drawable.k1);
                                rolls[0] += 1;
                            }
                            case 1 -> {
                                dice.setImageResource(R.drawable.k2);
                                rolls[1] += 1;
                            }
                            case 2 -> {
                                dice.setImageResource(R.drawable.k3);
                                rolls[2] += 1;
                            }
                            case 3 -> {
                                dice.setImageResource(R.drawable.k4);
                                rolls[3] += 1;
                            }
                            case 4 -> {
                                dice.setImageResource(R.drawable.k5);
                                rolls[4] += 1;
                            }
                            case 5 -> {
                                dice.setImageResource(R.drawable.k6);
                                rolls[5] += 1;
                            }
                            default -> dice.setImageResource(R.drawable.question);
                        }
                    }

                    for (int i = 0; i < 6; i++) {
                        if (rolls[i] > 1) {
                            outputSumInt.addAndGet((rolls[i]) * (i + 1));
                            outputTotalInt.addAndGet((rolls[i]) * (i + 1));

                        }
                    }

                    outputSum.setText("Wynik tego losowania: " + outputSumInt);
                    outputTotal.setText("Wynik gry: " + outputTotalInt);
                }
        );

        findViewById(R.id.buttonReset).setOnClickListener(l -> {
            outputSum.setText("Wynik tego losowania: 0");
            outputTotal.setText("Wynik gry: 0");
            outputTotalInt.set(0);
            outputSumInt.set(0);
            for (ImageView dice : dices) {
                dice.setImageResource(R.drawable.question);
            }
        });
    }
}