package com.example.studyhubproject.fragment;

import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RatingBar;
import android.widget.Toast;

import com.example.studyhubproject.Dashboard;
import com.example.studyhubproject.R;
import com.google.android.material.button.MaterialButton;

public class feedback extends Fragment {

    RatingBar ratingBar;
    ImageView imageView;
    MaterialButton materialButton;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        // Inflate the layout for this fragment
        View view= inflater.inflate(R.layout.fragment_feedback, container, false);

        ratingBar=view.findViewById(R.id.rate1);
        materialButton=view.findViewById(R.id.no_button);
        imageView=view.findViewById(R.id.arrow);

        materialButton.setOnClickListener(v -> {
            float rating = ratingBar.getRating();

            if (rating == 0.0f)
            {
                Toast.makeText(getActivity(), "Please, give a rating before submitting.", Toast.LENGTH_SHORT).show();
            }
            else if(getActivity() instanceof Dashboard)
            {
                ((Dashboard) getActivity()).loadFragment(new home());

                Toast.makeText(getActivity(), "Thank you for your feedback!", Toast.LENGTH_SHORT).show();
            }

        });

        imageView.setOnClickListener(v -> {
            if (getActivity() instanceof Dashboard) {
                ((Dashboard) getActivity()).loadFragment(new home());
            }
        });

        return view;

    }

}

