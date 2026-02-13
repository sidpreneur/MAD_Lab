package com.example.lab31;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import androidx.fragment.app.Fragment;

public class ListFragment extends Fragment {
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_list, container, false);
        ListView listView = view.findViewById(R.id.jjkListView);

        // Data source: JJK Cursed Spirits
        String[] spirits = {"Sukuna", "Mahito", "Jogo", "Hanami", "Dagon", "Kurourushi"};

        // ArrayAdapter binds the data to the list layout
        ArrayAdapter<String> adapter = new ArrayAdapter<>(getContext(), android.R.layout.simple_list_item_1, spirits);
        listView.setAdapter(adapter);

        return view;
    }
}