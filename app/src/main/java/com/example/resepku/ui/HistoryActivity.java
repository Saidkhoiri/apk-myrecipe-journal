package com.example.resepku.ui;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.resepku.R;
import com.example.resepku.data.AppDatabase;
import com.example.resepku.data.History;
import com.example.resepku.ui.adapters.HistoryAdapter;
import com.google.android.material.appbar.MaterialToolbar; // ⬅️ import ini

import java.util.List;
import java.util.concurrent.Executors;

public class HistoryActivity extends AppCompatActivity {

    private HistoryAdapter adapter;
    private List<History> historyList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_history);

        // 🔹 Setup TopAppBar
        MaterialToolbar topAppBar = findViewById(R.id.topAppBar);
        topAppBar.setNavigationOnClickListener(v -> onBackPressed());

        RecyclerView rvHistory = findViewById(R.id.rvHistory);
        rvHistory.setLayoutManager(new LinearLayoutManager(this));

        adapter = new HistoryAdapter(null, history -> {
            // hapus dari database
            Executors.newSingleThreadExecutor().execute(() -> {
                AppDatabase.get(this).historyDao().delete(history);

                // update UI
                runOnUiThread(() -> {
                    historyList.remove(history);
                    adapter.setData(historyList);
                });
            });
        });

        rvHistory.setAdapter(adapter);

        loadHistory();
    }

    private void loadHistory() {
        Executors.newSingleThreadExecutor().execute(() -> {
            historyList = AppDatabase.get(this).historyDao().getAll();

            runOnUiThread(() -> {
                adapter.setData(historyList);
            });
        });
    }
}
