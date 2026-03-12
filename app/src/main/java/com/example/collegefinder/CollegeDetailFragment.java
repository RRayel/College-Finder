package com.example.collegefinder;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

public class CollegeDetailFragment extends Fragment {

    private College college;

    public CollegeDetailFragment(College college) {
        this.college = college;
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View rootView = inflater.inflate(R.layout.item_view_pager, container, false);

        TextView schoolName = rootView.findViewById(R.id.textView3);
        TextView description = rootView.findViewById(R.id.textView4);
        Button applyButton = rootView.findViewById(R.id.appyButton);

        schoolName.setText(college.getName());
        description.setText(college.getDescription());  // Assuming you add description field to College class

        applyButton.setOnClickListener(v -> {
            // Handle apply button click
            // For example, start a new activity or navigate somewhere
        });

        return rootView;
    }
}
