package com.simats.storytelling;

import android.animation.ObjectAnimator;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.bumptech.glide.Glide;

import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;

public class CreatingStoryActivity extends AppCompatActivity {

    private static final String TAG = "CreatingStoryActivity";
    private TextView tvStatus;
    private ProgressBar progressBar;
    private ImageView ivUserDrawing;
    private final Handler handler = new Handler(Looper.getMainLooper());
    private final String[] statuses = {
            "Analyzing your sketch...",
            "Generating scenes...",
            "Adding a moral to the story...",
            "Rendering final video...",
            "Done!"
    };
    private int statusIndex = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_creating_story);

        tvStatus = findViewById(R.id.tvStatus);
        progressBar = findViewById(R.id.progressBar);
        ivUserDrawing = findViewById(R.id.ivUserDrawing);

        // Get the image path from the intent
        String imagePath = getIntent().getStringExtra("imagePath");
        if (imagePath != null) {
            Log.d(TAG, "Received image for processing: " + imagePath);
            Glide.with(this)
                    .load(new File(imagePath))
                    .into(ivUserDrawing);
        } else {
            Log.e(TAG, "Error: No image path received.");
            // Optionally, handle this error case, e.g., show a toast and finish
        }

        // Animate the progress bar
        ObjectAnimator progressAnimator = ObjectAnimator.ofInt(progressBar, "progress", 0, 100);
        progressAnimator.setDuration(4000); // 4 seconds total
        progressAnimator.start();

        // Start updating the status text
        updateStatus();

        // Navigate to the storyboard activity after the animation is done
        handler.postDelayed(() -> {
            ArrayList<Integer> sceneImages = new ArrayList<>(Arrays.asList(
                    R.drawable.storyboard_scene_1,
                    R.drawable.storyboard_scene_2,
                    R.drawable.storyboard_scene_3
            ));

            ArrayList<String> sceneTexts = new ArrayList<>(Arrays.asList(
                    getString(R.string.storyboard_scene_1),
                    getString(R.string.storyboard_scene_2),
                    getString(R.string.storyboard_scene_3)
            ));

            ArrayList<Integer> sceneAudio = new ArrayList<>(Arrays.asList(
                    R.raw.storyboard_scene_1_audio,
                    R.raw.storyboard_scene_2_audio,
                    R.raw.storyboard_scene_3_audio
            ));

            Intent intent = new Intent(CreatingStoryActivity.this, StoryboardActivity.class);
            intent.putIntegerArrayListExtra("scene_images", sceneImages);
            intent.putStringArrayListExtra("scene_texts", sceneTexts);
            intent.putIntegerArrayListExtra("scene_audio", sceneAudio);
            startActivity(intent);
            finish();
        }, 4500); // A bit longer than the animation
    }

    private void updateStatus() {
        if (statusIndex < statuses.length) {
            tvStatus.setText(statuses[statusIndex]);
            statusIndex++;
            handler.postDelayed(this::updateStatus, 1000); // Update every second
        }
    }
}
