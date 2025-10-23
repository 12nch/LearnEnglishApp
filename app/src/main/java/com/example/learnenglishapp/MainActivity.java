package com.example.learnenglishapp;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.example.learnenglishapp.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {
    private ActivityMainBinding binding;
    private SharedPreferences preferences;
    private Intent musicIntent;
    private static final String PREF_NAME = "AppSettings";
    private static final String KEY_BGM_ENABLED = "bgm_enabled";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        preferences = getSharedPreferences(PREF_NAME, MODE_PRIVATE);
        musicIntent = new Intent(this, MusicService.class);

        binding.btnMateri.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, MateriActivity.class));
        });
        binding.btnKuis.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, QuizActivity.class));
        });
        binding.switchBgm.setOnCheckedChangeListener((buttonView, isChecked) -> {
            preferences.edit().putBoolean(KEY_BGM_ENABLED, isChecked).apply();
            applySavedBgm();
        });
    }

    private void applySavedBgm() {
        boolean bgmEnabled = preferences.getBoolean(KEY_BGM_ENABLED, true);
        binding.switchBgm.setChecked(bgmEnabled);
        if (bgmEnabled) {
            startService(musicIntent);
        } else {
            stopService(musicIntent);
        }
    }
}