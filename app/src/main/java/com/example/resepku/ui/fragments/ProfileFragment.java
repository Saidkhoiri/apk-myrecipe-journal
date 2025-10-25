package com.example.resepku.ui.fragments;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.resepku.R;
import com.example.resepku.data.AppDatabase;
import com.example.resepku.ui.EditProfileActivity;
import com.example.resepku.ui.HistoryActivity;
import com.example.resepku.ui.fragments.FavoritesFragment;
import com.example.resepku.ui.auth.LoginActivity;
import com.example.resepku.util.SessionManager;

public class ProfileFragment extends Fragment {

    private TextView tvFavoriteCount, tvHistoryCount;

    @Nullable
    @Override
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View v = inflater.inflate(R.layout.fragment_profile, container, false);

        SessionManager s = new SessionManager(getContext());

        // tampilkan username & email
        ((TextView) v.findViewById(R.id.tvName)).setText(s.getName());
        ((TextView) v.findViewById(R.id.tvEmail)).setText(s.getEmail());

        tvFavoriteCount = v.findViewById(R.id.tvFavoriteCount);
        tvHistoryCount = v.findViewById(R.id.tvHistoryCount);

        // observe jumlah favorite dari Room
        AppDatabase db = AppDatabase.get(getContext());
        db.favoriteDao().getFavoriteCount().observe(getViewLifecycleOwner(), count -> {
            tvFavoriteCount.setText(String.valueOf(count));
        });

        // observe jumlah history dari Room
        db.historyDao().getHistoryCount().observe(getViewLifecycleOwner(), count -> {
            tvHistoryCount.setText(String.valueOf(count));
        });

        // kalau diklik -> buka FavoriteActivity
        tvFavoriteCount.setOnClickListener(x -> {
            Intent i = new Intent(getActivity(), FavoritesFragment.class);
            startActivity(i);
        });

        // kalau diklik -> buka HistoryActivity
        tvHistoryCount.setOnClickListener(x -> {
            Intent i = new Intent(getActivity(), HistoryActivity.class);
            startActivity(i);
        });

        // tombol edit profil
        Button btnEditProfile = v.findViewById(R.id.btnEditProfile);
        btnEditProfile.setOnClickListener(x -> {
            Intent i = new Intent(getActivity(), EditProfileActivity.class);
            startActivity(i);
        });

        // tombol logout
        Button btnLogout = v.findViewById(R.id.btnLogout);
        btnLogout.setOnClickListener(x -> {
            // hapus session
            s.logout();
            // hapus semua data favorit & history
            AppDatabase database = AppDatabase.get(getContext());
            database.favoriteDao().clearAll();
            database.historyDao().clearAll();

            startActivity(new Intent(getActivity(), LoginActivity.class));
            if (getActivity() != null) {
                getActivity().finish();
            }
        });

        return v;
    }
}
