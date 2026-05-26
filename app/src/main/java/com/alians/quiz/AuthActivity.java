package com.alians.quiz;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;

public class AuthActivity extends BaseActivity {

    private TextView tabSignIn, tabRegister;
    private LinearLayout formSignIn, formRegister;
    private EditText etSignInEmail, etSignInPassword;
    private EditText etRegEmail, etRegPassword, etRegConfirmPassword;
    private Button btnSignIn, btnRegister, btnGuestSignIn;
    private TextView tvError;
    private TextView btnLangHy, btnLangEn, btnLangRu;

    private boolean isSignInMode = true;
    private String currentAuthLang;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_auth);

        initViews();
        currentAuthLang = LocaleHelper.getLanguage(this);
        setupAuthLanguageButtons();
        updateAuthTexts();
        setupTabSwitching();
        setupButtons();
        switchToSignIn();
    }

    // This screen updates immediately, without recreating the Activity.
    // It behaves like the language buttons on the next page, but changes the Sign In page itself.
    @Override
    protected void applyLanguage(String langCode) {
        changeAuthLanguage(langCode);
    }

    private void setupAuthLanguageButtons() {
        btnLangHy.setText("ՀԱՅ");
        btnLangEn.setText("ENG");
        btnLangRu.setText("RU");

        btnLangHy.setOnClickListener(v -> changeAuthLanguage(LocaleHelper.ARMENIAN));
        btnLangEn.setOnClickListener(v -> changeAuthLanguage(LocaleHelper.ENGLISH));
        btnLangRu.setOnClickListener(v -> changeAuthLanguage(LocaleHelper.RUSSIAN));

        updateLanguageButtonState();
    }

    private void changeAuthLanguage(String langCode) {
        if (!LocaleHelper.ARMENIAN.equals(langCode)
                && !LocaleHelper.ENGLISH.equals(langCode)
                && !LocaleHelper.RUSSIAN.equals(langCode)) {
            langCode = LocaleHelper.ARMENIAN;
        }

        currentAuthLang = langCode;
        LocaleHelper.setLocale(this, langCode);

        updateAuthTexts();
        updateLanguageButtonState();

        if (isSignInMode) {
            switchToSignIn();
        } else {
            switchToRegister();
        }
    }

    private void updateLanguageButtonState() {
        setLangButton(btnLangHy, LocaleHelper.ARMENIAN.equals(currentAuthLang));
        setLangButton(btnLangEn, LocaleHelper.ENGLISH.equals(currentAuthLang));
        setLangButton(btnLangRu, LocaleHelper.RUSSIAN.equals(currentAuthLang));
    }

    private void setLangButton(TextView button, boolean active) {
        button.setBackground(getResources().getDrawable(
                active ? R.drawable.lang_button_active : R.drawable.lang_button_inactive,
                null
        ));
        button.setAlpha(active ? 1f : 0.7f);
    }

    private void updateAuthTexts() {
        if (LocaleHelper.ENGLISH.equals(currentAuthLang)) {
            tabSignIn.setText("Sign In");
            tabRegister.setText("Register");
            etSignInEmail.setHint("Email");
            etSignInPassword.setHint("Password");
            etRegEmail.setHint("Email");
            etRegPassword.setHint("Password");
            etRegConfirmPassword.setHint("Confirm Password");
            btnSignIn.setText("SIGN IN");
            btnRegister.setText("CREATE ACCOUNT");
            btnGuestSignIn.setText("SIGN IN AS GUEST");
        } else if (LocaleHelper.RUSSIAN.equals(currentAuthLang)) {
            tabSignIn.setText("Вход");
            tabRegister.setText("Регистрация");
            etSignInEmail.setHint("Эл. почта");
            etSignInPassword.setHint("Пароль");
            etRegEmail.setHint("Эл. почта");
            etRegPassword.setHint("Пароль");
            etRegConfirmPassword.setHint("Подтвердите пароль");
            btnSignIn.setText("ВОЙТИ");
            btnRegister.setText("СОЗДАТЬ АККАУНТ");
            btnGuestSignIn.setText("ВОЙТИ КАК ГОСТЬ");
        } else {
            tabSignIn.setText("Մուտք");
            tabRegister.setText("Գրանցում");
            etSignInEmail.setHint("Էլ. հասցե");
            etSignInPassword.setHint("Գաղտնաբառ");
            etRegEmail.setHint("Էլ. հասցե");
            etRegPassword.setHint("Գաղտնաբառ");
            etRegConfirmPassword.setHint("Հաստատել գաղտնաբառը");
            btnSignIn.setText("ՄՈՒՏՔ ԳՈՐԾԵԼ");
            btnRegister.setText("ՍՏԵՂԾԵԼ ՀԱՇԻՎ");
            btnGuestSignIn.setText("ՄՈՒՏՔ ՈՐՊԵՍ ՀՅՈՒՐ");
        }

        btnLangHy.setText("ՀԱՅ");
        btnLangEn.setText("ENG");
        btnLangRu.setText("RU");
    }

    private String localText(String hy, String en, String ru) {
        if (LocaleHelper.ENGLISH.equals(currentAuthLang)) return en;
        if (LocaleHelper.RUSSIAN.equals(currentAuthLang)) return ru;
        return hy;
    }

    private void initViews() {
        tabSignIn = findViewById(R.id.tabSignIn);
        tabRegister = findViewById(R.id.tabRegister);
        formSignIn = findViewById(R.id.formSignIn);
        formRegister = findViewById(R.id.formRegister);
        etSignInEmail = findViewById(R.id.etSignInEmail);
        etSignInPassword = findViewById(R.id.etSignInPassword);
        etRegEmail = findViewById(R.id.etRegEmail);
        etRegPassword = findViewById(R.id.etRegPassword);
        etRegConfirmPassword = findViewById(R.id.etRegConfirmPassword);
        btnSignIn = findViewById(R.id.btnSignIn);
        btnRegister = findViewById(R.id.btnRegister);
        btnGuestSignIn = findViewById(R.id.btnGuestSignIn);
        tvError = findViewById(R.id.tvError);
        btnLangHy = findViewById(R.id.btnLangHy);
        btnLangEn = findViewById(R.id.btnLangEn);
        btnLangRu = findViewById(R.id.btnLangRu);
    }

    private void setupTabSwitching() {
        tabSignIn.setOnClickListener(v -> switchToSignIn());
        tabRegister.setOnClickListener(v -> switchToRegister());
    }

    private void switchToSignIn() {
        isSignInMode = true;
        formSignIn.setVisibility(View.VISIBLE);
        formRegister.setVisibility(View.GONE);
        tabSignIn.setBackground(getResources().getDrawable(R.drawable.tab_active, null));
        tabRegister.setBackground(getResources().getDrawable(R.drawable.tab_inactive, null));
        tabSignIn.setTextColor(getResources().getColor(R.color.white, null));
        tabRegister.setTextColor(getResources().getColor(R.color.white_80, null));
        hideError();
    }

    private void switchToRegister() {
        isSignInMode = false;
        formSignIn.setVisibility(View.GONE);
        formRegister.setVisibility(View.VISIBLE);
        tabRegister.setBackground(getResources().getDrawable(R.drawable.tab_active, null));
        tabSignIn.setBackground(getResources().getDrawable(R.drawable.tab_inactive, null));
        tabRegister.setTextColor(getResources().getColor(R.color.white, null));
        tabSignIn.setTextColor(getResources().getColor(R.color.white_80, null));
        hideError();
    }

    private void setupButtons() {
        btnSignIn.setOnClickListener(v -> handleSignIn());
        btnRegister.setOnClickListener(v -> handleRegister());
        btnGuestSignIn.setOnClickListener(v -> handleGuestSignIn());
    }

    private void handleSignIn() {
        String email = etSignInEmail.getText().toString().trim();
        String password = etSignInPassword.getText().toString();

        if (email.isEmpty() || password.isEmpty()) {
            showError(localText("Լրացրեք բոլոր դաշտերը", "Please fill in all fields", "Заполните все поля"));
            return;
        }
        if (!UserManager.isValidEmail(email)) {
            showError(localText("Մուտքագրեք վավեր էլ. հասցե", "Please enter a valid email address", "Введите правильный email"));
            return;
        }

        UserManager.AuthResult result = UserManager.signIn(this, email, password);
        if (result.success) {
            goToHome();
        } else {
            showError(localText("Սխալ էլ. հասցե կամ գաղտնաբառ", "Invalid email or password", "Неверный email или пароль"));
        }
    }

    private void handleRegister() {
        String email = etRegEmail.getText().toString().trim();
        String password = etRegPassword.getText().toString();
        String confirmPw = etRegConfirmPassword.getText().toString();

        if (email.isEmpty() || password.isEmpty() || confirmPw.isEmpty()) {
            showError(localText("Լրացրեք բոլոր դաշտերը", "Please fill in all fields", "Заполните все поля"));
            return;
        }
        if (!UserManager.isValidEmail(email)) {
            showError(localText("Մուտքագրեք վավեր էլ. հասցե", "Please enter a valid email address", "Введите правильный email"));
            return;
        }
        if (password.length() < 6) {
            showError(localText("Գաղտնաբառը պետք է լինի առնվազն 6 նիշ", "Password must be at least 6 characters", "Пароль должен быть не менее 6 символов"));
            return;
        }
        if (!password.equals(confirmPw)) {
            showError(localText("Գաղտնաբառերը չեն համընկնում", "Passwords do not match", "Пароли не совпадают"));
            return;
        }

        UserManager.AuthResult result = UserManager.register(this, email, password);
        if (result.success) {
            showVerificationDialog(email);
        } else {
            showError(localText("Այս էլ. հասցեն արդեն գրանցված է", "This email is already registered", "Этот email уже зарегистрирован"));
        }
    }

    private void handleGuestSignIn() {
        UserManager.signInAsGuest(this);
        goToHome();
    }

    private void showVerificationDialog(String email) {
        new AlertDialog.Builder(this)
                .setTitle(localText("Հաստատե՛ք ձեր էլ. հասցեն", "Verify Your Email", "Подтвердите email"))
                .setMessage(localText(
                        "Հաստատման նամակ է ուղարկվել ձեր հասցեին։ Խնդրում ենք հաստատել մուտք գործելուց առաջ։",
                        "A verification email has been sent to your address. Please verify before signing in.",
                        "На вашу почту отправлено письмо. Подтвердите email перед входом."
                ))
                .setPositiveButton("OK", (dialog, which) -> {
                    UserManager.signIn(this, email, etRegPassword.getText().toString());
                    goToHome();
                })
                .setCancelable(false)
                .show();
    }

    private void goToHome() {
        startActivity(new Intent(this, HomeActivity.class));
        finish();
        overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
    }

    private void showError(String msg) {
        tvError.setText(msg);
        tvError.setVisibility(View.VISIBLE);
    }

    private void hideError() {
        tvError.setVisibility(View.GONE);
    }
}
