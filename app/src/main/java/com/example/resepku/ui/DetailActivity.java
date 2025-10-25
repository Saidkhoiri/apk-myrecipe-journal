package com.example.resepku.ui;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.*;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import com.bumptech.glide.Glide;
import com.example.resepku.R;
import com.example.resepku.data.AppDatabase;
import com.example.resepku.data.FavoriteMeal;
import com.example.resepku.network.ApiClient;
import com.example.resepku.network.ApiService;
import com.example.resepku.network.model.Meal;
import com.example.resepku.network.model.MealsResponse;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class DetailActivity extends AppCompatActivity {

    ImageView imgHeader;
    TextView tvTitle, tvMeta, tvInstructions;
    LinearLayout layIngredients;
    Button btnFav;

    Meal current;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        imgHeader = findViewById(R.id.imgHeader);
        tvTitle = findViewById(R.id.tvTitle);
        tvMeta = findViewById(R.id.tvMeta);
        tvInstructions = findViewById(R.id.tvInstructions);
        layIngredients = findViewById(R.id.layIngredients);
        btnFav = findViewById(R.id.btnFav);

        String id = getIntent().getStringExtra("meal_id");
        if (id == null) { finish(); return; }

        loadDetail(id);

        btnFav.setOnClickListener(v -> {
            if (current == null) return;
            FavoriteMeal ex = AppDatabase.get(this).favoriteDao().findById(current.idMeal);
            if (ex == null){
                AppDatabase.get(this).favoriteDao().insert(new FavoriteMeal(
                        current.idMeal, current.strMeal, current.strMealThumb, current.strCategory));
                Toast.makeText(this, "Disimpan ke Favorit", Toast.LENGTH_SHORT).show();
            } else {
                AppDatabase.get(this).favoriteDao().delete(ex);
                Toast.makeText(this, "Dihapus dari Favorit", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void loadDetail(String id){
        ApiService api = ApiClient.getService();
        api.lookupMeal(id).enqueue(new Callback<MealsResponse>() {
            @Override public void onResponse(Call<MealsResponse> call, Response<MealsResponse> resp) {
                if (!resp.isSuccessful() || resp.body()==null || resp.body().meals==null || resp.body().meals.isEmpty()){
                    Toast.makeText(DetailActivity.this, "Gagal memuat detail", Toast.LENGTH_SHORT).show();
                    return;
                }
                current = resp.body().meals.get(0);
                bind(current);
            }
            @Override public void onFailure(Call<MealsResponse> call, Throwable t) {
                Toast.makeText(DetailActivity.this, "Gagal konek ke server", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void bind(Meal m){
        Glide.with(this).load(m.strMealThumb).into(imgHeader);
        tvTitle.setText(m.strMeal);
        String meta = (m.strCategory==null?"":m.strCategory) +
                (!TextUtils.isEmpty(m.strArea) ? " • " + m.strArea : "");
        tvMeta.setText(meta);

        // Bahan + takaran
        layIngredients.removeAllViews();
        for (String row : buildIngredients(m)) {
            TextView tv = new TextView(this);
            tv.setText("• " + row);
            tv.setTextColor(getResources().getColor(R.color.text_body));
            tv.setPadding(0, 6, 0, 6);
            layIngredients.addView(tv);
        }

        // Langkah (TheMealDB pakai newline \r\n)
        tvInstructions.setText(m.strInstructions == null ? "-" : m.strInstructions.trim());
    }

    private List<String> buildIngredients(Meal m){
        ArrayList<String> list = new ArrayList<>();
        String[] ing = {
                m.strIngredient1,m.strIngredient2,m.strIngredient3,m.strIngredient4,m.strIngredient5,
                m.strIngredient6,m.strIngredient7,m.strIngredient8,m.strIngredient9,m.strIngredient10,
                m.strIngredient11,m.strIngredient12,m.strIngredient13,m.strIngredient14,m.strIngredient15,
                m.strIngredient16,m.strIngredient17,m.strIngredient18,m.strIngredient19,m.strIngredient20
        };
        String[] mea = {
                m.strMeasure1,m.strMeasure2,m.strMeasure3,m.strMeasure4,m.strMeasure5,
                m.strMeasure6,m.strMeasure7,m.strMeasure8,m.strMeasure9,m.strMeasure10,
                m.strMeasure11,m.strMeasure12,m.strMeasure13,m.strMeasure14,m.strMeasure15,
                m.strMeasure16,m.strMeasure17,m.strMeasure18,m.strMeasure19,m.strMeasure20
        };
        for (int i=0;i<ing.length;i++){
            String a = safe(ing[i]);
            String b = safe(mea[i]);
            if (!a.isEmpty()){
                list.add((b.isEmpty()? "": b + " ") + a);
            }
        }
        return list;
    }

    private String safe(String s){
        if (s == null) return "";
        s = s.trim();
        return (s.equals("") || s.equalsIgnoreCase("null")) ? "" : s;
    }
}
