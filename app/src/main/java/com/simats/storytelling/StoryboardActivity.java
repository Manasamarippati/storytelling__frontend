package com.simats.storytelling;

import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class StoryboardActivity extends AppCompatActivity {

    private ImageView ivStoryboardImage;
    private TextView tvStoryText;
    private LinearLayout endOfStoryMenu;

    private ArrayList<Integer> sceneImages;
    private ArrayList<String> sceneTexts;
    private ArrayList<Integer> sceneAudio;
    private int currentScene = 0;
    private MediaPlayer mediaPlayer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_storyboard);

        ivStoryboardImage = findViewById(R.id.ivStoryboardImage);
        tvStoryText = findViewById(R.id.tvStoryText);
        endOfStoryMenu = findViewById(R.id.endOfStoryMenu);

        Button btnReplay = findViewById(R.id.btnReplay);
        Button btnHome = findViewById(R.id.btnHome);
        Button btnNewDrawing = findViewById(R.id.btnNewDrawing);

        // Get data from intent
        sceneImages = getIntent().getIntegerArrayListExtra("scene_images");
        sceneTexts = getIntent().getStringArrayListExtra("scene_texts");
        sceneAudio = getIntent().getIntegerArrayListExtra("scene_audio");

        btnReplay.setOnClickListener(v -> {
            endOfStoryMenu.setVisibility(View.GONE);
            tvStoryText.setVisibility(View.VISIBLE);
            currentScene = 0;
            playScene(currentScene);
        });

        btnHome.setOnClickListener(v -> {
            startActivity(new Intent(this, MyLibraryActivity.class));
            finish();
        });

        btnNewDrawing.setOnClickListener(v -> {
            startActivity(new Intent(this, DrawingCanvasActivity.class));
            finish();
        });

        // Start the storyboard
        playScene(currentScene);
    }

    private void playScene(int sceneIndex) {
        if (sceneImages == null || sceneIndex >= sceneImages.size()) {
            // Story is over, show the menu
            tvStoryText.setVisibility(View.GONE);
            endOfStoryMenu.setVisibility(View.VISIBLE);
            return;
        }

        // Update UI for the current scene
        ivStoryboardImage.setImageResource(sceneImages.get(sceneIndex));
        tvStoryText.setText(sceneTexts.get(sceneIndex));

        // Release the previous media player if it exists
        if (mediaPlayer != null) {
            mediaPlayer.release();
        }

        // Create and start a new media player for the current scene's audio
        mediaPlayer = MediaPlayer.create(this, sceneAudio.get(sceneIndex));

        if (mediaPlayer != null) {
            mediaPlayer.setOnCompletionListener(mp -> {
                currentScene++;
                playScene(currentScene);
            });
            mediaPlayer.start();
        } else {
            new android.os.Handler(android.os.Looper.getMainLooper()).postDelayed(() -> {
                currentScene++;
                playScene(currentScene);
            }, 3000); // 3-second delay per scene without audio
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (mediaPlayer != null) {
            mediaPlayer.release();
            mediaPlayer = null;
        }
    }
}
