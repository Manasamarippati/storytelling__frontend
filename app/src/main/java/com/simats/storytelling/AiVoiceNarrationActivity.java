package com.simats.storytelling;

import android.content.Intent;
import android.os.Bundle;
import android.speech.tts.TextToSpeech;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Locale;

public class AiVoiceNarrationActivity extends AppCompatActivity implements View.OnClickListener, TextToSpeech.OnInitListener, AdapterView.OnItemSelectedListener {

    private LinearLayout voiceEmma, voiceJames, voiceLily;
    private ImageView dotEmma, dotJames, dotLily;
    private TextView textEmma, textJames, textLily;
    private EditText etPreviewText;
    private Spinner spinnerLanguage;

    private TextToSpeech tts;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ai_voice_narration);

        voiceEmma = findViewById(R.id.voiceEmma);
        voiceJames = findViewById(R.id.voiceJames);
        voiceLily = findViewById(R.id.voiceLily);

        dotEmma = findViewById(R.id.dotEmma);
        dotJames = findViewById(R.id.dotJames);
        dotLily = findViewById(R.id.dotLily);

        textEmma = findViewById(R.id.textEmma);
        textJames = findViewById(R.id.textJames);
        textLily = findViewById(R.id.textLily);

        etPreviewText = findViewById(R.id.etPreviewText);
        spinnerLanguage = findViewById(R.id.spinnerLanguage);

        voiceEmma.setOnClickListener(this);
        voiceJames.setOnClickListener(this);
        voiceLily.setOnClickListener(this);

        findViewById(R.id.playEmma).setOnClickListener(this);
        findViewById(R.id.playJames).setOnClickListener(this);
        findViewById(R.id.playLily).setOnClickListener(this);

        ImageView ivBack = findViewById(R.id.ivBack);
        ivBack.setOnClickListener(this);

        Button btnApply = findViewById(R.id.btnApply);
        btnApply.setOnClickListener(this);

        // Initialize TextToSpeech engine
        tts = new TextToSpeech(this, this);

        // Populate the spinner
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(this,
                R.array.languages, android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerLanguage.setAdapter(adapter);
        spinnerLanguage.setOnItemSelectedListener(this);
    }

    @Override
    public void onClick(View v) {
        if (v.getId() == R.id.ivBack) {
            finish();
        } else if (v.getId() == R.id.btnApply) {
            startActivity(new Intent(this, CombineStoryVoiceActivity.class));
        } else if (v.getId() == R.id.voiceEmma) {
            selectVoice(voiceEmma, dotEmma, textEmma);
        } else if (v.getId() == R.id.voiceJames) {
            selectVoice(voiceJames, dotJames, textJames);
        } else if (v.getId() == R.id.voiceLily) {
            selectVoice(voiceLily, dotLily, textLily);
        } else if (v.getId() == R.id.playEmma) {
            speak(1.2f); // Higher pitch for female
        } else if (v.getId() == R.id.playJames) {
            speak(0.8f); // Lower pitch for male
        } else if (v.getId() == R.id.playLily) {
            speak(1.5f); // Higher pitch for child
        }
    }

    private void selectVoice(LinearLayout selectedLayout, ImageView selectedDot, TextView selectedText) {
        // Reset all voices to unselected state
        voiceEmma.setBackgroundResource(R.drawable.bg_voice_item_unselected);
        dotEmma.setVisibility(View.INVISIBLE);
        textEmma.setTextColor(getColor(R.color.black));

        voiceJames.setBackgroundResource(R.drawable.bg_voice_item_unselected);
        dotJames.setVisibility(View.INVISIBLE);
        textJames.setTextColor(getColor(R.color.black));

        voiceLily.setBackgroundResource(R.drawable.bg_voice_item_unselected);
        dotLily.setVisibility(View.INVISIBLE);
        textLily.setTextColor(getColor(R.color.black));

        // Set the selected voice
        selectedLayout.setBackgroundResource(R.drawable.bg_voice_item_selected);
        selectedDot.setVisibility(View.VISIBLE);
        selectedText.setTextColor(getColor(R.color.purple));
    }

    @Override
    public void onInit(int status) {
        if (status == TextToSpeech.SUCCESS) {
            int result = tts.setLanguage(Locale.US);
            if (result == TextToSpeech.LANG_MISSING_DATA || result == TextToSpeech.LANG_NOT_SUPPORTED) {
                // Language not supported
            }
        } else {
            // Initialization failed
        }
    }

    private void speak(float pitch) {
        String text = etPreviewText.getText().toString();
        tts.setPitch(pitch);
        tts.speak(text, TextToSpeech.QUEUE_FLUSH, null, null);
    }

    @Override
    protected void onDestroy() {
        if (tts != null) {
            tts.stop();
            tts.shutdown();
        }
        super.onDestroy();
    }

    @Override
    public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
        String language = parent.getItemAtPosition(position).toString();
        Locale locale = Locale.US;
        if (language.equals("Hindi")) {
            locale = new Locale("hi", "IN");
        } else if (language.equals("Telugu")) {
            locale = new Locale("te", "IN");
        }
        tts.setLanguage(locale);
    }

    @Override
    public void onNothingSelected(AdapterView<?> parent) {

    }
}
