package com.example.resepku.data;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;

@Dao
public interface HistoryDao {

    // ambil riwayat terbaru (20 data terakhir)
    @Query("SELECT * FROM history ORDER BY timestamp DESC LIMIT 20")
    List<History> getAll();

    // versi langsung (Now) -> biar sinkron sama DashboardFragment
    @Query("SELECT * FROM history ORDER BY timestamp DESC LIMIT 20")
    List<History> getAllNow();

    @Insert
    void insert(History history);

    @Delete
    void delete(History history);

    @Query("DELETE FROM history")
    void clearAll();

    @Query("SELECT COUNT(*) FROM history")
    LiveData<Integer> getHistoryCount();
}

