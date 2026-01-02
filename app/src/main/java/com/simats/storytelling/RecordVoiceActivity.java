package com.simats.storytelling;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.media.MediaRecorder;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import java.io.IOException;

public class RecordVoiceActivity extends AppCompatActivity {

    private static final int REQUEST_RECORD_AUDIO_PERMISSION = 200;

    private LinearLayout recordingContainer, recordingCompleteContainer;
    private ImageView ivMic;
    private TextView tvStatus, tvDuration;
    private Button btnRerecord, btnContinue, btnAiVoice;

    private MediaRecorder mediaRecorder;
    private String fileName = null;
    private boolean isRecording = false;
    private long startTime;
    private Handler handler = new Handler();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_record_voice);

        recordingContainer = findViewById(R.id.recordingContainer);
        recordingCompleteContainer = findViewById(R.id.recordingCompleteContainer);
        ivMic = findViewById(R.id.ivMic);
        tvStatus = findViewById(R.id.tvStatus);
        tvDuration = findViewById(R.id.tvDuration);
        btnRerecord = findViewById(R.id.btnRerecord);
        btnContinue = findViewById(R.id.btnContinue);
        btnAiVoice = findViewById(R.id.btnAiVoice);

        // Set up the file path for the recording
        fileName = getExternalCacheDir().getAbsolutePath();
        fileName += "/audiorecordtest.3gp";

        ivMic.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (isRecording) {
                    stopRecording();
                } else {
                    if (checkPermissions()) {
                        startRecording();
                    }
                }
            }
        });

        btnRerecord.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                recordingCompleteContainer.setVisibility(View.GONE);
                recordingContainer.setVisibility(View.VISIBLE);
                tvStatus.setText("Tap the microphone to start recording");
            }
        });

        btnAiVoice.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(RecordVoiceActivity.this, AiVoiceNarrationActivity.class));
            }
        });

        ImageView ivBack = findViewById(R.id.ivBack);
        ivBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }

    private boolean checkPermissions() {
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.RECORD_AUDIO) != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.RECORD_AUDIO}, REQUEST_RECORD_AUDIO_PERMISSION);
            return false;
        }
        return true;
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == REQUEST_RECORD_AUDIO_PERMISSION) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                startRecording();
            } else {
                Toast.makeText(this, "Permission Denied", Toast.LENGTH_SHORT).show();
            }
        }
    }

    private void startRecording() {
        mediaRecorder = new MediaRecorder();
        mediaRecorder.setAudioSource(MediaRecorder.AudioSource.MIC);
        mediaRecorder.setOutputFormat(MediaRecorder.OutputFormat.THREE_GPP);
        mediaRecorder.setOutputFile(fileName);
        mediaRecorder.setAudioEncoder(MediaRecorder.AudioEncoder.AMR_NB);

        try {
            mediaRecorder.prepare();
        } catch (IOException e) {
            e.printStackTrace();
        }

        mediaRecorder.start();
        startTime = System.currentTimeMillis();
        isRecording = true;
        tvStatus.setText("Recording...");
        ivMic.setBackgroundResource(R.drawable.bg_mic_circle_recording);

        handler.post(new Runnable() {
            @Override
            public void run() {
                if (isRecording) {
                    long estimatedTime = System.currentTimeMillis() - startTime;
                    tvStatus.setText(String.format("Recording... %02d:%02d", (estimatedTime / 1000) / 60, (estimatedTime / 1000) % 60));
                    handler.postDelayed(this, 1000);
                }
            }
        });
    }

    private void stopRecording() {
        mediaRecorder.stop();
        mediaRecorder.release();
        mediaRecorder = null;

        long endTime = System.currentTimeMillis();
        long duration = (endTime - startTime) / 1000;
        tvDuration.setText(String.format("Duration: %02d:%02d", (duration / 60), (duration % 60)));

        isRecording = false;
        recordingContainer.setVisibility(View.GONE);
        recordingCompleteContainer.setVisibility(View.VISIBLE);
        Toast.makeText(this, "Recording Saved", Toast.LENGTH_SHORT).show();
    }
}
