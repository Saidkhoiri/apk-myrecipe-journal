package com.example.resepku.ui.list;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.resepku.R;
import com.example.resepku.data.AppDatabase;
import com.example.resepku.data.FavoriteMeal;
import com.example.resepku.network.model.Meal;
import com.example.resepku.ui.DetailActivity;

import java.util.List;
import java.util.concurrent.Executors;

public class RecipeAdapter extends RecyclerView.Adapter<RecipeAdapter.VH> {

    private List<Meal> data;
    private final Context ctx;

    public RecipeAdapter(List<Meal> data, Context ctx) {
        this.data = data;
        this.ctx = ctx;
    }

    public void update(List<Meal> newData) {
        this.data = newData;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_recipe, parent, false);
        return new VH(v);
    }

    @Override
    public void onBindViewHolder(@NonNull VH holder, int position) {
        Meal m = data.get(position);

        holder.tvTitle.setText(m.strMeal);
        holder.tvCategory.setText(m.strCategory + (m.strArea != null ? " • " + m.strArea : ""));

        Glide.with(ctx)
                .load(m.strMealThumb)
                .into(holder.img);

        // ⭐ Favorit toggle
        holder.btnFav.setOnClickListener(v -> Executors.newSingleThreadExecutor().execute(() -> {
            FavoriteMeal existing = AppDatabase.get(ctx).favoriteDao().findById(m.idMeal);
            if (existing == null) {
                AppDatabase.get(ctx).favoriteDao().insert(
                        new FavoriteMeal(m.idMeal, m.strMeal, m.strMealThumb, m.strCategory)
                );
                showToast("Ditambahkan ke Favorit");
            } else {
                AppDatabase.get(ctx).favoriteDao().delete(existing);
                showToast("Dihapus dari Favorit");
            }
        }));

        // 🔗 Klik ke Detail
        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(ctx, DetailActivity.class);
            intent.putExtra("meal_id", m.idMeal);
            ctx.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return data == null ? 0 : data.size();
    }

    static class VH extends RecyclerView.ViewHolder {
        ImageView img;
        TextView tvTitle, tvCategory;
        ImageButton btnFav;

        VH(View v) {
            super(v);
            img = v.findViewById(R.id.imgThumb);
            tvTitle = v.findViewById(R.id.tvTitle);
            tvCategory = v.findViewById(R.id.tvCategory);
            btnFav = v.findViewById(R.id.btnFav);
        }
    }

    // ✅ supaya Toast bisa dipanggil dari background thread
    private void showToast(String msg) {
        android.os.Handler mainHandler = new android.os.Handler(ctx.getMainLooper());
        mainHandler.post(() -> Toast.makeText(ctx, msg, Toast.LENGTH_SHORT).show());
    }
}
