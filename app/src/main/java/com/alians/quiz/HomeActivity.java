package com.alians.quiz;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import androidx.cardview.widget.CardView;

public class HomeActivity extends BaseActivity {

    private TextView tvUserName, tvWelcome;
    private ImageButton btnSignOut;
    private CardView cardMath, cardFootball, cardChess, cardTech, cardGeography, cardHistory, cardScience, cardCinema, cardGeneral;
    private TextView btnLangHy, btnLangEn, btnLangRu, btnDailyChallenge, btnLearningMode, tvStats, tvChooseCategory;
    private TextView tvCatMath, tvCatFootball, tvCatChess, tvCatTech, tvCatGeography, tvCatHistory, tvCatScience, tvCatCinema, tvCatGeneral;
    private TextView tvCatMathDesc, tvCatFootballDesc, tvCatChessDesc, tvCatTechDesc, tvCatGeographyDesc, tvCatHistoryDesc, tvCatScienceDesc, tvCatCinemaDesc, tvCatGeneralDesc;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        initViews();
        setupLanguageButtons(btnLangHy, btnLangEn, btnLangRu);
        setupUserInfo();
        setLocalizedHomeTexts();
        setupPremiumStats();
        setupCategoryCards();
        setupSignOut();
    }

    private void initViews() {
        tvUserName = findViewById(R.id.tvUserName);
        tvWelcome = findViewById(R.id.tvWelcome);
        btnSignOut = findViewById(R.id.btnSignOut);
        cardMath = findViewById(R.id.cardMath);
        cardFootball = findViewById(R.id.cardFootball);
        cardChess = findViewById(R.id.cardChess);
        cardTech = findViewById(R.id.cardTech);
        cardGeography = findViewById(R.id.cardGeography);
        cardHistory = findViewById(R.id.cardHistory);
        cardScience = findViewById(R.id.cardScience);
        cardCinema = findViewById(R.id.cardCinema);
        cardGeneral = findViewById(R.id.cardGeneral);
        btnLangHy = findViewById(R.id.btnLangHy);
        btnLangEn = findViewById(R.id.btnLangEn);
        btnLangRu = findViewById(R.id.btnLangRu);
        btnDailyChallenge = findViewById(R.id.btnDailyChallenge);
        btnLearningMode = findViewById(R.id.btnLearningMode);
        tvStats = findViewById(R.id.tvStats);
        tvChooseCategory = findViewById(R.id.tvChooseCategory);
        tvCatMath = findViewById(R.id.tvCatMath);
        tvCatFootball = findViewById(R.id.tvCatFootball);
        tvCatChess = findViewById(R.id.tvCatChess);
        tvCatTech = findViewById(R.id.tvCatTech);
        tvCatGeography = findViewById(R.id.tvCatGeography);
        tvCatHistory = findViewById(R.id.tvCatHistory);
        tvCatScience = findViewById(R.id.tvCatScience);
        tvCatCinema = findViewById(R.id.tvCatCinema);
        tvCatGeneral = findViewById(R.id.tvCatGeneral);
        tvCatMathDesc = findViewById(R.id.tvCatMathDesc);
        tvCatFootballDesc = findViewById(R.id.tvCatFootballDesc);
        tvCatChessDesc = findViewById(R.id.tvCatChessDesc);
        tvCatTechDesc = findViewById(R.id.tvCatTechDesc);
        tvCatGeographyDesc = findViewById(R.id.tvCatGeographyDesc);
        tvCatHistoryDesc = findViewById(R.id.tvCatHistoryDesc);
        tvCatScienceDesc = findViewById(R.id.tvCatScienceDesc);
        tvCatCinemaDesc = findViewById(R.id.tvCatCinemaDesc);
        tvCatGeneralDesc = findViewById(R.id.tvCatGeneralDesc);
    }
    private void setLocalizedHomeTexts() {
        String lang = getCurrentLanguage();
        boolean hy = LocaleHelper.ARMENIAN.equals(lang);
        boolean ru = LocaleHelper.RUSSIAN.equals(lang);

        tvWelcome.setText(hy ? "Բարի վերադարձ" : ru ? "С возвращением" : "Welcome back");
        tvChooseCategory.setText(hy ? "Ընտրիր կատեգորիա" : ru ? "Выбери категорию" : "Choose a Category");
        btnDailyChallenge.setText(hy ? "🏆 Օրվա մարտահրավեր" : ru ? "🏆 Ежедневный вызов" : "🏆 Daily Challenge");
        btnLearningMode.setText(hy ? "📚 Ուսուցման ռեժիմ" : ru ? "📚 Режим обучения" : "📚 Learning Mode");

        tvCatMath.setText(hy ? "Մաթեմատիկա" : ru ? "Математика" : "Mathematics");
        tvCatFootball.setText(hy ? "Ֆուտբոլ" : ru ? "Футбол" : "Football");
        tvCatChess.setText(hy ? "Շախմատ" : ru ? "Шахматы" : "Chess");
        tvCatTech.setText(hy ? "Տեխնոլոգիա / IT" : ru ? "Технологии / IT" : "Technology / IT");
        tvCatGeography.setText(hy ? "Աշխարհագրություն" : ru ? "География" : "Geography");
        tvCatHistory.setText(hy ? "Պատմություն" : ru ? "История" : "History");
        tvCatScience.setText(hy ? "Գիտություն" : ru ? "Наука" : "Science");
        tvCatCinema.setText(hy ? "Ֆիլմեր / Կինո" : ru ? "Фильмы / Кино" : "Movies / Cinema");
        tvCatGeneral.setText(hy ? "Ընդհանուր գիտելիքներ" : ru ? "Общие знания" : "General Knowledge");

        tvCatMathDesc.setText(hy ? "Թվեր, տրամաբանություն և խնդիրներ" : ru ? "Числа, логика и задачи" : "Numbers, Logic & Problem Solving");
        tvCatFootballDesc.setText(hy ? "Աշխարհի Գավաթ, ակումբներ և լեգենդներ" : ru ? "ЧМ, клубы и легенды" : "World Cup, Clubs & Legends");
        tvCatChessDesc.setText(hy ? "Ռազմավարություն, խաղաքարեր և չեմպիոններ" : ru ? "Стратегия, фигуры и чемпионы" : "Strategy, Pieces & Champions");
        tvCatTechDesc.setText(hy ? "Համակարգիչներ, ինտերնետ և նորարարություն" : ru ? "Компьютеры, интернет и инновации" : "Computers, Internet & Innovation");
        tvCatGeographyDesc.setText(hy ? "Երկրներ, մայրաքաղաքներ և Երկիր" : ru ? "Страны, столицы и Земля" : "Countries, Capitals & Earth");
        tvCatHistoryDesc.setText(hy ? "Իրադարձություններ, մարդիկ և քաղաքակրթություններ" : ru ? "События, люди и цивилизации" : "Events, People & Civilizations");
        tvCatScienceDesc.setText(hy ? "Տիեզերք, բնություն և փորձեր" : ru ? "Космос, природа и опыты" : "Space, Nature & Experiments");
        tvCatCinemaDesc.setText(hy ? "Ֆիլմեր, հերոսներ և պատմություններ" : ru ? "Фильмы, герои и истории" : "Films, Heroes & Stories");
        tvCatGeneralDesc.setText(hy ? "Խառը հետաքրքիր հարցեր" : ru ? "Смешанные умные вопросы" : "Mixed smart questions");
    }

    private void setupUserInfo() {
        if (UserManager.isGuest(this)) {
            tvUserName.setText(getString(R.string.guest_user));
        } else {
            String email = UserManager.getCurrentUser(this);
            // Show name part of email
            String displayName = email.contains("@") ? email.substring(0, email.indexOf('@')) : email;
            tvUserName.setText(displayName);
        }
    }


    private void setupPremiumStats() {
        if (tvStats == null) return;
        int streak = PremiumManager.getStreak(this);
        int best = PremiumManager.getBestPercent(this);
        if (isArmenian()) {
            tvStats.setText("🔥 Սերիա՝ " + streak + " օր  •  🏆 Լավագույնը՝ " + best + "%");
        } else if (isRussian()) {
            tvStats.setText("🔥 Серия: " + streak + " дн.  •  🏆 Лучший: " + best + "%");
        } else {
            tvStats.setText("🔥 Streak: " + streak + " days  •  🏆 Best: " + best + "%");
        }
    }

    private void setupCategoryCards() {
        cardMath.setOnClickListener(v -> startQuiz(QuizData.CAT_MATH));
        cardFootball.setOnClickListener(v -> startQuiz(QuizData.CAT_FOOTBALL));
        cardChess.setOnClickListener(v -> startQuiz(QuizData.CAT_CHESS));
        cardTech.setOnClickListener(v -> startQuiz(QuizData.CAT_TECH));
        cardGeography.setOnClickListener(v -> startQuiz(QuizData.CAT_GEOGRAPHY));
        cardHistory.setOnClickListener(v -> startQuiz(QuizData.CAT_HISTORY));
        cardScience.setOnClickListener(v -> startQuiz(QuizData.CAT_SCIENCE));
        cardCinema.setOnClickListener(v -> startQuiz(QuizData.CAT_CINEMA));
        cardGeneral.setOnClickListener(v -> startQuiz(QuizData.CAT_GENERAL));
        btnDailyChallenge.setOnClickListener(v -> startQuiz(QuizData.CAT_DAILY));
        btnLearningMode.setOnClickListener(v -> startActivity(new Intent(this, LearningActivity.class)));

        // Hover-like visual feedback
        for (CardView card : new CardView[]{cardMath, cardFootball, cardChess, cardTech, cardGeography, cardHistory, cardScience, cardCinema, cardGeneral}) {
            card.setOnTouchListener((v, event) -> {
                if (event.getAction() == android.view.MotionEvent.ACTION_DOWN) {
                    v.animate().scaleX(0.96f).scaleY(0.96f).setDuration(100).start();
                } else if (event.getAction() == android.view.MotionEvent.ACTION_UP
                        || event.getAction() == android.view.MotionEvent.ACTION_CANCEL) {
                    v.animate().scaleX(1f).scaleY(1f).setDuration(100).start();
                }
                return false;
            });
        }
    }

    private void startQuiz(String category) {
        Intent intent = new Intent(this, QuizActivity.class);
        intent.putExtra(QuizActivity.EXTRA_CATEGORY, category);
        startActivity(intent);
        overridePendingTransition(android.R.anim.slide_in_left, android.R.anim.slide_out_right);
    }

    private void setupSignOut() {
        btnSignOut.setOnClickListener(v -> {
            new AlertDialog.Builder(this)
                    .setMessage(isArmenian() ? "Ցանկանու՞ম եք ելք գործել:" : "Are you sure you want to sign out?")
                    .setPositiveButton(isArmenian() ? "Այո" : "Yes", (dialog, which) -> {
                        UserManager.signOut(this);
                        startActivity(new Intent(this, AuthActivity.class));
                        finish();
                    })
                    .setNegativeButton(isArmenian() ? "Ոչ" : "No", null)
                    .show();
        });
    }

    @Override
    public void onBackPressed() {
        // Prevent going back without signing out
        new AlertDialog.Builder(this)
                .setMessage(isArmenian() ? "Ցանկանու՞մ եք դուրս գալ։" : isRussian() ? "Вы уверены, что хотите выйти?" : "Are you sure you want to exit?")
                .setPositiveButton(isArmenian() ? "Այո" : isRussian() ? "Да" : "Yes", (dialog, which) -> finish())
                .setNegativeButton(isArmenian() ? "Ոչ" : isRussian() ? "Нет" : "No", null)
                .show();
    }
}
