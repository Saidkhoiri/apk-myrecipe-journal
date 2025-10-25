package com.example.resepku.data;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "history")
public class SearchHistory {
    @PrimaryKey(autoGenerate = true)
    public int uid;

    public String query;
    public long timestamp;

    public SearchHistory(String query, long timestamp) {
        this.query = query;
        this.timestamp = timestamp;
    }
}
