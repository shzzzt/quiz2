package com.example.quiz2;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

public class BMIActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bmi);
        setupBMICalculator();
        setupBackButton();
    }

    private void setupBMICalculator() {
        Button button = findViewById(R.id.button);
        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                final EditText heightText = findViewById(R.id.heightInput);
                String heightStr = heightText.getText().toString();
                if (heightStr.isEmpty()) return;
                double height = Double.parseDouble(heightStr);

                final EditText weightText = findViewById(R.id.weightInput);
                String weightStr = weightText.getText().toString();
                if (weightStr.isEmpty()) return;
                double weight = Double.parseDouble(weightStr);

                double BMI = weight / (height * height);

                final EditText BMIResult = findViewById(R.id.BMIResult);
                BMIResult.setText(String.format("%.2f", BMI));

                String BMI_Cat;
                if (BMI < 15)
                    BMI_Cat = "Very severely underweight";
                else if (BMI < 16)
                    BMI_Cat = "Severely underweight";
                else if (BMI < 18.5)
                    BMI_Cat = "Underweight";
                else if (BMI < 25)
                    BMI_Cat = "Normal";
                else if (BMI < 30)
                    BMI_Cat = "Overweight";
                else if (BMI < 35)
                    BMI_Cat = "Obese Class 1 – Moderately Obese";
                else if (BMI < 40)
                    BMI_Cat = "Obese Class 2 - Severely Obese";
                else
                    BMI_Cat = "Obese Class 3 - Very Severely Obese";

                final TextView BMICategory = findViewById(R.id.BMICategory);
                BMICategory.setText(BMI_Cat);

                String weightChangeMessage;
                double heightSquared = height * height;
                if (BMI < 18.5) {
                    double targetWeightNormal = 18.5 * heightSquared;
                    double weightToGain = targetWeightNormal - weight;
                    weightChangeMessage = String.format("Gain %.1f kg for Normal BMI", weightToGain);
                } else if (BMI < 25) {
                    double targetWeightObese = 30 * heightSquared;
                    double targetWeightUnderweight = 18.5 * heightSquared;
                    double weightToObese = targetWeightObese - weight;
                    double weightToUnderweight = weight - targetWeightUnderweight;
                    weightChangeMessage = String.format("You are %.1f kg away to be Obese, and %.1f kg away to be Underweight",
                            weightToObese, weightToUnderweight);
                } else {
                    double targetWeightNormal = 25 * heightSquared;
                    double weightToLose = weight - targetWeightNormal;
                    weightChangeMessage = String.format("Lose %.1f kg to have Normal BMI", weightToLose);
                }

                final TextView weightChange = findViewById(R.id.weightChange);
                weightChange.setText(weightChangeMessage);
            }
        });
    }

    private void setupBackButton() {
        Button backButton = findViewById(R.id.backButtonBMI);
        backButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }
}