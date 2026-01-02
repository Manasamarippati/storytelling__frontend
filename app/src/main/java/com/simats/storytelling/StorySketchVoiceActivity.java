package com.simats.storytelling;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.bottomnavigation.BottomNavigationView;

public class StorySketchVoiceActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_story_sketch_voice);

        Button btnCreateStory = findViewById(R.id.btnCreateStory);
        btnCreateStory.setOnClickListener(v -> {
            startActivity(new Intent(StorySketchVoiceActivity.this, CreateStoryActivity.class));
        });

        BottomNavigationView bottomNavigationView = findViewById(R.id.bottom_navigation);
        bottomNavigationView.setSelectedItemId(R.id.navigation_home);
        bottomNavigationView.setOnNavigationItemSelectedListener(item -> {
            int itemId = item.getItemId();
            if (itemId == R.id.navigation_home) {
                // Already on Home, do nothing
                return true;
            } else if (itemId == R.id.navigation_my_sketches) {
                startActivity(new Intent(this, MyLibraryActivity.class));
                return true;
            } else if (itemId == R.id.navigation_voice_stories) {
                startActivity(new Intent(this, CommunityGalleryActivity.class));
                return true;
            } else if (itemId == R.id.navigation_settings) {
                startActivity(new Intent(this, SettingsActivity.class));
                return true;
            }
            return false;
        });
    }
}
