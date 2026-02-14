package com.example.login;

import android.content.Intent;
import android.os.Bundle;
import android.support.v7.app.AppCompatActivity;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;
import android.content.SharedPreferences;
import android.net.Uri;


public class HomeActivity extends AppCompatActivity {

    private SharedPreferences prefs;
    private boolean soundOn;
    private boolean musicOn;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);
        prefs = getSharedPreferences("GameSettings", MODE_PRIVATE);
        soundOn = prefs.getBoolean("sound_on", true);
        musicOn = prefs.getBoolean("music_on", true);

        // Find Buttons
        Button btnRPS = findViewById(R.id.btn_rps);
        Button btnTTT = findViewById(R.id.btn_ttt);
        Button btnBalloon = findViewById(R.id.btn_balloon);
        Button btnTap = findViewById(R.id.btn_tap);
        Button btnMem = findViewById(R.id.btn_memory);

        // Click listeners for games
        btnTTT.setOnClickListener(v -> showMessage("Starting Tic-Tac-Toe"));
        btnRPS.setOnClickListener(v -> showMessage("Starting Rock-Paper-Scissors"));
        btnBalloon.setOnClickListener(v -> showMessage("Starting Pop a Balloon"));
        btnTap.setOnClickListener(v -> showMessage("Starting Tap the Button"));
        btnMem.setOnClickListener(v -> showMessage("Starting Memory Card"));
    }

    private void showMessage(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.mymenu, menu);

        // Update menu titles based on saved state
        menu.findItem(R.id.menu_sound)
                .setTitle("Sound Effects: " + (soundOn ? "ON" : "OFF"));

        menu.findItem(R.id.menu_music)
                .setTitle("Music: " + (musicOn ? "ON" : "OFF"));

        return true;
    }

    @Override
    public boolean onOptionsItemSelected( MenuItem item) {

        SharedPreferences.Editor editor = prefs.edit();

        if (item.getItemId() == R.id.menu_sound) {
            soundOn = !soundOn;
            editor.putBoolean("sound_on", soundOn);
            editor.apply();

            item.setTitle("Sound Effects: " + (soundOn ? "ON" : "OFF"));
            return true;

        } else if (item.getItemId() == R.id.menu_music) {
            musicOn = !musicOn;
            editor.putBoolean("music_on", musicOn);
            editor.apply();

            item.setTitle("Music: " + (musicOn ? "ON" : "OFF"));

            // Optional: pause/resume background music here
            // MusicManager.pauseOrResume(musicOn);

            return true;

        }
     else if (item.getItemId() == R.id.menu_language) {
            Toast.makeText(this, "Opening Language preferences", Toast.LENGTH_SHORT).show();
        return true;

    }
        
        else if (item.getItemId() == R.id.menu_contact) {
            Toast.makeText(this, "Redirecting to mail", Toast.LENGTH_SHORT).show();
            return true;
        }

        return super.onOptionsItemSelected(item);
    }
}