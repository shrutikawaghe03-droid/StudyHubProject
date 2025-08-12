package com.example.studyhubproject;


import android.animation.ObjectAnimator;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;

public class computer_semester1 extends AppCompatActivity {

    private boolean isExpanded(View v) {
        return v.getVisibility() == View.VISIBLE;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_computer_semester1);

        setupExpandable(R.id.basic_science_header, R.id.basic_science_body, R.id.basic_science_arrow);
        setupExpandable(R.id.basic_math_header, R.id.basic_math_body, R.id.basic_math_arrow);
        setupExpandable(R.id.communication_header, R.id.communication_body, R.id.communication_arrow);
        setupExpandable(R.id.Fundamentals_of_ICT, R.id.Fundamentals_of_ICT_body, R.id.Fundamentals_of_ICT_arrow);
        setupExpandable(R.id.WPC, R.id.WPC_body, R.id.WPC_arrow);
        setupExpandable(R.id.Yoga, R.id.meditation_body, R.id.meditation_arrow);
        setupExpandable(R.id.graphics, R.id.Engineering_Graphics_body, R.id.Engineering_Graphics_arrow);

        findViewById(R.id.com_sem1_sci_syllabus).setOnClickListener(v->{openPDF("basic_science_syllabus.pdf");});
        findViewById(R.id.com_sem1_math_syllabus).setOnClickListener(v->{openPDF("basic_mathematics_syllabus.pdf");});
        findViewById(R.id.com_sem1_comm_syllabus).setOnClickListener(v->{openPDF("communication_skills_syllabus.pdf");});
        findViewById(R.id.com_sem1_ICT_syllabus).setOnClickListener(v->{openPDF("fundamentals_of_ICT_syllabus.pdf");});
        findViewById(R.id.com_sem1_WPC_syllabus).setOnClickListener(v->{openPDF("co_wpc_syllabus.pdf");});
        findViewById(R.id.com_sem1_Yoga_syllabus).setOnClickListener(v->{openPDF("yogaandmediation_syllabus.pdf");});
        findViewById(R.id.com_sem1_graphics_syllabus).setOnClickListener(v->{openPDF("co_graphics_syllabus.pdf");});
    }


    private void openPDF(String fileName) {
        Intent intent = new Intent(this, pdf_btn.class);
        intent.putExtra("pdfFileName", fileName);
        startActivity(intent);
    }


    private void setupExpandable(int headerId, int bodyId, int arrowId) {
        View header = findViewById(headerId);
        final View body = findViewById(bodyId);
        final ImageView arrow = findViewById(arrowId);

        header.setOnClickListener(v -> {
            boolean expand = !isExpanded(body);
            if (expand) {
                body.setVisibility(View.VISIBLE);
                body.setAlpha(0f);
                body.animate().alpha(1f).setDuration(200).start();
                rotateArrow(arrow, 0f, 180f);
            } else {
                body.animate().alpha(0f).setDuration(180).withEndAction(() -> body.setVisibility(View.GONE)).start();
                rotateArrow(arrow, 180f, 0f);
            }
        });
    }

    private void rotateArrow(View arrow, float from, float to) {
        ObjectAnimator anim = ObjectAnimator.ofFloat(arrow, "rotation", from, to);
        anim.setInterpolator(new AccelerateDecelerateInterpolator());
        anim.setDuration(220);
        anim.start();
    }
}