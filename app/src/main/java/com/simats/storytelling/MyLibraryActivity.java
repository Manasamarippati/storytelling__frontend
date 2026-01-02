package com.simats.storytelling;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.GridView;
import android.widget.Spinner;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.bottomnavigation.BottomNavigationView;

import java.util.ArrayList;

public class MyLibraryActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_my_library);

        GridView gvStories = findViewById(R.id.gvStories);
        Spinner spinnerSort = findViewById(R.id.spinnerSort);

        ArrayList<Story> storyList = new ArrayList<>();
        storyList.add(new Story(getString(R.string.dragon_adventure), getString(R.string.dragon_adventure_date), getString(R.string.dragon_adventure_duration), R.drawable.dragon_adventure));
        storyList.add(new Story(getString(R.string.space_journey), getString(R.string.space_journey_date), getString(R.string.space_journey_duration), R.drawable.space_journey));
        storyList.add(new Story(getString(R.string.underwater_world), getString(R.string.underwater_world_date), getString(R.string.underwater_world_duration), R.drawable.underwater_world));
        storyList.add(new Story(getString(R.string.forest_friends), getString(R.string.forest_friends_date), getString(R.string.forest_friends_duration), R.drawable.forest_friends));

        StoryAdapter adapter = new StoryAdapter(this, storyList);
        gvStories.setAdapter(adapter);

        ArrayAdapter<CharSequence> sortAdapter = ArrayAdapter.createFromResource(this,
                R.array.story_filters, android.R.layout.simple_spinner_item);
        sortAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerSort.setAdapter(sortAdapter);

        BottomNavigationView bottomNavigationView = findViewById(R.id.bottom_navigation);
        bottomNavigationView.setSelectedItemId(R.id.navigation_my_sketches);
        bottomNavigationView.setOnNavigationItemSelectedListener(item -> {
            int itemId = item.getItemId();
            if (itemId == R.id.navigation_home) {
                startActivity(new Intent(this, StorySketchVoiceActivity.class));
                return true;
            } else if (itemId == R.id.navigation_my_sketches) {
                // Already on My Sketches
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
