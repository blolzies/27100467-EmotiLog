package com.example.emotilog;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import java.util.ArrayList;

// acts as a data bridge between fragments
public class EmotionViewModel extends ViewModel {
    private final MutableLiveData<ArrayList<EmotionEvent>> events = new MutableLiveData<>(new ArrayList<>());

    public LiveData<ArrayList<EmotionEvent>> getEvents() {
        return events;
    }

    public void addEvent(EmotionEvent event) {
        ArrayList<EmotionEvent> currentEvents = events.getValue();
        if (currentEvents != null) {
            currentEvents.add(event);
            events.setValue(currentEvents);
        }
    }
}