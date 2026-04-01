package com.example.anamarie_tip;

import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.text.DecimalFormat;

public class MainActivity extends AppCompatActivity {
    TipCalculator tipCalculator;
    EditText amount;
    TextView tipAmount;
    SeekBar tipSeeker;
    double tip = 0.1;
    private static final DecimalFormat decFormat = new DecimalFormat("0.00");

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

        tipCalculator = new TipCalculator();
        amount = findViewById(R.id.costOfService);
        tipAmount = findViewById(R.id.tipAmount);
        tipSeeker = findViewById(R.id.tip_seeker);

        tipSeeker.setMax(100);

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            tipSeeker.setMin(10);
        }

        tipSeeker.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            int progressValue = 10;

            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                progressValue = progress;
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {
            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {
                double tipPercent = progressValue;
                tip = tipPercent / 100;
                Toast.makeText(MainActivity.this,
                        "Service Tip is at " + tipPercent + "%", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void calculateTip(double tip, double total_amount) {
        double result = tipCalculator.calculateTip(tip, total_amount);
        tipAmount.setText(decFormat.format(result));
    }

    public void calculateTip(View view) {
        if (amount.getText().toString().isEmpty()) {
            Toast.makeText(MainActivity.this,
                    "Please fill in the cost of service", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            double serviceAmount = Double.parseDouble(amount.getText().toString());
            calculateTip(tip, serviceAmount);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Invalid input", Toast.LENGTH_SHORT).show();
        }
    }
}