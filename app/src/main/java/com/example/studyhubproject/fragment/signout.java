package com.example.studyhubproject.fragment;

import android.content.Intent;
import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.studyhubproject.Dashboard;
import com.example.studyhubproject.R;
import com.example.studyhubproject.login;
import com.google.android.material.button.MaterialButton;


public class signout extends Fragment {

  //  MaterialButton yes, no;


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_signout, container, false);

//        yes=view.findViewById(R.id.yes_button);
//        yes.setOnClickListener(v -> {
//            Intent intent = new Intent(getActivity(), login.class);
//            startActivity(intent);
//        });
//
//        return view;

    }

}