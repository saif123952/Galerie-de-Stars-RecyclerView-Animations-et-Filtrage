package com.example.lab7.ui;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import com.example.lab7.R;

public class IntroActivity extends AppCompatActivity {

    private ImageView appLogo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_intro);

        appLogo = findViewById(R.id.img_app_logo);

        // Custom visual effects
        appLogo.animate().rotationBy(720f).setDuration(2500);
        appLogo.animate().scaleX(0.7f).scaleY(0.7f).setDuration(2000);
        appLogo.animate().translationY(500f).setDuration(1500);
        appLogo.animate().alpha(0.2f).setDuration(4000);

        // Delay before transitioning to the next screen
        new Handler().postDelayed(() -> {
            startActivity(new Intent(IntroActivity.this, DashboardActivity.class));
            finish();
            overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
        }, 4500);
    }
}
