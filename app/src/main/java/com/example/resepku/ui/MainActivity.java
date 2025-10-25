package com.example.resepku.ui;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.example.resepku.R;
import com.example.resepku.ui.fragments.*;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class MainActivity extends AppCompatActivity {
    BottomNavigationView bottomNav;

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_main);

        bottomNav = findViewById(R.id.bottomNav);
        bottomNav.setOnItemSelectedListener(item -> {
            int id = item.getItemId();
            if (id == R.id.nav_home) {
                load(new DashboardFragment());
                return true;
            } else if (id == R.id.nav_recipes) {
                load(new RecipesFragment());
                return true;
            } else if (id == R.id.nav_favorite) {
                load(new FavoritesFragment());
                return true;
            } else if (id == R.id.nav_profile) {
                load(new ProfileFragment());
                return true;
            }
            return false;
        });

        bottomNav.setSelectedItemId(R.id.nav_home);
    }

    private void load(androidx.fragment.app.Fragment f){
        getSupportFragmentManager().beginTransaction()
                .replace(R.id.container, f).commit();
    }
}
