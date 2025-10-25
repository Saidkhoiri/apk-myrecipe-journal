package com.example.resepku.ui.fragments;

import android.os.Bundle;
import android.view.*;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.resepku.R;
import com.example.resepku.data.AppDatabase;
import com.example.resepku.data.FavoriteMeal;
import com.example.resepku.ui.list.FavoriteAdapter;
import java.util.List;

public class FavoritesFragment extends Fragment {
    RecyclerView rv;
    TextView tvSectionCount; // 🔹 tambah ini

    @Nullable
    @Override
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View v = inflater.inflate(R.layout.fragment_favorites, container, false);
        rv = v.findViewById(R.id.rvFav);
        rv.setLayoutManager(new LinearLayoutManager(getContext()));

        tvSectionCount = v.findViewById(R.id.tvSectionCount); // 🔹 ambil referensi TextView

        refresh();
        return v;
    }

    @Override
    public void onResume() {
        super.onResume();
        refresh();
    }

    void refresh(){
        List<FavoriteMeal> data = AppDatabase.get(getContext()).favoriteDao().getAll();
        rv.setAdapter(new FavoriteAdapter(data, getContext(), () -> refresh()));

        // 🔹 update jumlah resep favorit
        if (tvSectionCount != null) {
            tvSectionCount.setText(data.size() + " resep");
        }
    }
}
