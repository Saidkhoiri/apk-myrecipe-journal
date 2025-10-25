package com.example.resepku.data;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "history")
public class History {
    @PrimaryKey(autoGenerate = true)
    public int id;

    @ColumnInfo(name = "keyword")
    public String keyword;

    @ColumnInfo(name = "timestamp")
    public long timestamp;

    @ColumnInfo(name = "duration")
    public int duration;

    // Constructor
    public History(String keyword, long timestamp, int duration) {
        this.keyword = keyword;
        this.timestamp = timestamp;
        this.duration = duration;
    }

    // Getter & Setter (opsional, kalau mau akses lebih aman)
    public int getId() { return id; }
    public String getKeyword() { return keyword; }
    public long getTimestamp() { return timestamp; }
    public int getDuration() { return duration; }

    public void setKeyword(String keyword) { this.keyword = keyword; }
    public void setTimestamp(long timestamp) { this.timestamp = timestamp; }
    public void setDuration(int duration) { this.duration = duration; }
    // Tambahkan constructor kosong untuk Room
    public History() {}

}
