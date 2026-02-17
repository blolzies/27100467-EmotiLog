package com.example.emotilog;

import java.util.Date;
import java.text.SimpleDateFormat;
import java.util.Locale;

public class EmotionEvent {
    private String emotion;
    private Date timestamp;

    public EmotionEvent(String emotion) {
        this.emotion = emotion;
        this.timestamp = new Date();
    }

    public String getEmotion() { return emotion; }

    public String getFormattedTimestamp() {
        SimpleDateFormat sdf = new SimpleDateFormat("MMM dd, HH:mm:ss", Locale.getDefault());
        return sdf.format(timestamp);
    }
}