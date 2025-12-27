package com.example.ex09111;

import android.graphics.Color;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

/**
 * @author Student
 * @version 1.0
 * This activity handles the second screen which includes a 4-color options menu
 * and a button to return to the first screen.
 */
public class SecondActivity extends AppCompatActivity {
    View layout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);
        layout = findViewById(R.id.second_layout);
    }

    /**
     * Closes current activity and returns to the first activity.
     * @param view The button view clicked.
     */
    public void goBack(View view) {
        finish(); // Correct way to return back without creating a loop
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_second, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.color_red) layout.setBackgroundColor(Color.RED);
        else if (id == R.id.color_green) layout.setBackgroundColor(Color.GREEN);
        else if (id == R.id.color_blue) layout.setBackgroundColor(Color.BLUE);
        else if (id == R.id.yellow) layout.setBackgroundColor(Color.YELLOW);
        return true;
    }
}