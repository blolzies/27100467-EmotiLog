package com.example.emotilog;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

public class LogFragment extends Fragment {
    private EmotionViewModel viewModel;
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_log, container, false);

        viewModel = new ViewModelProvider(requireActivity()).get(EmotionViewModel.class);
        view.findViewById(R.id.btn_happy).setOnClickListener(v -> logEmotion("Happy"));
        view.findViewById(R.id.btn_sad).setOnClickListener(v -> logEmotion("Sad"));
        view.findViewById(R.id.btn_angry).setOnClickListener(v -> logEmotion("Angry"));
        view.findViewById(R.id.btn_annoyed).setOnClickListener(v -> logEmotion("Annoyed"));

        return view;
    }

    private void logEmotion(String name) {

        Toast.makeText(getContext(), "Logged " + name, Toast.LENGTH_SHORT).show();
    }
}
