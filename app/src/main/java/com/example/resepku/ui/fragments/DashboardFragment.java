package com.example.resepku.ui.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.resepku.R;
import com.example.resepku.data.AppDatabase;
import com.example.resepku.data.History;
import com.example.resepku.data.HistoryDao;
import com.example.resepku.data.FavoriteMeal;
import com.example.resepku.data.FavoriteDao;
import com.example.resepku.network.ApiClient;
import com.example.resepku.network.ApiService;
import com.example.resepku.network.model.Meal;
import com.example.resepku.network.model.MealsResponse;
import com.example.resepku.ui.list.RecipeAdapter;
import com.google.android.material.chip.ChipGroup;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class DashboardFragment extends Fragment {

    RecyclerView rvLatest;
    RecipeAdapter adapter;

    // cards
    private TextView tvTotalValue, tvTotalSub, tvWaktuValue, tvWaktuSub, tvRatingValue, tvRatingSub;
    private ImageView imgTotal, imgWaktu, imgRating;

    private AppDatabase db;
    private HistoryDao historyDao;
    private FavoriteDao favoriteDao;

    @Nullable
    @Override
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View root = inflater.inflate(R.layout.fragment_dashboard, container, false);

        // init db
        db = AppDatabase.get(requireContext());
        historyDao = db.historyDao();
        favoriteDao = db.favoriteDao();

        // setup recycler
        rvLatest = root.findViewById(R.id.rvLatest);
        rvLatest.setLayoutManager(new LinearLayoutManager(getContext()));
        adapter = new RecipeAdapter(new ArrayList<>(), getContext());
        rvLatest.setAdapter(adapter);

        // setup cards
        setupCards(root);

        // setup chip group filter
        setupChips(root);

        // load default resep (ayam)
        loadRecipes("chicken");

        // load statistik lokal
        loadLocalStats();

        return root;
    }

    private void setupCards(View root) {
        // total resep
        View cardTotal = root.findViewById(R.id.cardTotalResep);
        TextView tvTotalTitle = cardTotal.findViewById(R.id.tvTitle);
        tvTotalValue = cardTotal.findViewById(R.id.tvValue);
        tvTotalSub = cardTotal.findViewById(R.id.tvSub);
        imgTotal = cardTotal.findViewById(R.id.imgIcon);

        tvTotalTitle.setText("Kamu sudah lihat resep:");
        tvTotalValue.setText("0 📚");
        tvTotalSub.setText("memuat...");
        imgTotal.setImageResource(R.drawable.ic_trending_up);

        // rata-rata waktu
        View cardWaktu = root.findViewById(R.id.cardRataWaktu);
        TextView tvWaktuTitle = cardWaktu.findViewById(R.id.tvTitle);
        tvWaktuValue = cardWaktu.findViewById(R.id.tvValue);
        tvWaktuSub = cardWaktu.findViewById(R.id.tvSub);
        imgWaktu = cardWaktu.findViewById(R.id.imgIcon);

        tvWaktuTitle.setText("Waktu rata-rata membaca resep:");
        tvWaktuValue.setText("- ⏱️");
        tvWaktuSub.setText("memuat...");
        imgWaktu.setImageResource(R.drawable.ic_timer);

        // rating rata-rata
        View cardRating = root.findViewById(R.id.cardRating);
        TextView tvRatingTitle = cardRating.findViewById(R.id.tvTitle);
        tvRatingValue = cardRating.findViewById(R.id.tvValue);
        tvRatingSub = cardRating.findViewById(R.id.tvSub);
        imgRating = cardRating.findViewById(R.id.imgIcon);

        tvRatingTitle.setText("Resep favorit kamu:");
        tvRatingValue.setText("- ❤️");
        tvRatingSub.setText("memuat...");
        imgRating.setImageResource(R.drawable.ic_star);
    }

    private void setupChips(View root) {
        ChipGroup chipGroup = root.findViewById(R.id.chipGroup);

        chipGroup.setOnCheckedStateChangeListener((group, checkedIds) -> {
            if (checkedIds.isEmpty()) return;

            int id = checkedIds.get(0);
            String keyword = "chicken"; // default

            if (id == R.id.chipAll) keyword = "chicken";
            else if (id == R.id.chipPasta) keyword = "pasta";
            else if (id == R.id.chipAyam) keyword = "chicken";
            else if (id == R.id.chipDaging) keyword = "beef";
            else if (id == R.id.chipSeafood) keyword = "seafood";

            loadRecipes(keyword);
        });
    }

    private void loadRecipes(String keyword) {
        ApiService api = ApiClient.getService();
        api.searchMeals(keyword).enqueue(new Callback<MealsResponse>() {
            @Override
            public void onResponse(Call<MealsResponse> call, Response<MealsResponse> resp) {
                if (resp.isSuccessful() && resp.body() != null && resp.body().meals != null) {
                    List<Meal> meals = resp.body().meals;
                    adapter.update(meals);
                } else {
                    Toast.makeText(getContext(), "Gagal memuat data", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<MealsResponse> call, Throwable t) {
                Toast.makeText(getContext(), "Error: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void loadLocalStats() {
        // total resep dilihat
        new Thread(() -> {
            List<History> histories = historyDao.getAllNow();
            requireActivity().runOnUiThread(() -> {
                if (!histories.isEmpty()) {
                    tvTotalValue.setText(histories.size() + " resep 📚");
                    tvTotalSub.setText("pernah kamu buka");
                } else {
                    tvTotalValue.setText("0 📚");
                    tvTotalSub.setText("belum ada riwayat");
                }
            });
        }).start();

        // rata-rata waktu masak dari history
        new Thread(() -> {
            List<History> histories = historyDao.getAllNow();
            if (!histories.isEmpty()) {
                int totalWaktu = 0;
                for (History h : histories) {
                    totalWaktu += h.getDuration();
                }
                int rataWaktu = totalWaktu / histories.size();

                requireActivity().runOnUiThread(() -> {
                    tvWaktuValue.setText(rataWaktu + " menit ⏱️");
                    tvWaktuSub.setText("rata-rata dari " + histories.size() + " resep");
                });
            } else {
                requireActivity().runOnUiThread(() -> {
                    tvWaktuValue.setText("- ⏱️");
                    tvWaktuSub.setText("belum ada data");
                });
            }
        }).start();

        new Thread(() -> {
            String topCategory = db.favoriteDao().getMostFavoriteCategoryNow();
            requireActivity().runOnUiThread(() -> {
                if (topCategory != null) {
                    tvRatingValue.setText(topCategory + " ❤️");
                    tvRatingSub.setText("kategori favorit terbanyak");
                } else {
                    tvRatingValue.setText("- ❤️");
                    tvRatingSub.setText("belum ada favorit");
                }
            });
        }).start();
    }
}
