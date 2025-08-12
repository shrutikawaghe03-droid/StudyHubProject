package com.example.studyhubproject.fragment;

import android.os.Bundle;

import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.Toast;

import com.google.android.material.button.MaterialButton;
import com.example.studyhubproject.Dashboard;
import com.example.studyhubproject.R;
import com.google.android.material.textfield.TextInputEditText;

import java.util.Objects;


public class contactus extends Fragment {

    MaterialButton button;
    TextInputEditText name, email, message;

    ImageView imageView;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment

        View view= inflater.inflate(R.layout.fragment_contactus, container, false);

        button = view.findViewById(R.id.contact_button);
        imageView = view.findViewById(R.id.back_img);
        name =view.findViewById(R.id.name_input);
        email =view.findViewById(R.id.email_input);
        message =view.findViewById(R.id.message_input);

        button.setOnClickListener(v -> {

            String name= Objects.requireNonNull(this.name.getText()).toString().trim();
            String email= Objects.requireNonNull(this.email.getText()).toString().trim();
            String message= Objects.requireNonNull(this.message.getText()).toString().trim();

            if(name.isEmpty() || email.isEmpty() || message.isEmpty())
            {
                Toast.makeText(requireContext(), "All fields are required !!",Toast.LENGTH_SHORT).show();
            }
            else if (!email.endsWith("@gmail.com"))
            {
                Toast.makeText(requireContext(), "Email should follow standard format !!",Toast.LENGTH_SHORT).show();
            }

            else if (getActivity() instanceof Dashboard) {
                ((Dashboard) getActivity()).loadFragment(new home());
                Toast.makeText(requireContext(), "Thank you for contacting us !!",Toast.LENGTH_SHORT).show();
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

