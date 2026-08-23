package com.example.namaz;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;

@Dao
public interface PrayerDao {
    @Query("SELECT * FROM prayer_records WHERE date = :date LIMIT 1")
    PrayerRecord getRecordByDate(String date);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insert(PrayerRecord record);

    @Update
    void update(PrayerRecord record);

    @Query("SELECT * FROM prayer_records ORDER BY date DESC")
    java.util.List<PrayerRecord> getAllRecords();
}
