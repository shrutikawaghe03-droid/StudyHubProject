//
package com.example.studyhubproject;


import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;

import com.example.studyhubproject.computer_semester1;
import com.github.barteksc.pdfviewer.PDFView;

public class pdf_btn extends AppCompatActivity {

    ImageView back;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pdf_btn);


        PDFView pdfView = findViewById(R.id.pdfview);
        back=findViewById(R.id.com_sem1_back_button);

        back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(pdf_btn.this, getCallingActivity().getClass());
                startActivity(intent);
            }
        });

        String pdfFileName = getIntent().getStringExtra("pdfFileName");
        if (pdfFileName != null) {
            pdfView.fromAsset(pdfFileName)
                    .enableSwipe(true)
                    .swipeHorizontal(false)
                    .load();


//        // Load PDF from assets folder
//        Pdf.fromAsset("operating_system.pdf")
//
//                .enableSwipe(true)
//                .swipeHorizontal(false)
//                .enableDoubletap(true)
//                .load();


        }
    }
}