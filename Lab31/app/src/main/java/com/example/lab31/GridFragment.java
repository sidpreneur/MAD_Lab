package com.example.lab31;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.GridView;
import androidx.fragment.app.Fragment;

public class GridFragment extends Fragment {
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_grid, container, false);
        GridView gridView = view.findViewById(R.id.jjkGridView);

        // Data source: JJK Sorcerers
        String[] sorcerers = {"Gojo", "Yuji", "Megumi", "Nobara", "Maki", "Inumaki", "Panda", "Nanami"};

        ArrayAdapter<String> adapter = new ArrayAdapter<>(getContext(), android.R.layout.simple_list_item_1, sorcerers);
        gridView.setAdapter(adapter);

        return view;
    }
}