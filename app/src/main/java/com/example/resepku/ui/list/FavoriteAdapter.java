package com.example.resepku.ui.list;

import android.content.Context;
import android.view.*;
import android.widget.*;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.example.resepku.R;
import com.example.resepku.data.AppDatabase;
import com.example.resepku.data.FavoriteMeal;
import java.util.List;

public class FavoriteAdapter extends RecyclerView.Adapter<FavoriteAdapter.VH> {
    public interface OnChanged { void changed(); }

    private final List<FavoriteMeal> data;
    private final Context ctx;
    private final OnChanged cb;

    public FavoriteAdapter(List<FavoriteMeal> d, Context c, OnChanged cb){
        this.data=d; this.ctx=c; this.cb=cb;
    }

    @Override public VH onCreateViewHolder(ViewGroup p, int vType){
        View v = LayoutInflater.from(p.getContext()).inflate(R.layout.item_recipe, p, false);
        return new VH(v);
    }

    @Override
    public void onBindViewHolder(VH h, int i){
        FavoriteMeal m = data.get(i); // ⬅️ ambil data dulu

        h.itemView.setOnClickListener(v -> {
            android.content.Intent i2 = new android.content.Intent(
                    v.getContext(),
                    com.example.resepku.ui.DetailActivity.class
            );
            i2.putExtra("meal_id", m.getIdMeal());
            v.getContext().startActivity(i2);
        });

        h.title.setText(m.getTitle());
        h.cat.setText(m.getCategory());
        Glide.with(ctx).load(m.getThumbUrl()).into(h.img);

        h.btnFav.setOnClickListener(v -> {
            AppDatabase.get(ctx).favoriteDao().delete(m);
            Toast.makeText(ctx, "Dihapus dari Favorit", Toast.LENGTH_SHORT).show();
            cb.changed();
        });
        h.itemView.setOnClickListener(v -> {
            android.content.Intent i2 = new android.content.Intent(v.getContext(), com.example.resepku.ui.DetailActivity.class);
            i2.putExtra("meal_id", m.getIdMeal());
            v.getContext().startActivity(i2);
        });

    }

    @Override public int getItemCount(){ return data==null?0:data.size(); }

    static class VH extends RecyclerView.ViewHolder {
        ImageView img; TextView title, cat; ImageButton btnFav;
        VH(View v){
            super(v);
            img = v.findViewById(R.id.imgThumb);
            title = v.findViewById(R.id.tvTitle);
            cat = v.findViewById(R.id.tvCategory);
            btnFav = v.findViewById(R.id.btnFav);
        }
    }
}
