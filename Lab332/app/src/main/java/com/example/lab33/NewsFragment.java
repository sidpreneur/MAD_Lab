package com.example.lab33;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import androidx.fragment.app.Fragment;

public class NewsFragment extends Fragment {
    private String category;

    public NewsFragment(String category) {
        this.category = category;
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_news, container, false);
        ListView listView = view.findViewById(R.id.newsListView);

        String[] headlines;

        // Data Management: Selecting JJK content
        if (category.equals("Top Stories")) {
            headlines = new String[]{
                    "BREAKING: Satoru Gojo Released from the Prison Realm!",
                    "Sukuna Takes Control of Megumi Fushiguro – Jujutsu High in Chaos",
                    "The Culling Game Begins: New Players Entering the Barriers",
                    "Shibuya Incident Aftermath: Total Curse Casualties Reach Record High"
            };
        } else if (category.equals("Sports")) {
            headlines = new String[]{
                    "Kyoto Sister-School Goodwill Event: Baseball Rematch Announced",
                    "Aoi Todo Dominates in National Idol Appreciation Standings",
                    "Yuji Itadori Breaks Personal Record for Cursed Energy Output",
                    "Panda Wins Heavyweight Division in Kyoto Open"
            };
        } else {
            headlines = new String[]{
                    "Nanami’s Guide to the Best Bakeries in Tokyo",
                    "Nobara Kugisaki’s Top Shopping Spots in Ginza",
                    "Review: 'The Worm' - A Cursed Spirit Documentary",
                    "Mei Mei Breaks Records for Highest Pay-Per-View Exorcism"
            };
        }

        // Adapter binding data to the UI
        ArrayAdapter<String> adapter = new ArrayAdapter<>(getContext(),
                android.R.layout.simple_list_item_1, headlines);
        listView.setAdapter(adapter);

        return view;
    }
}