package com.alians.quiz;

import android.content.Intent;
import android.os.Bundle;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.ScaleAnimation;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.TextView;

public class ResultActivity extends BaseActivity {

    private TextView tvPercentage, tvResultMessage, tvScoreDetail, tvAchievement, tvStreak;
    private Button btnPlayAgain, btnBackHome;
    private TextView btnLangHy, btnLangEn, btnLangRu;

    private int score, total;
    private String category;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);

        score    = getIntent().getIntExtra(QuizActivity.EXTRA_SCORE, 0);
        total    = getIntent().getIntExtra(QuizActivity.EXTRA_TOTAL, 10);
        category = getIntent().getStringExtra(QuizActivity.EXTRA_CATEGORY_KEY);

        initViews();
        setupLanguageButtons(btnLangHy, btnLangEn, btnLangRu);
        displayResult();
        setupButtons();
    }

    private void initViews() {
        tvPercentage    = findViewById(R.id.tvPercentage);
        tvResultMessage = findViewById(R.id.tvResultMessage);
        tvScoreDetail   = findViewById(R.id.tvScoreDetail);
        btnPlayAgain    = findViewById(R.id.btnPlayAgain);
        btnBackHome     = findViewById(R.id.btnBackHome);
        btnLangHy       = findViewById(R.id.btnLangHy);
        btnLangEn       = findViewById(R.id.btnLangEn);
        btnLangRu       = findViewById(R.id.btnLangRu);
        tvAchievement   = findViewById(R.id.tvAchievement);
        tvStreak        = findViewById(R.id.tvStreak);
    }

    private void displayResult() {
        int percentage = (total > 0) ? (score * 100 / total) : 0;

        tvPercentage.setText(String.valueOf(percentage));
        tvScoreDetail.setText(getString(R.string.out_of, score, total));

        String message;
        if (percentage >= 90) {
            message = getString(R.string.result_excellent);
        } else if (percentage >= 70) {
            message = getString(R.string.result_very_good);
        } else if (percentage >= 50) {
            message = getString(R.string.result_good);
        } else {
            message = getString(R.string.result_try_again);
        }
        tvResultMessage.setText(message);
        PremiumManager.saveQuizResult(this, percentage);
        if (tvAchievement != null) {
            tvAchievement.setText(PremiumManager.getAchievement(this, percentage, getCurrentLanguage()));
        }
        if (tvStreak != null) {
            int streak = PremiumManager.getStreak(this);
            int best = PremiumManager.getBestPercent(this);
            if (isArmenian()) tvStreak.setText("🔥 Օրական սերիա՝ " + streak + "  •  Լավագույնը՝ " + best + "%");
            else if (isRussian()) tvStreak.setText("🔥 Серия: " + streak + "  •  Лучший: " + best + "%");
            else tvStreak.setText("🔥 Daily streak: " + streak + "  •  Best: " + best + "%");
        }

        // Animate score circle
        animateScoreCircle();
    }

    private void animateScoreCircle() {
        FrameLayout circle = null;
        android.view.ViewGroup parent = (android.view.ViewGroup)
                getWindow().getDecorView().getRootView();
        // Simple alpha + scale on the percentage text
        ScaleAnimation scale = new ScaleAnimation(
                0.3f, 1f, 0.3f, 1f,
                Animation.RELATIVE_TO_SELF, 0.5f,
                Animation.RELATIVE_TO_SELF, 0.5f);
        scale.setDuration(600);
        AlphaAnimation fade = new AlphaAnimation(0f, 1f);
        fade.setDuration(600);
        AnimationSet set = new AnimationSet(true);
        set.addAnimation(scale);
        set.addAnimation(fade);
        set.setFillAfter(true);
        tvPercentage.startAnimation(set);

        // Fade in result message
        AlphaAnimation fadeMsg = new AlphaAnimation(0f, 1f);
        fadeMsg.setStartOffset(400);
        fadeMsg.setDuration(500);
        fadeMsg.setFillAfter(true);
        tvResultMessage.startAnimation(fadeMsg);
    }

    private void setupButtons() {
        btnPlayAgain.setOnClickListener(v -> {
            Intent intent = new Intent(this, QuizActivity.class);
            intent.putExtra(QuizActivity.EXTRA_CATEGORY, category);
            startActivity(intent);
            finish();
            overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
        });

        btnBackHome.setOnClickListener(v -> {
            startActivity(new Intent(this, HomeActivity.class));
            finish();
            overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
        });
    }
}
