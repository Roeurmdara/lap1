package com.example.todo;

import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import android.util.Log;
import android.view.View;
import android.widget.Button;

import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private Button btnSwitchLang, btnSwitchTheme;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Log app start
        mony();

        // Apply saved language
        applySavedLanguage();

        // Set layout
        setContentView(R.layout.activity_main);

        // Example: log num1 + num2 directly
        int num1 = 10;
        int num2 = 20;
        int result = num1 + num2;
        Log.d("DebugLab", "num1 = " + num1 + ", num2 = " + num2 + ", result = " + result);

        // Apply edge-to-edge padding
        View mainLayout = findViewById(R.id.main);
        ViewCompat.setOnApplyWindowInsetsListener(mainLayout, (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Initialize buttons
        btnSwitchLang = findViewById(R.id.button_switch_lang);
        btnSwitchTheme = findViewById(R.id.button_switch_theme);

        // Language setup
        SharedPreferences prefs = getSharedPreferences("settings", MODE_PRIVATE);
        String currentLang = prefs.getString("lang", "en");
        btnSwitchLang.setText(currentLang.equals("en") ? "EN" : "KM");

        // Set correct icon for current theme on startup
        int currentNightMode = getResources().getConfiguration().uiMode & Configuration.UI_MODE_NIGHT_MASK;
        if (currentNightMode == Configuration.UI_MODE_NIGHT_YES) {
            btnSwitchTheme.setText("🌙"); // Dark mode
        } else {
            btnSwitchTheme.setText("☀️"); // Light mode
        }

        // Language switch listener
        btnSwitchLang.setOnClickListener(v -> {
            String lang = prefs.getString("lang", "en");
            if (lang.equals("en")) {
                setLocale("km");
            } else {
                setLocale("en");
            }
        });

        // Theme switch listener
        btnSwitchTheme.setOnClickListener(v -> {
            int currentMode = getResources().getConfiguration().uiMode & Configuration.UI_MODE_NIGHT_MASK;
            if (currentMode == Configuration.UI_MODE_NIGHT_YES) {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);
                btnSwitchTheme.setText("☀️");
            } else {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES);
                btnSwitchTheme.setText("🌙");
            }
        });
    }

    private void applySavedLanguage() {
        SharedPreferences prefs = getSharedPreferences("settings", MODE_PRIVATE);
        String langCode = prefs.getString("lang", "en");
        Locale locale = new Locale(langCode);
        Locale.setDefault(locale);
        Resources res = getResources();
        Configuration config = res.getConfiguration();
        config.setLocale(locale);
        res.updateConfiguration(config, res.getDisplayMetrics());
    }

    private void setLocale(String langCode) {
        SharedPreferences prefs = getSharedPreferences("settings", MODE_PRIVATE);
        prefs.edit().putString("lang", langCode).apply();
        Intent intent = getIntent();
        finish();
        startActivity(intent);
    }

    // Logging method
    private void mony() {
        Log.d("DebugLab", "App started successfully!");
    }
}
