package com.example.resepku.ui.fragments;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.resepku.R;
import com.example.resepku.data.AppDatabase;
import com.example.resepku.data.History;
import com.example.resepku.network.ApiClient;
import com.example.resepku.network.ApiService;
import com.example.resepku.network.model.Meal;
import com.example.resepku.network.model.MealsResponse;
import com.example.resepku.ui.list.RecipeAdapter;

import java.util.ArrayList;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class RecipesFragment extends Fragment {

    private EditText etSearch;
    private RecyclerView rv;
    private RecipeAdapter adapter;
    private Call<MealsResponse> currentCall;

    @Nullable
    @Override
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View v = inflater.inflate(R.layout.fragment_recipes, container, false);

        etSearch = v.findViewById(R.id.etSearch);
        rv = v.findViewById(R.id.rvRecipes);

        rv.setLayoutManager(new LinearLayoutManager(getContext()));

        // ✅ Adapter (pakai 2 argumen saja: list kosong + context)
        adapter = new RecipeAdapter(new ArrayList<>(), getContext());
        rv.setAdapter(adapter);

        ImageButton btnSearch = v.findViewById(R.id.btnSearch);
        btnSearch.setOnClickListener(x -> {
            String q = etSearch.getText().toString().trim();
            if (!q.isEmpty()) {
                saveHistory(q); // simpan keyword ke DB sekali tiap tombol search ditekan
                search(q);
            }
        });

        return v;
    }

    private void search(String q) {
        if (currentCall != null) currentCall.cancel();

        ApiService api = ApiClient.getService();
        currentCall = api.searchMeals(q);

        currentCall.enqueue(new Callback<MealsResponse>() {
            @Override
            public void onResponse(Call<MealsResponse> call, Response<MealsResponse> resp) {
                if (!isAdded()) return;

                if (resp.isSuccessful() && resp.body() != null && resp.body().meals != null) {
                    adapter.update(resp.body().meals);
                } else {
                    adapter.update(new ArrayList<>()); // kosong kalau tidak ada hasil
                }
            }

            @Override
            public void onFailure(Call<MealsResponse> call, Throwable t) {
                if (call.isCanceled()) return;
                Toast.makeText(getContext(), "Gagal memuat data", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void saveHistory(String keyword) {
        new Thread(() -> {
            History h = new History();
            h.keyword = keyword;
            h.timestamp = System.currentTimeMillis();
            AppDatabase.get(getContext()).historyDao().insert(h);
        }).start();
    }
}
