package com.example.studyhubproject.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.studyhubproject.DocumentsAdapter;
import com.example.studyhubproject.R;

import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class DocumentsFragment extends Fragment {

    private RecyclerView recyclerView;
    private TextView tvNoDocuments;
    private List<File> documentList = new ArrayList<>();
    private DocumentsAdapter adapter;
    private File storageDir;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View root = inflater.inflate(R.layout.fragment_documents, container, false);

        recyclerView = root.findViewById(R.id.recyclerViewDocuments);
        tvNoDocuments = root.findViewById(R.id.tvNoDocuments);

        // Path to the "Documents" folder in your app's private storage
        storageDir = new File(requireContext().getExternalFilesDir(null), "Documents");
        if (!storageDir.exists()) storageDir.mkdirs();

        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        adapter = new DocumentsAdapter(requireContext(), documentList);
        recyclerView.setAdapter(adapter);

        loadDocuments();

        return root;
    }

    private void loadDocuments() {
        documentList.clear();
        File[] files = storageDir.listFiles();
        if (files != null && files.length > 0) {
            Arrays.sort(files, (f1, f2) -> Long.compare(f2.lastModified(), f1.lastModified()));
            documentList.addAll(Arrays.asList(files));
            tvNoDocuments.setVisibility(View.GONE);
        } else {
            tvNoDocuments.setVisibility(View.VISIBLE);
        }
        adapter.notifyDataSetChanged();
    }

    @Override
    public void onResume() {
        super.onResume();
        loadDocuments();
    }

}
