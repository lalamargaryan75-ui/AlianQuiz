package com.alians.quiz;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import java.util.List;
import java.util.ArrayList;
import java.util.Collections;

public class QuizActivity extends BaseActivity {

    public static final String EXTRA_CATEGORY     = "category";
    public static final String EXTRA_SCORE        = "score";
    public static final String EXTRA_TOTAL        = "total";
    public static final String EXTRA_CATEGORY_KEY = "category_key";

    private TextView   tvCategoryTitle, tvQuestionNumber, tvScore, tvQuestion, tvFeedback;
    private TextView   btnOption0, btnOption1, btnOption2, btnOption3;
    private TextView   tvExplanation, tvFunFact;
    private CardView   cardExplanation, cardFunFact;
    private Button     btnNext;
    private ProgressBar progressBar;
    private ImageButton btnBack;
    private TextView   btnLangHy, btnLangEn, btnLangRu;

    private List<QuizQuestion> questions;
    private String  category;
    private int     currentIndex = 0;
    private int     score        = 0;
    private boolean answered     = false;
    private TextView[] optionViews;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quiz);

        category = getIntent().getStringExtra(EXTRA_CATEGORY);
        if (category == null) category = QuizData.CAT_MATH;

        initViews();
        setupLanguageButtons(btnLangHy, btnLangEn, btnLangRu);
        setupData();
        setupBackButton();
        displayQuestion();
    }

    private void initViews() {
        tvCategoryTitle  = findViewById(R.id.tvCategoryTitle);
        tvQuestionNumber = findViewById(R.id.tvQuestionNumber);
        tvScore          = findViewById(R.id.tvScore);
        tvQuestion       = findViewById(R.id.tvQuestion);
        tvFeedback       = findViewById(R.id.tvFeedback);
        btnOption0       = findViewById(R.id.btnOption0);
        btnOption1       = findViewById(R.id.btnOption1);
        btnOption2       = findViewById(R.id.btnOption2);
        btnOption3       = findViewById(R.id.btnOption3);
        btnNext          = findViewById(R.id.btnNext);
        progressBar      = findViewById(R.id.progressBar);
        btnBack          = findViewById(R.id.btnBack);
        btnLangHy        = findViewById(R.id.btnLangHy);
        btnLangEn        = findViewById(R.id.btnLangEn);
        btnLangRu        = findViewById(R.id.btnLangRu);
        cardExplanation  = findViewById(R.id.cardExplanation);
        cardFunFact      = findViewById(R.id.cardFunFact);
        tvExplanation    = findViewById(R.id.tvExplanation);
        tvFunFact        = findViewById(R.id.tvFunFact);

        optionViews = new TextView[]{btnOption0, btnOption1, btnOption2, btnOption3};
    }

    private void setupData() {
        String lang = getCurrentLanguage();
        questions = new ArrayList<>(QuizData.getQuestions(category, lang));
        Collections.shuffle(questions);
        int limit = QuizData.CAT_DAILY.equals(category) ? 5 : 10;
        if (questions.size() > limit) {
            questions = new ArrayList<>(questions.subList(0, limit));
        }
        tvCategoryTitle.setText(getCategoryTitle());
        updateScore();
    }

    private String getCategoryTitle() {
        String lang = getCurrentLanguage();
        boolean hy = LocaleHelper.ARMENIAN.equals(lang);
        boolean ru = LocaleHelper.RUSSIAN.equals(lang);
        switch (category) {
            case QuizData.CAT_MATH:      return hy ? "Մաթեմատիկա" : ru ? "Математика" : "Mathematics";
            case QuizData.CAT_FOOTBALL:  return hy ? "Ֆուտբոլ" : ru ? "Футбол" : "Football";
            case QuizData.CAT_CHESS:     return hy ? "Շախմատ" : ru ? "Шахматы" : "Chess";
            case QuizData.CAT_TECH:      return hy ? "Տեխնոլոգիա" : ru ? "Технологии" : "Technology";
            case QuizData.CAT_GEOGRAPHY: return hy ? "Աշխարհագրություն" : ru ? "География" : "Geography";
            case QuizData.CAT_HISTORY:   return hy ? "Պատմություն" : ru ? "История" : "History";
            case QuizData.CAT_SCIENCE:   return hy ? "Գիտություն" : ru ? "Наука" : "Science";
            case QuizData.CAT_CINEMA:    return hy ? "Կինո" : ru ? "Кино" : "Cinema";
            case QuizData.CAT_GENERAL:   return hy ? "Ընդհանուր գիտելիքներ" : ru ? "Общие знания" : "General Knowledge";
            case QuizData.CAT_DAILY:     return hy ? "Օրվա մարտահրավեր" : ru ? "Ежедневный вызов" : "Daily Challenge";
            default: return "";
        }
    }

    private void setupBackButton() {
        btnBack.setOnClickListener(v -> {
            finish();
            overridePendingTransition(android.R.anim.slide_in_left,
                                     android.R.anim.slide_out_right);
        });
    }

    private void displayQuestion() {
        if (currentIndex >= questions.size()) {
            goToResult();
            return;
        }

        answered = false;
        QuizQuestion q = questions.get(currentIndex);

        // Progress
        int progress = (int) ((currentIndex / (float) questions.size()) * 100);
        progressBar.setProgress(progress);

        tvQuestionNumber.setText(getString(R.string.question_of,
                currentIndex + 1, questions.size()));
        tvQuestion.setText(q.getQuestion());

        // Reset options
        String[] opts = q.getOptions();
        for (int i = 0; i < optionViews.length; i++) {
            final int idx = i;
            optionViews[i].setText(opts[i]);
            optionViews[i].setBackground(
                    getResources().getDrawable(R.drawable.option_default, null));
            optionViews[i].setTextColor(Color.WHITE);
            optionViews[i].setAlpha(1f);
            optionViews[i].setEnabled(true);
            optionViews[i].setOnClickListener(v -> handleAnswer(idx));
        }

        // Hide post-answer views
        tvFeedback.setVisibility(View.GONE);
        btnNext.setVisibility(View.GONE);
        cardExplanation.setVisibility(View.GONE);
        cardFunFact.setVisibility(View.GONE);

        // Animate question card
        tvQuestion.setAlpha(0f);
        tvQuestion.animate().alpha(1f).setDuration(350).start();
    }

    private void handleAnswer(int selectedIndex) {
        if (answered) return;
        answered = true;

        QuizQuestion q = questions.get(currentIndex);
        boolean correct = q.isCorrect(selectedIndex);

        if (correct) {
            score++;
            updateScore();
        }

        // Highlight options with animation
        for (int i = 0; i < optionViews.length; i++) {
            optionViews[i].setEnabled(false);
            final TextView view = optionViews[i];

            if (i == q.getCorrectIndex()) {
                // Animate correct answer
                view.animate().scaleX(1.03f).scaleY(1.03f).setDuration(150)
                    .withEndAction(() -> {
                        view.animate().scaleX(1f).scaleY(1f).setDuration(100).start();
                    }).start();
                view.setBackground(
                        getResources().getDrawable(R.drawable.option_correct, null));
                view.setTextColor(Color.parseColor("#4CAF50"));
            } else if (i == selectedIndex && !correct) {
                view.setBackground(
                        getResources().getDrawable(R.drawable.option_wrong, null));
                view.setTextColor(Color.parseColor("#F44336"));
            } else {
                view.setAlpha(0.35f);
            }
        }

        // Feedback banner
        tvFeedback.setVisibility(View.VISIBLE);
        tvFeedback.setAlpha(0f);
        tvFeedback.animate().alpha(1f).setDuration(300).start();

        if (correct) {
            tvFeedback.setText(getString(R.string.correct));
            tvFeedback.setTextColor(Color.parseColor("#4CAF50"));
        } else {
            tvFeedback.setText(getString(R.string.wrong) + "\n"
                    + getString(R.string.correct_answer, q.getCorrectAnswer()));
            tvFeedback.setTextColor(Color.parseColor("#FF6B6B"));
        }

        // Show explanation card if available (with a short delay for polish)
        if (q.hasExplanation()) {
            tvExplanation.setText(q.getExplanation());
            cardExplanation.setAlpha(0f);
            cardExplanation.setVisibility(View.VISIBLE);
            cardExplanation.animate().alpha(1f).setStartDelay(200).setDuration(400).start();
        }

        // Show fun fact card if available
        if (q.hasFunFact()) {
            tvFunFact.setText(q.getFunFact());
            cardFunFact.setAlpha(0f);
            cardFunFact.setVisibility(View.VISIBLE);
            cardFunFact.animate().alpha(1f).setStartDelay(400).setDuration(400).start();
        }

        // Show Next / Finish button
        boolean isLast = (currentIndex == questions.size() - 1);
        btnNext.setText(isLast ? getString(R.string.finish) : getString(R.string.next));
        btnNext.setAlpha(0f);
        btnNext.setVisibility(View.VISIBLE);
        btnNext.animate().alpha(1f).setStartDelay(600).setDuration(300).start();
        btnNext.setOnClickListener(v -> {
            currentIndex++;
            displayQuestion();
        });
    }

    private void updateScore() {
        tvScore.setText("⭐ " + score);
    }

    private void goToResult() {
        progressBar.setProgress(100);
        Intent intent = new Intent(this, ResultActivity.class);
        intent.putExtra(EXTRA_SCORE, score);
        intent.putExtra(EXTRA_TOTAL, questions.size());
        intent.putExtra(EXTRA_CATEGORY_KEY, category);
        startActivity(intent);
        finish();
        overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
    }
}
