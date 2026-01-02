package com.simats.storytelling;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.bottomnavigation.BottomNavigationView;

import java.util.ArrayList;

public class CommunityGalleryActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_community_gallery);

        RecyclerView rvCommunityStories = findViewById(R.id.rvCommunityStories);
        rvCommunityStories.setLayoutManager(new LinearLayoutManager(this));

        ArrayList<CommunityStory> storyList = new ArrayList<>();
        storyList.add(new CommunityStory(getString(R.string.story_space_explorer), getString(R.string.author_emma_k), 24, 5, R.drawable.space_explorer_thumbnail));
        storyList.add(new CommunityStory(getString(R.string.story_magical_forest), getString(R.string.author_michael_t), 18, 3, R.drawable.magical_forest_thumbnail));
        storyList.add(new CommunityStory(getString(R.string.story_ocean_adventure), getString(R.string.author_sophia_l), 42, 7, R.drawable.ocean_adventure_thumbnail));

        CommunityStoryAdapter adapter = new CommunityStoryAdapter(this, storyList);
        rvCommunityStories.setAdapter(adapter);

        BottomNavigationView bottomNavigationView = findViewById(R.id.bottom_navigation);
        bottomNavigationView.setSelectedItemId(R.id.navigation_voice_stories);
        bottomNavigationView.setOnNavigationItemSelectedListener(item -> {
            int itemId = item.getItemId();
            if (itemId == R.id.navigation_home) {
                startActivity(new Intent(this, StorySketchVoiceActivity.class));
                return true;
            } else if (itemId == R.id.navigation_my_sketches) {
                startActivity(new Intent(this, MyLibraryActivity.class));
                return true;
            } else if (itemId == R.id.navigation_voice_stories) {
                // Already on Voice Stories
                return true;
            } else if (itemId == R.id.navigation_settings) {
                startActivity(new Intent(this, SettingsActivity.class));
                return true;
            }
            return false;
        });
    }
}
