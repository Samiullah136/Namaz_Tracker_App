package com.example.namaz;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "prayer_records")
public class PrayerRecord {
    @PrimaryKey
    @NonNull
    public String date; // Format: yyyy-MM-dd

    public boolean fajr;
    public boolean dhuhr;
    public boolean asr;
    public boolean maghrib;
    public boolean isha;

    public PrayerRecord(@NonNull String date) {
        this.date = date;
    }
}
