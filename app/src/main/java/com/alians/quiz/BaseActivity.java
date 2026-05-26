package com.alians.quiz;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public abstract class BaseActivity extends AppCompatActivity {

    @Override
    protected void attachBaseContext(Context newBase) {
        super.attachBaseContext(LocaleHelper.onAttach(newBase));
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) { super.onCreate(savedInstanceState); }

    protected void applyLanguage(String langCode) {
        LocaleHelper.setLocale(this, langCode);
        Intent intent = new Intent(this, getClass());
        intent.putExtras(getIntent());
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
        finish();
        startActivity(intent);
        overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
    }

    protected String getCurrentLanguage() { return LocaleHelper.getLanguage(this); }
    protected boolean isArmenian() { return LocaleHelper.isArmenian(this); }
    protected boolean isRussian() { return LocaleHelper.isRussian(this); }

    protected void setupLanguageButtons(TextView btnHy, TextView btnEn) {
        TextView btnRu = findViewById(getResources().getIdentifier("btnLangRu", "id", getPackageName()));
        setupLanguageButtons(btnHy, btnEn, btnRu);
    }

    protected void setupLanguageButtons(TextView btnHy, TextView btnEn, TextView btnRu) {
        // Keep language button labels fixed, so they do not change after switching locale.
        btnHy.setText("ՀԱՅ");
        btnEn.setText("ENG");
        if (btnRu != null) btnRu.setText("RU");

        String lang = getCurrentLanguage();
        setLangState(btnHy, LocaleHelper.ARMENIAN.equals(lang));
        setLangState(btnEn, LocaleHelper.ENGLISH.equals(lang));
        if (btnRu != null) setLangState(btnRu, LocaleHelper.RUSSIAN.equals(lang));

        btnHy.setOnClickListener(v -> applyLanguage(LocaleHelper.ARMENIAN));
        btnEn.setOnClickListener(v -> applyLanguage(LocaleHelper.ENGLISH));
        if (btnRu != null) btnRu.setOnClickListener(v -> applyLanguage(LocaleHelper.RUSSIAN));
    }

    private void setLangState(TextView view, boolean active) {
        view.setBackground(getResources().getDrawable(active ? R.drawable.lang_button_active : R.drawable.lang_button_inactive, null));
        view.setAlpha(active ? 1f : 0.7f);
    }
}
