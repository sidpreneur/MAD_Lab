package com.example.lab33;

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

        TabLayout tabLayout = findViewById(R.id.newsTabLayout);
        ViewPager viewPager = findViewById(R.id.newsViewPager);

        // ViewPager navigation using FragmentPagerAdapter
        viewPager.setAdapter(new FragmentPagerAdapter(getSupportFragmentManager()) {
            @Override
            public Fragment getItem(int position) {
                switch (position) {
                    case 0: return new NewsFragment("Top Stories");
                    case 1: return new NewsFragment("Sports");
                    default: return new NewsFragment("Entertainment");
                }
            }

            @Override
            public int getCount() { return 3; }

            @Override
            public CharSequence getPageTitle(int position) {
                String[] titles = {"Top Stories", "Sports", "Entertainment"};
                return titles[position];
            }
        });

        // Link TabLayout with ViewPager
        tabLayout.setupWithViewPager(viewPager);
    }
}