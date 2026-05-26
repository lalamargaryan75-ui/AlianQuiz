package com.alians.quiz;

import android.os.Bundle;
import android.widget.ImageButton;
import android.widget.TextView;

public class LearningActivity extends BaseActivity {
    private TextView btnLangHy, btnLangEn, btnLangRu, tvTitle, tvContent;
    private ImageButton btnBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_learning);
        btnLangHy = findViewById(R.id.btnLangHy);
        btnLangEn = findViewById(R.id.btnLangEn);
        btnLangRu = findViewById(R.id.btnLangRu);
        btnBack = findViewById(R.id.btnBack);
        tvTitle = findViewById(R.id.tvLearningTitle);
        tvContent = findViewById(R.id.tvLearningContent);
        setupLanguageButtons(btnLangHy, btnLangEn, btnLangRu);
        btnBack.setOnClickListener(v -> finish());
        tvTitle.setText(getString(R.string.learning_mode));
        tvContent.setText(getString(R.string.learning_content));
    }
}
