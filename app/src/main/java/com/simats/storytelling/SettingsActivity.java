package com.simats.storytelling;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.bottomnavigation.BottomNavigationView;

public class SettingsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);

        BottomNavigationView bottomNavigationView = findViewById(R.id.bottom_navigation);
        bottomNavigationView.setSelectedItemId(R.id.navigation_settings);

        bottomNavigationView.setOnNavigationItemSelectedListener(item -> {
            int itemId = item.getItemId();
            if (itemId == R.id.navigation_home) {
                startActivity(new Intent(this, StorySketchVoiceActivity.class));
                return true;
            } else if (itemId == R.id.navigation_my_sketches) {
                startActivity(new Intent(this, MyLibraryActivity.class));
                return true;
            } else if (itemId == R.id.navigation_voice_stories) {
                startActivity(new Intent(this, CommunityGalleryActivity.class));
                return true;
            } else if (itemId == R.id.navigation_settings) {
                // Already on Settings, do nothing
                return true;
            }
            return false;
        });
    }
}
