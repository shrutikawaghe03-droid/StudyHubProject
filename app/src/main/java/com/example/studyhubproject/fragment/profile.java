package com.example.studyhubproject.fragment;

import android.Manifest;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.widget.Toolbar;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;

import com.example.studyhubproject.Dashboard;
import com.example.studyhubproject.R;
import com.example.studyhubproject.edit_profile;

import java.util.Objects;

public class profile extends Fragment {

    private ImageView profileImageView;

    // Modern replacements for startActivityForResult
    private ActivityResultLauncher<Intent> cameraLauncher;
    private ActivityResultLauncher<Intent> galleryLauncher;
    private ActivityResultLauncher<String> requestCameraPermissionLauncher;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Handle camera result
        cameraLauncher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                result -> {
                    if (result.getResultCode() == Activity.RESULT_OK && result.getData() != null) {
                        Bitmap photo = (Bitmap) Objects.requireNonNull(result.getData().getExtras()).get("data");
                        profileImageView.setImageBitmap(photo);
                    }
                }
        );

        // Handle gallery result
        galleryLauncher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                result -> {
                    if (result.getResultCode() == Activity.RESULT_OK && result.getData() != null) {
                        Uri selectedImage = result.getData().getData();
                        profileImageView.setImageURI(selectedImage);
                    }
                }
        );

        // Handle camera permission result
        requestCameraPermissionLauncher = registerForActivityResult(
                new ActivityResultContracts.RequestPermission(),
                isGranted -> {
                    if (isGranted) {
                        Intent cameraIntent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
                        cameraLauncher.launch(cameraIntent);
                    } else {
                        Toast.makeText(getContext(), "Camera permission denied", Toast.LENGTH_SHORT).show();
                    }
                }
        );
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_profile, container, false);

        ImageView backArrow = view.findViewById(R.id.back_arrow);
        LinearLayout editProfileLayout = view.findViewById(R.id.edit_profile);
        TextView addPhotoText = view.findViewById(R.id.add);
        profileImageView = view.findViewById(R.id.profile_image);

        backArrow.setOnClickListener(v -> {
            if (getActivity() instanceof Dashboard) {
                ((Dashboard) getActivity()).loadFragment(new home());
            }
        });

        editProfileLayout.setOnClickListener(v -> {
            if (getActivity() instanceof Dashboard) {
                Intent intent = new Intent(getActivity(), edit_profile.class);
                startActivity(intent);
            }
        });

        addPhotoText.setOnClickListener(v -> showImagePickerDialog());

        return view;
    }

    private void showImagePickerDialog() {
        new AlertDialog.Builder(getContext())
                .setTitle("Choose option")
                .setItems(new CharSequence[]{"Camera", "Gallery", "Remove Profile Photo"}, (dialog, which) -> {
                    switch (which) {
                        case 0: // Camera
                            if (ContextCompat.checkSelfPermission(requireContext(), Manifest.permission.CAMERA)
                                    != PackageManager.PERMISSION_GRANTED) {
                                requestCameraPermissionLauncher.launch(Manifest.permission.CAMERA);
                            } else {
                                Intent cameraIntent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
                                cameraLauncher.launch(cameraIntent);
                            }
                            break;

                        case 1: // Gallery
                            Intent galleryIntent = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
                            galleryLauncher.launch(galleryIntent);
                            break;

                        case 2: // Remove photo
                            profileImageView.setImageResource(R.drawable.default1);
                            Toast.makeText(getContext(), "Profile photo removed", Toast.LENGTH_SHORT).show();
                            break;
                    }
                })
                .show();
    }

    @Override
    public void onResume() {
        super.onResume();
        if (getActivity() != null) {
            Toolbar toolbar = getActivity().findViewById(R.id.toolbar);
            if (toolbar != null) {
                toolbar.setVisibility(View.GONE);
            }
        }
    }

    @Override
    public void onStop() {
        super.onStop();
        if (getActivity() != null) {
            Toolbar toolbar = getActivity().findViewById(R.id.toolbar);
            if (toolbar != null) {
                toolbar.setVisibility(View.VISIBLE);
            }
        }
    }
}
