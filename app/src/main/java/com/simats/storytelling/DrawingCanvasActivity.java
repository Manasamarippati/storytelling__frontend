package com.simats.storytelling;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

public class DrawingCanvasActivity extends AppCompatActivity implements View.OnClickListener {

    private static final int STORAGE_PERMISSION_CODE = 101;
    private DrawingView drawingView;
    private ImageView toolPencil, toolEraser;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_drawing_canvas);

        drawingView = findViewById(R.id.drawingView);
        toolPencil = findViewById(R.id.toolPencil);
        toolEraser = findViewById(R.id.toolEraser);

        ImageView ivBack = findViewById(R.id.ivBack);
        ivBack.setOnClickListener(this);

        Button btnAddVoiceLater = findViewById(R.id.btnAddVoiceLater);
        btnAddVoiceLater.setOnClickListener(this);

        findViewById(R.id.btnGenerateStory).setOnClickListener(this);
        findViewById(R.id.colorBlack).setOnClickListener(this);
        findViewById(R.id.colorRed).setOnClickListener(this);
        findViewById(R.id.colorGreen).setOnClickListener(this);
        findViewById(R.id.colorYellow).setOnClickListener(this);
        findViewById(R.id.colorPurple).setOnClickListener(this);
        findViewById(R.id.colorPink).setOnClickListener(this);

        toolPencil.setOnClickListener(this);
        toolEraser.setOnClickListener(this);
        findViewById(R.id.toolUndo).setOnClickListener(this);
        findViewById(R.id.toolRedo).setOnClickListener(this);
        findViewById(R.id.toolBrush).setOnClickListener(this);

        // Set the initial tool to pencil
        drawingView.setStrokeWidth(10f);
        updateToolSelection(toolPencil);
    }

    @Override
    public void onClick(View v) {
        if (v.getId() == R.id.ivBack) {
            finish();
        } else if (v.getId() == R.id.btnAddVoiceLater) {
            startActivity(new Intent(this, RecordVoiceActivity.class));
        } else if (v.getId() == R.id.btnGenerateStory) {
            saveAndProceed();
        } else if (v.getId() == R.id.colorBlack) {
            drawingView.setColor(Color.BLACK);
            updateToolSelection(toolPencil);
        } else if (v.getId() == R.id.colorRed) {
            drawingView.setColor(getColor(R.color.draw_red));
            updateToolSelection(toolPencil);
        } else if (v.getId() == R.id.colorGreen) {
            drawingView.setColor(getColor(R.color.draw_green));
            updateToolSelection(toolPencil);
        } else if (v.getId() == R.id.colorYellow) {
            drawingView.setColor(getColor(R.color.draw_yellow));
            updateToolSelection(toolPencil);
        } else if (v.getId() == R.id.colorPurple) {
            drawingView.setColor(getColor(R.color.draw_purple));
            updateToolSelection(toolPencil);
        } else if (v.getId() == R.id.colorPink) {
            drawingView.setColor(getColor(R.color.draw_pink));
        } else if (v.getId() == R.id.toolPencil) {
            drawingView.setColor(Color.BLACK);
            drawingView.setStrokeWidth(10f);
            updateToolSelection(toolPencil);
        } else if (v.getId() == R.id.toolEraser) {
            drawingView.setColor(Color.WHITE);
            drawingView.setStrokeWidth(30f);
            updateToolSelection(toolEraser);
        } else if (v.getId() == R.id.toolUndo) {
            drawingView.undo();
        } else if (v.getId() == R.id.toolRedo) {
            drawingView.redo();
        } else if (v.getId() == R.id.toolBrush) {
            showBrushSizeDialog();
        }
    }

    private void saveAndProceed() {
        String imagePath = drawingView.saveDrawing();
        if (imagePath != null) {
            Intent intent = new Intent(this, CreatingStoryActivity.class);
            intent.putExtra("imagePath", imagePath);
            startActivity(intent);
        } else {
            Toast.makeText(this, "Could not save drawing.", Toast.LENGTH_SHORT).show();
        }
    }

    private void showBrushSizeDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        LayoutInflater inflater = getLayoutInflater();
        View dialogView = inflater.inflate(R.layout.dialog_brush_size, null);
        builder.setView(dialogView);

        SeekBar seekBar = dialogView.findViewById(R.id.seekBarBrushSize);
        seekBar.setProgress((int) drawingView.getStrokeWidth());

        seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                drawingView.setStrokeWidth(progress);
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) { }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) { }
        });

        builder.setPositiveButton("OK", (dialog, which) -> dialog.dismiss());
        AlertDialog dialog = builder.create();
        dialog.show();
    }

    private void updateToolSelection(View selectedTool) {
        toolPencil.setBackgroundResource(0);
        toolEraser.setBackgroundResource(0);
        selectedTool.setBackgroundResource(R.drawable.bg_pencil_selected);
    }
}
