package com.example.studyhubproject.fragment;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Spinner;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.studyhubproject.R;
import com.google.android.material.materialswitch.MaterialSwitch;

public class SettingsFragment extends Fragment {

    private Spinner languageSpinner, fontSizeSpinner;
    private MaterialSwitch darkModeSwitch, notificationSwitch;

    private SharedPreferences sharedPreferences;
    private static final String PREF_NAME = "SettingsPrefs";

    private static final String KEY_LANGUAGE = "language";
    private static final String KEY_FONT_SIZE = "font_size";
    private static final String KEY_DARK_MODE = "dark_mode";
    private static final String KEY_NOTIFICATIONS = "notifications";

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_settings, container, false);

        // Initialize Views
        languageSpinner = view.findViewById(R.id.language_spinner);
        fontSizeSpinner = view.findViewById(R.id.font_size_spinner);
        darkModeSwitch = view.findViewById(R.id.theme_switch);
        notificationSwitch = view.findViewById(R.id.notifications_switch);



        // Setup SharedPreferences
        getContext();
        sharedPreferences = requireContext().getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);

        setupSpinners();
        loadPreferences();

        // Save Spinner Selections
        languageSpinner.setOnItemSelectedListener(new SimpleItemSelectedListener(position -> {
            savePreference(KEY_LANGUAGE, position);
        }));

        fontSizeSpinner.setOnItemSelectedListener(new SimpleItemSelectedListener(position -> {
            savePreference(KEY_FONT_SIZE, position);
        }));

        // Save Switch Changes
        darkModeSwitch.setOnCheckedChangeListener((buttonView, isChecked) -> {
            savePreference(KEY_DARK_MODE, isChecked);
        });

        notificationSwitch.setOnCheckedChangeListener((buttonView, isChecked) -> {
            savePreference(KEY_NOTIFICATIONS, isChecked);
        });

        return view;
    }

    private void setupSpinners() {
        String[] languages = {"English", "Marathi", "Hindi"};
        String[] fontSizes = {"Small", "Medium", "Large"};

        ArrayAdapter<String> langAdapter = new ArrayAdapter<>(requireContext(),
                android.R.layout.simple_spinner_item, languages);
        langAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        languageSpinner.setAdapter(langAdapter);

        ArrayAdapter<String> fontAdapter = new ArrayAdapter<>(requireContext(),
                android.R.layout.simple_spinner_item, fontSizes);
        fontAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        fontSizeSpinner.setAdapter(fontAdapter);
    }

    private void loadPreferences() {
        int langPosition = sharedPreferences.getInt(KEY_LANGUAGE, 0);
        int fontPosition = sharedPreferences.getInt(KEY_FONT_SIZE, 1); // Medium default

        boolean isDarkMode = sharedPreferences.getBoolean(KEY_DARK_MODE, false);
        boolean isNotifications = sharedPreferences.getBoolean(KEY_NOTIFICATIONS, true);

        languageSpinner.setSelection(langPosition);
        fontSizeSpinner.setSelection(fontPosition);
        darkModeSwitch.setChecked(isDarkMode);
        notificationSwitch.setChecked(isNotifications);
    }

    private void savePreference(String key, int value) {
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putInt(key, value);
        editor.apply();
    }

    private void savePreference(String key, boolean value) {
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putBoolean(key, value);
        editor.apply();
    }
}

// ... your existing SettingsFragment code

// <-- This is the end of SettingsFragment class

// Now paste this below it
class SimpleItemSelectedListener implements AdapterView.OnItemSelectedListener {

    public interface OnItemSelectedCallback {
        void onItemSelected(int position);
    }

    private final OnItemSelectedCallback callback;

    public SimpleItemSelectedListener(OnItemSelectedCallback callback) {
        this.callback = callback;
    }

    @Override
    public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
        callback.onItemSelected(position);
    }

    @Override
    public void onNothingSelected(AdapterView<?> parent) {}
}

