package com.example.collegefinder;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.widget.ViewPager2;

import java.util.ArrayList;

public class CollegeActivity extends AppCompatActivity {

    private ArrayList<College> collegelist;
    private ListView listView;
    private ViewPager2 viewPager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.collegelistview);

        listView = findViewById(R.id.Clistview);
        viewPager = findViewById(R.id.viewPager);

        // Sample college list
        collegelist = new ArrayList<>();
        collegelist.add(new College("Capitol", 3.0, 1000));
        collegelist.add(new College("University of Maryland", 3.5, 1100));
        collegelist.add(new College("University of Chicago", 3.2, 1200));
        collegelist.add(new College("University of Illinois", 2.8, 1050));
        collegelist.add(new College("University of Florida", 3.3, 1100));
        collegelist.add(new College("University of Miami", 3.1, 900));

        // Set up ListView with college names
        ArrayAdapter<College> adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, collegelist);
        listView.setAdapter(adapter);

        // Set up the onItemClickListener for the ListView
        listView.setOnItemClickListener((parent, view, position, id) -> {
            // Hide ListView and show ViewPager
            listView.setVisibility(View.GONE);
            viewPager.setVisibility(View.VISIBLE);

            // Create a fragment for each college and add to ViewPager
            ArrayList<Fragment> fragments = new ArrayList<>();
            for (College college : collegelist) {
                fragments.add(new CollegeDetailFragment(college));
            }

            // Set up ViewPager with an adapter
            CollegePagerAdapter pagerAdapter = new CollegePagerAdapter(this, fragments);
            viewPager.setAdapter(pagerAdapter);
        });
    }
}
