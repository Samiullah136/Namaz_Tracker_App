package com.example.namaz;

import android.content.Intent;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import android.content.SharedPreferences;
import android.widget.Button;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private TextView dateText;
    private Switch switchFajr, switchDhuhr, switchAsr, switchMaghrib, switchIsha, darkModeSwitch;
    private Button btnAll, btnSave, btnReset, btnHistory;
    private AppDatabase db;
    private String currentDateKey;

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

        // Initialize UI elements
        dateText = findViewById(R.id.dateText);
        switchFajr = findViewById(R.id.switch1);
        switchDhuhr = findViewById(R.id.switch2);
        switchAsr = findViewById(R.id.switch3);
        switchMaghrib = findViewById(R.id.switch4);
        switchIsha = findViewById(R.id.switch5);
        darkModeSwitch = findViewById(R.id.dark_mode_switch);
        
        btnAll = findViewById(R.id.button5);
        btnSave = findViewById(R.id.button6);
        btnReset = findViewById(R.id.button7);
        btnHistory = findViewById(R.id.btnHistory);

        // Initialize Database
        db = AppDatabase.getInstance(this);

        // Setup Date
        setupDate();

        // Load data from Database
        loadPrayerData();

        // Initial Dark Mode state
        SharedPreferences sharedPreferences = getSharedPreferences("Settings", MODE_PRIVATE);
        darkModeSwitch.setChecked(sharedPreferences.getBoolean("DarkMode", false));

        // Setup Listeners
        setupListeners();
    }

    private void setupDate() {
        SimpleDateFormat sdfDisplay = new SimpleDateFormat("EEEE, dd MMMM yyyy", Locale.getDefault());
        SimpleDateFormat sdfKey = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
        Date now = new Date();
        
        currentDateKey = sdfKey.format(now);
        dateText.setText(sdfDisplay.format(now));
    }

    private void loadPrayerData() {
        PrayerRecord record = db.prayerDao().getRecordByDate(currentDateKey);
        if (record != null) {
            switchFajr.setChecked(record.fajr);
            switchDhuhr.setChecked(record.dhuhr);
            switchAsr.setChecked(record.asr);
            switchMaghrib.setChecked(record.maghrib);
            switchIsha.setChecked(record.isha);
        } else {
            // Create new record for today if it doesn't exist
            record = new PrayerRecord(currentDateKey);
            db.prayerDao().insert(record);
        }
    }

    private void setupListeners() {
        // Dark Mode Toggle
        darkModeSwitch.setOnCheckedChangeListener((buttonView, isChecked) -> {
            SharedPreferences sharedPreferences = getSharedPreferences("Settings", MODE_PRIVATE);
            SharedPreferences.Editor editor = sharedPreferences.edit();
            editor.putBoolean("DarkMode", isChecked);
            editor.apply();

            if (isChecked) {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES);
            } else {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);
            }
        });

        // Auto-save when switches change
        Switch.OnCheckedChangeListener listener = (buttonView, isChecked) -> savePrayerData();
        
        switchFajr.setOnCheckedChangeListener(listener);
        switchDhuhr.setOnCheckedChangeListener(listener);
        switchAsr.setOnCheckedChangeListener(listener);
        switchMaghrib.setOnCheckedChangeListener(listener);
        switchIsha.setOnCheckedChangeListener(listener);

        // All Button
        btnAll.setOnClickListener(v -> {
            switchFajr.setChecked(true);
            switchDhuhr.setChecked(true);
            switchAsr.setChecked(true);
            switchMaghrib.setChecked(true);
            switchIsha.setChecked(true);
            Toast.makeText(this, "All Checked", Toast.LENGTH_SHORT).show();
        });

        // Save Button
        btnSave.setOnClickListener(v -> {
            savePrayerData();
            Toast.makeText(this, "Saved Successfully", Toast.LENGTH_SHORT).show();
        });

        // Reset Button
        btnReset.setOnClickListener(v -> {
            switchFajr.setChecked(false);
            switchDhuhr.setChecked(false);
            switchAsr.setChecked(false);
            switchMaghrib.setChecked(false);
            switchIsha.setChecked(false);
            Toast.makeText(this, "Reset Done", Toast.LENGTH_SHORT).show();
        });

        // History Button
        btnHistory.setOnClickListener(v -> {
            Intent intent = new Intent(this, HistoryActivity.class);
            startActivity(intent);
        });
    }

    private void savePrayerData() {
        PrayerRecord record = new PrayerRecord(currentDateKey);
        record.fajr = switchFajr.isChecked();
        record.dhuhr = switchDhuhr.isChecked();
        record.asr = switchAsr.isChecked();
        record.maghrib = switchMaghrib.isChecked();
        record.isha = switchIsha.isChecked();
        
        db.prayerDao().insert(record); // REPLACE strategy will handle the update
    }
}
