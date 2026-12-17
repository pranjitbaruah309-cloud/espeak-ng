package com.reecedunn.espeak.preference;

import android.content.Context;
import android.os.Build;
import android.preference.Preference;
import android.speech.tts.TextToSpeech;
import android.util.AttributeSet;

import com.reecedunn.espeak.R;

import java.util.Locale;

public class TestAssamesePreference extends Preference {

    private TextToSpeech mTts;
    private boolean mIsReady = false;

    public TestAssamesePreference(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
    }

    public TestAssamesePreference(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    public TestAssamesePreference(Context context) {
        super(context);
    }

    @Override
    protected void onClick() {
        super.onClick();
        if (mTts != null && mIsReady) {
            speakSample();
        } else {
            if (mTts != null) {
                mTts.shutdown();
            }
            final Context appContext = getContext().getApplicationContext();
            mTts = new TextToSpeech(appContext, new TextToSpeech.OnInitListener() {
                @Override
                public void onInit(int status) {
                    if (status == TextToSpeech.SUCCESS) {
                        mIsReady = true;
                        speakSample();
                    }
                }
            }, appContext.getPackageName());
        }
    }

    @SuppressWarnings("deprecation")
    private void speakSample() {
        if (mTts == null) return;
        mTts.setLanguage(new Locale("as", "IN"));
        String sampleText = getContext().getString(R.string.test_assamese_sample);
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            mTts.speak(sampleText, TextToSpeech.QUEUE_FLUSH, null, "test_assamese");
        } else {
            mTts.speak(sampleText, TextToSpeech.QUEUE_FLUSH, null);
        }
    }
}
