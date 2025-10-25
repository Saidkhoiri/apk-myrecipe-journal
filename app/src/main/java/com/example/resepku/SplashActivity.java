package com.example.resepku;

import android.animation.ObjectAnimator;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.resepku.ui.auth.LoginActivity;

public class SplashActivity extends AppCompatActivity {

    private ProgressBar progressBar;
    private TextView loadingText;
    private static final int SPLASH_DURATION = 3000; // 3 detik
    private Handler handler = new Handler();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        progressBar = findViewById(R.id.progressBar);
        loadingText = findViewById(R.id.loadingText);

        // ==== ANIMASI PROGRESS ====
        ObjectAnimator progressAnim = ObjectAnimator.ofInt(progressBar, "progress", 0, 100);
        progressAnim.setDuration(SPLASH_DURATION);
        progressAnim.start();

        // ==== TEKS MEMUAT BERKEDIP ====
        AlphaAnimation blinkAnim = new AlphaAnimation(0.3f, 1.0f);
        blinkAnim.setDuration(800);
        blinkAnim.setRepeatMode(Animation.REVERSE);
        blinkAnim.setRepeatCount(Animation.INFINITE);
        loadingText.startAnimation(blinkAnim);

        // ==== ANIMASI BINTANG (kedip-kedip) ====
        int[] starIds = {R.id.star1, R.id.star2, R.id.star3, R.id.star4};
        for (int id : starIds) {
            ImageView star = findViewById(id);
            if (star != null) {
                AlphaAnimation starAnim = new AlphaAnimation(0.2f, 1.0f);
                starAnim.setDuration(1200);
                starAnim.setRepeatMode(Animation.REVERSE);
                starAnim.setRepeatCount(Animation.INFINITE);
                star.startAnimation(starAnim);
            }
        }

        // ==== PINDAH ACTIVITY SETELAH 3 DETIK ====
        handler.postDelayed(() -> {
            Intent intent = new Intent(SplashActivity.this, LoginActivity.class);
            startActivity(intent);
            finish();
        }, SPLASH_DURATION);
    }
}
