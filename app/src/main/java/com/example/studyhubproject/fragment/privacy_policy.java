package com.example.studyhubproject.fragment;

import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import com.example.studyhubproject.Dashboard;
import com.example.studyhubproject.R;


public class privacy_policy extends Fragment {

    ImageView imageView;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_privacy_policy, container, false);

        imageView = view.findViewById(R.id.back_arrow);

        imageView.setOnClickListener(v -> {
            if (getActivity() instanceof Dashboard) {
                ((Dashboard) getActivity()).loadFragment(new home());
            }
        });

        return view;

    }

}
