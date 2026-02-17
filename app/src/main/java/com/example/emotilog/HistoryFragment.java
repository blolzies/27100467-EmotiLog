package com.example.emotilog;
//list of all recorded emotion events and connects to emtionviewmodel
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import java.util.ArrayList;

public class HistoryFragment extends Fragment {
    private EmotionViewModel viewModel;
    private ArrayAdapter<String> adapter;
    private ArrayList<String> displayList = new ArrayList<>();

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_history, container, false);
        ListView listView = view.findViewById(R.id.history_list);
        adapter = new ArrayAdapter<>(getContext(), android.R.layout.simple_list_item_1, displayList);
        listView.setAdapter(adapter);
        viewModel = new ViewModelProvider(requireActivity()).get(EmotionViewModel.class);
        viewModel.getEvents().observe(getViewLifecycleOwner(), events -> {
            displayList.clear();
            for (EmotionEvent e : events) {
                displayList.add(e.getEmotion() + " - " + e.getFormattedTimestamp());
            }
            adapter.notifyDataSetChanged();
        });

        return view;
    }
}
