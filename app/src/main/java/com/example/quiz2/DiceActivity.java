package com.example.quiz2;

import androidx.appcompat.app.AppCompatActivity;

import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.AnimationDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Spinner;
import java.util.Random;

public class DiceActivity extends AppCompatActivity {
    private ImageView diceImg1;
    private ImageView diceImg2;
    private ImageView diceImg3;
    private ImageView diceImg4;
    private ImageView diceImg5;
    private TextView diceResult;
    private TextView numresult1;
    private TextView numresult2;
    private TextView numresult3;
    private TextView numresult4;
    private TextView numresult5;
    private Spinner spinner;
    private int numberOfDice = 1;
    private Handler colorChangeHandler = new Handler();
    private Runnable colorChangeRunnable;
    private Random random = new Random();


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dice);

        diceImg1 = findViewById(R.id.diceImage1);
        diceImg2 = findViewById(R.id.diceImage2);
        diceImg3 = findViewById(R.id.diceImage3);
        diceImg4 = findViewById(R.id.diceImage4);
        diceImg5 = findViewById(R.id.diceImage5);
        diceResult = findViewById(R.id.rollResult);
        numresult1 = findViewById(R.id.result1);
        numresult2 = findViewById(R.id.result2);
        numresult3 = findViewById(R.id.result3);
        numresult4 = findViewById(R.id.result4);
        numresult5 = findViewById(R.id.result5);
        spinner = findViewById(R.id.diceSpinner);

        setupSpinner();
        setupDiceRoller();
        setupBackButton();
        diceImg1.setVisibility(View.VISIBLE);

    }
    private void setupSpinner(){
        String[] items = {"1 dice", "2 dices", "3 dices", "4 dices"};
        // Create adapter
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                items
        );

        // Set dropdown layout
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);

        // Set adapter to spinner
        spinner.setAdapter(adapter);

        // Set item selection listener
        spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                String selectedItem = parent.getItemAtPosition(position).toString();
                switch (position) {
                    case 0:
                        numberOfDice = 1;
                        diceImg1.setVisibility(View.GONE);
                        diceImg2.setVisibility(View.GONE);
                        diceImg3.setVisibility(View.VISIBLE);
                        diceImg4.setVisibility(View.GONE);
                        diceImg5.setVisibility(View.GONE);
                        numresult1.setText("");
                        numresult2.setText("");
                        numresult3.setText("");
                        numresult4.setText("");
                        numresult5.setText("");
                        break;
                    case 1:
                        numberOfDice = 2;
                        diceImg3.setVisibility(View.GONE);
                        diceImg2.setVisibility(View.VISIBLE);
                        diceImg1.setVisibility(View.VISIBLE);
                        diceImg5.setVisibility(View.GONE);
                        diceImg4.setVisibility(View.GONE);
                        numresult1.setText("");
                        numresult2.setText("");
                        numresult3.setText("");
                        numresult4.setText("");
                        numresult5.setText("");

                        break;
                    case 2:
                        numberOfDice = 3;
                        diceImg1.setVisibility(View.VISIBLE);
                        diceImg2.setVisibility(View.VISIBLE);
                        diceImg3.setVisibility(View.VISIBLE);
                        diceImg5.setVisibility(View.GONE);
                        diceImg4.setVisibility(View.GONE);
                        numresult1.setText("");
                        numresult2.setText("");
                        numresult3.setText("");
                        numresult4.setText("");
                        numresult5.setText("");
                        break;
                    case 3:
                        numberOfDice = 4;
                        diceImg1.setVisibility(View.VISIBLE);
                        diceImg2.setVisibility(View.VISIBLE);
                        diceImg3.setVisibility(View.GONE);
                        diceImg4.setVisibility(View.VISIBLE);
                        diceImg5.setVisibility(View.VISIBLE);
                        numresult1.setText("");
                        numresult2.setText("");
                        numresult4.setText("");
                        numresult5.setText("");
                        numresult3.setText("");
                        break;
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> adapterView) {
                resetDiceVisibility();
                diceImg1.setVisibility(View.VISIBLE);
                numberOfDice = 1;
            }
        });
    }
    private void resetDiceVisibility() {
        diceImg1.setVisibility(View.GONE);
        diceImg2.setVisibility(View.GONE);
        diceImg3.setVisibility(View.GONE);
        diceImg4.setVisibility(View.GONE);
        diceImg5.setVisibility(View.GONE);
    }

    private void setupDiceRoller() {
        Button button = findViewById(R.id.rollButton);
        Spinner spinner = findViewById(R.id.diceSpinner);

        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Random rand = new Random();
                final int[] results = new int[5];

                for (int i = 0; i < results.length; i++) {
                    results[i] = rand.nextInt(6) + 1; // Generates a random number from 1 to 6
                }


                startRollingAnimation();
                startRandomColorAnimation();

                new Handler().postDelayed(new Runnable() {
                    @Override
                    public void run() {
                        stopRollingAnimation();
                        stopRandomColorAnimation(); // Stop color changing
                        removeColorFilters();
                        updateAllDiceImages(results);
                        int total = calculateTotal(results);
                        diceResult.setText("Total: " + total + " (Dice: " + formatResults(results) + ")");
                    }
                }, 1000);
            }
        });

    }
    private void startRandomColorAnimation() {
        colorChangeRunnable = new Runnable() {
            @Override
            public void run() {
                applyRandomColorFilters();
                colorChangeHandler.postDelayed(this, 150); // Change color every 150ms
            }
        };
        colorChangeHandler.post(colorChangeRunnable);
    }

    private void stopRandomColorAnimation() {
        if (colorChangeRunnable != null) {
            colorChangeHandler.removeCallbacks(colorChangeRunnable);
        }
    }

    private void applyRandomColorFilters() {
        ImageView[] diceImages = {diceImg1, diceImg2, diceImg3, diceImg4, diceImg5};

        for (ImageView dice : diceImages) {
            if (dice.getVisibility() == View.VISIBLE) {

                int randomColor = getRandomColor();

                // Apply color filter using PorterDuff mode
                ColorFilter colorFilter = new PorterDuffColorFilter(randomColor, PorterDuff.Mode.OVERLAY);
                dice.setColorFilter(colorFilter);
            }
        }
    }

    private void removeColorFilters() {
        ImageView[] diceImages = {diceImg1, diceImg2, diceImg3, diceImg4, diceImg5};

        for (ImageView dice : diceImages) {
            dice.clearColorFilter();
        }
    }

    private int getRandomColor() {
        // Generate vibrant random colors
        int[] vibrantColors = {
                Color.RED, Color.GREEN, Color.BLUE, Color.YELLOW, Color.MAGENTA, Color.CYAN,
                Color.parseColor("#FF6B35"), // Orange
                Color.parseColor("#6A0572"), // Purple
                Color.parseColor("#06D6A0"), // Teal
                Color.parseColor("#FFD166"), // Gold
                Color.parseColor("#EF476F"), // Pink
                Color.parseColor("#118AB2")  // Light Blue
        };

        return vibrantColors[random.nextInt(vibrantColors.length)];
    }
    private void updateAllDiceImages(int[]results) {
        // Update images for all visible dice
        if (diceImg1.getVisibility() == View.VISIBLE) {
            updateDiceImage(diceImg1, results[0]);
            numresult1.setText(String.valueOf(results[0]));

        }
        if (diceImg2.getVisibility() == View.VISIBLE) {
            updateDiceImage(diceImg2, results[1]);
            numresult2.setText(String.valueOf(results[1]));
        }
        if (diceImg3.getVisibility() == View.VISIBLE) {
            updateDiceImage(diceImg3, results[2]);
            numresult3.setText(String.valueOf(results[2]));
        }
        if (diceImg4.getVisibility() == View.VISIBLE) {
            updateDiceImage(diceImg4, results[3]);
            numresult4.setText(String.valueOf(results[3]));

        }
        if (diceImg5.getVisibility() == View.VISIBLE) {
            updateDiceImage(diceImg5, results[4]);
            numresult5.setText(String.valueOf(results[4]));
        }
    }

    private void updateDiceImage(ImageView diceImage, int rollResult) {
        switch (rollResult) {
            case 1:
                diceImage.setImageResource(R.drawable.dice1);
                break;
            case 2:
                diceImage.setImageResource(R.drawable.dice2);
                break;
            case 3:
                diceImage.setImageResource(R.drawable.dice3);
                break;
            case 4:
                diceImage.setImageResource(R.drawable.dice4);
                break;
            case 5:
                diceImage.setImageResource(R.drawable.dice5);
                break;
            case 6:
                diceImage.setImageResource(R.drawable.dice6);
                break;
        }
    }
    private int calculateTotal(int[] results) {
        int total = 0;
        if (diceImg1.getVisibility() == View.VISIBLE) total += results[0];
        if (diceImg2.getVisibility() == View.VISIBLE) total += results[1];
        if (diceImg3.getVisibility() == View.VISIBLE) total += results[2];
        if (diceImg4.getVisibility() == View.VISIBLE) total += results[3];
        if (diceImg5.getVisibility() == View.VISIBLE) total += results[4];
        return total;
    }

    private String formatResults(int[] results) {
        StringBuilder sb = new StringBuilder();
        boolean first = true;
        if (diceImg1.getVisibility() == View.VISIBLE) {
            if (!first) sb.append(", ");
            sb.append(results[0]);
            first = false;
        }
        if (diceImg2.getVisibility() == View.VISIBLE) {
            if (!first) sb.append(", ");
            sb.append(results[1]);
            first = false;
        }
        if (diceImg3.getVisibility() == View.VISIBLE) {
            if (!first) sb.append(", ");
            sb.append(results[2]);
            first = false;
        }
        if (diceImg4.getVisibility() == View.VISIBLE) {
            if (!first) sb.append(", ");
            sb.append(results[3]);
            first = false;
        }
        if (diceImg5.getVisibility() == View.VISIBLE) {
            if (!first) sb.append(", ");
            sb.append(results[4]);
            first = false;
        }
        return sb.toString();
    }

    private void startRollingAnimation() {
        // Apply animation to all visible dice
        ImageView[] diceImages = {diceImg1, diceImg2, diceImg3, diceImg4, diceImg5};

        for (ImageView dice : diceImages) {
            if (dice.getVisibility() == View.VISIBLE) {
                AnimationDrawable animation = new AnimationDrawable();
                animation.addFrame(getResources().getDrawable(R.drawable.roll1), 100);
                animation.addFrame(getResources().getDrawable(R.drawable.roll2), 100);
                animation.addFrame(getResources().getDrawable(R.drawable.roll3), 100);
                animation.addFrame(getResources().getDrawable(R.drawable.roll4), 100);
                animation.addFrame(getResources().getDrawable(R.drawable.roll5), 100);
                animation.addFrame(getResources().getDrawable(R.drawable.roll6), 100);
                animation.setOneShot(false);

                dice.setImageDrawable(animation);
                animation.start();
            }
        }
    }

    private void stopRollingAnimation() {
        ImageView[] diceImages = {diceImg1, diceImg2, diceImg3, diceImg4, diceImg5};

        for (ImageView dice : diceImages) {
            if (dice.getDrawable() instanceof AnimationDrawable) {
                AnimationDrawable animation = (AnimationDrawable) dice.getDrawable();
                animation.stop();
            }
        }
    }

    private void setupBackButton() {
        Button backButton = findViewById(R.id.backButtonDice);
        backButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }
}