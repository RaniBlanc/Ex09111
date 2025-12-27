package com.example.ex09111;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;

/**
 * @author Student
 * @version 1.0
 * This activity handles the first screen which includes a 3-color options menu
 * and a button to transition to the second screen.
 */
public class MainActivity extends AppCompatActivity {
    View layout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        layout = findViewById(R.id.main_layout);
    }

    /**
     * Starts the SecondActivity.
     * @param view The button view clicked.
     */
    public void goToSecond(View view) {
        Intent intent = new Intent(this, SecondActivity.class);
        startActivity(intent);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_first, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.color_red) layout.setBackgroundColor(Color.RED);
        else if (id == R.id.color_green) layout.setBackgroundColor(Color.GREEN);
        else if (id == R.id.color_blue) layout.setBackgroundColor(Color.BLUE);
        return true;
    }
}