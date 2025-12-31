package com.example.calorierate;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;

import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.content.Intent;
import android.content.ClipboardManager;
import android.content.ClipData;
import android.content.Context;
import java.text.DecimalFormat;

public class MainActivity extends AppCompatActivity {

    private EditText editCalories, editHours;
    private TextView textResult;
    private AppCompatButton btnCopy, btnShare;
    private String resultText = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editCalories = findViewById(R.id.editCalories);
        editHours = findViewById(R.id.editHours);
        textResult = findViewById(R.id.textCalorieRateResult);
        btnCopy = findViewById(R.id.btnCopyCalorieRate);
        btnShare = findViewById(R.id.btnShareCalorieRate);

        findViewById(R.id.btnCalculateCalorieRate)
                .setOnClickListener(v -> calculateCalorieRate());
        btnCopy.setOnClickListener(v -> copyResult());
        btnShare.setOnClickListener(v -> shareResult());
        findViewById(R.id.btnResetCalorieRate)
                .setOnClickListener(v -> reset());
    }

    private void calculateCalorieRate() {
        String calStr = editCalories.getText().toString().trim();
        String hourStr = editHours.getText().toString().trim();

        if (calStr.isEmpty() || hourStr.isEmpty()) {
            Toast.makeText(this, "Enter all values", Toast.LENGTH_SHORT).show();
            return;
        }

        double calories = Double.parseDouble(calStr);
        double hours = Double.parseDouble(hourStr);

        if (calories <= 0 || hours <= 0) {
            Toast.makeText(this, "Invalid input", Toast.LENGTH_SHORT).show();
            return;
        }

        double perHour = calories / hours;
        double perMinute = perHour / 60.0;
        double dailyEstimate = perHour * 24;

        DecimalFormat df = new DecimalFormat("#.##");

        resultText =
                "Calories per hour: " + df.format(perHour) + "\n" +
                        "Calories per minute: " + df.format(perMinute) + "\n" +
                        "Daily estimate: " + df.format(dailyEstimate);

        textResult.setText(resultText);
        btnCopy.setVisibility(View.VISIBLE);
        btnShare.setVisibility(View.VISIBLE);
    }

    private void copyResult() {
        ClipboardManager clipboard =
                (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        clipboard.setPrimaryClip(
                ClipData.newPlainText("CalorieRate", resultText));
        Toast.makeText(this, "Copied!", Toast.LENGTH_SHORT).show();
    }

    private void shareResult() {
        Intent intent = new Intent(Intent.ACTION_SEND);
        intent.setType("text/plain");
        intent.putExtra(Intent.EXTRA_TEXT, resultText);
        startActivity(Intent.createChooser(intent, "Share Result"));
    }

    private void reset() {
        editCalories.setText("");
        editHours.setText("");
        textResult.setText("Calorie rate result will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);
        resultText = "";
    }
}
