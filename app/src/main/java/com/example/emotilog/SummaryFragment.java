package com.example.emotilog;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

//Purpose: Calculates and displays emotion frequencies. Uses a HashMap for O(n) efficiency when counting logs.
public class SummaryFragment extends Fragment {
    private EmotionViewModel viewModel;
    private ArrayList<String> summaryList = new ArrayList<>();
    private ArrayAdapter<String> adapter;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_history, container, false); // Reuse history layout
        ListView listView = view.findViewById(R.id.history_list);

        adapter = new ArrayAdapter<>(getContext(), android.R.layout.simple_list_item_1, summaryList);
        listView.setAdapter(adapter);

        viewModel = new ViewModelProvider(requireActivity()).get(EmotionViewModel.class);

        viewModel.getEvents().observe(getViewLifecycleOwner(), events -> {
            calculateFrequencies(events);
        });

        return view;
    }

    private void calculateFrequencies(ArrayList<EmotionEvent> events) {
        HashMap<String, Integer> counts = new HashMap<>();

        // Count how many times each emotion appears
        for (EmotionEvent event : events) {
            String emotion = event.getEmotion();
            counts.put(emotion, counts.getOrDefault(emotion, 0) + 1);
        }
        summaryList.clear();
        for (Map.Entry<String, Integer> entry : counts.entrySet()) {
            summaryList.add(entry.getKey() + ": " + entry.getValue() + " times");
        }
        adapter.notifyDataSetChanged();
    }
}