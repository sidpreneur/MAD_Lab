package com.example.lab31;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentPagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.tabs.TabLayout;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        TabLayout tabLayout = findViewById(R.id.tabLayout);
        ViewPager viewPager = findViewById(R.id.viewPager);

        viewPager.setAdapter(new FragmentPagerAdapter(getSupportFragmentManager()) {
            @Override
            public Fragment getItem(int position) {
                switch (position) {
                    case 0: return new ListFragment(); // ListView Tab
                    case 1: return new GridFragment(); // GridView Tab
                    default: return new TableFragment(); // TableLayout Tab
                }
            }

            @Override
            public int getCount() { return 3; }

            @Override
            public CharSequence getPageTitle(int position) {
                String[] titles = {"Spirits", "Sorcerers", "Domains"};
                return titles[position];
            }
        });

        tabLayout.setupWithViewPager(viewPager);
    }
}