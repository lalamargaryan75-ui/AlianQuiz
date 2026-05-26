package com.alians.quiz;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.content.res.Resources;
import java.util.Locale;

public class LocaleHelper {
    private static final String PREF_NAME = "AliansPref";
    private static final String KEY_LANGUAGE = "language";
    public static final String ARMENIAN = "hy";
    public static final String ENGLISH = "en";
    public static final String RUSSIAN = "ru";

    public static void setLocale(Context context, String language) {
        if (!ARMENIAN.equals(language) && !ENGLISH.equals(language) && !RUSSIAN.equals(language)) {
            language = ARMENIAN;
        }
        saveLanguage(context, language);
        updateResources(context, language);
        updateResources(context.getApplicationContext(), language);
    }

    public static String getLanguage(Context context) {
        SharedPreferences pref = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        return pref.getString(KEY_LANGUAGE, ARMENIAN);
    }

    private static void saveLanguage(Context context, String language) {
        context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE).edit().putString(KEY_LANGUAGE, language).commit();
    }

    public static Context onAttach(Context context) {
        return setLocaleInternal(context, getLanguage(context));
    }

    private static Context setLocaleInternal(Context context, String language) {
        Locale locale = makeLocale(language);
        Locale.setDefault(locale);
        Resources res = context.getResources();
        Configuration config = new Configuration(res.getConfiguration());
        config.setLocale(locale);
        config.setLayoutDirection(locale);
        return context.createConfigurationContext(config);
    }

    private static Locale makeLocale(String language) {
        if (RUSSIAN.equals(language)) return new Locale("ru", "RU");
        if (ENGLISH.equals(language)) return new Locale("en", "US");
        return new Locale("hy", "AM");
    }

    public static void updateResources(Context context, String language) {
        Locale locale = makeLocale(language);
        Locale.setDefault(locale);
        Resources res = context.getResources();
        Configuration config = new Configuration(res.getConfiguration());
        config.setLocale(locale);
        config.setLayoutDirection(locale);
        res.updateConfiguration(config, res.getDisplayMetrics());
    }

    public static boolean isArmenian(Context context) { return ARMENIAN.equals(getLanguage(context)); }
    public static boolean isEnglish(Context context) { return ENGLISH.equals(getLanguage(context)); }
    public static boolean isRussian(Context context) { return RUSSIAN.equals(getLanguage(context)); }
}
