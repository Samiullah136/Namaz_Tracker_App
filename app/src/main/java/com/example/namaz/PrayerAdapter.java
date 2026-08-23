package com.example.namaz;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class PrayerAdapter extends RecyclerView.Adapter<PrayerAdapter.ViewHolder> {

    private List<PrayerRecord> records;

    public PrayerAdapter(List<PrayerRecord> records) {
        this.records = records;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_prayer_record, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        PrayerRecord record = records.get(position);
        holder.textDate.setText(record.date);
        
        setupStatus(holder.chipFajr, record.fajr);
        setupStatus(holder.chipDhuhr, record.dhuhr);
        setupStatus(holder.chipAsr, record.asr);
        setupStatus(holder.chipMaghrib, record.maghrib);
        setupStatus(holder.chipIsha, record.isha);
    }

    private void setupStatus(TextView textView, boolean completed) {
        if (completed) {
            textView.setTextColor(Color.WHITE);
            textView.setBackgroundColor(Color.parseColor("#4CAF50")); // Green
            textView.setAlpha(1.0f);
        } else {
            textView.setTextColor(Color.GRAY);
            textView.setBackgroundColor(Color.parseColor("#EEEEEE")); // Light Gray
            textView.setAlpha(0.5f);
        }
    }

    @Override
    public int getItemCount() {
        return records.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView textDate, chipFajr, chipDhuhr, chipAsr, chipMaghrib, chipIsha;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            textDate = itemView.findViewById(R.id.textDate);
            chipFajr = itemView.findViewById(R.id.chipFajr);
            chipDhuhr = itemView.findViewById(R.id.chipDhuhr);
            chipAsr = itemView.findViewById(R.id.chipAsr);
            chipMaghrib = itemView.findViewById(R.id.chipMaghrib);
            chipIsha = itemView.findViewById(R.id.chipIsha);
        }
    }
}
