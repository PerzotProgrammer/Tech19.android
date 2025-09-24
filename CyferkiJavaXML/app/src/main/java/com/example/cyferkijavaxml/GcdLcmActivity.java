package com.example.cyferkijavaxml;

import android.os.Bundle;

import android.widget.Button;
import android.widget.TextView;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class GcdLcmActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_gcd_lcm);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        MathSingleton mathSingleton = MathSingleton.getInstance();

        TextView number1 = findViewById(R.id.Number1);
        TextView number2 = findViewById(R.id.Number2);
        TextView output1 = findViewById(R.id.Output1);
        TextView output2 = findViewById(R.id.Output2);
        Button button = findViewById(R.id.calculateButton);
        
        button.setOnClickListener(click -> {
            int gcd = mathSingleton.gcd(Integer.parseInt(number1.getText().toString()), Integer.parseInt(number2.getText().toString()));
            int lcm = mathSingleton.lcm(Integer.parseInt(number1.getText().toString()), Integer.parseInt(number2.getText().toString()));

            output1.setText("NWD: " + gcd);
            output2.setText("NWW: " + lcm);
        });
    }
}