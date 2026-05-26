package com.alians.quiz;

import android.content.Context;
import android.content.SharedPreferences;

public class PremiumManager {
    private static final String PREF = "AliansPremiumStats";
    private static final String KEY_TOTAL_QUIZZES = "total_quizzes";
    private static final String KEY_BEST_PERCENT = "best_percent";
    private static final String KEY_STREAK = "streak";
    private static final String KEY_LAST_DAY = "last_day";

    private static SharedPreferences prefs(Context ctx) {
        return ctx.getSharedPreferences(PREF, Context.MODE_PRIVATE);
    }

    public static void saveQuizResult(Context ctx, int percent) {
        SharedPreferences p = prefs(ctx);
        int total = p.getInt(KEY_TOTAL_QUIZZES, 0) + 1;
        int best = Math.max(p.getInt(KEY_BEST_PERCENT, 0), percent);
        long today = System.currentTimeMillis() / 86400000L;
        long last = p.getLong(KEY_LAST_DAY, -1L);
        int streak = p.getInt(KEY_STREAK, 0);
        if (last == today - 1) streak++;
        else if (last != today) streak = 1;
        p.edit()
                .putInt(KEY_TOTAL_QUIZZES, total)
                .putInt(KEY_BEST_PERCENT, best)
                .putInt(KEY_STREAK, streak)
                .putLong(KEY_LAST_DAY, today)
                .apply();
    }

    public static int getStreak(Context ctx) { return prefs(ctx).getInt(KEY_STREAK, 0); }
    public static int getBestPercent(Context ctx) { return prefs(ctx).getInt(KEY_BEST_PERCENT, 0); }
    public static int getTotalQuizzes(Context ctx) { return prefs(ctx).getInt(KEY_TOTAL_QUIZZES, 0); }

    public static String getAchievement(Context ctx, int percent, String lang) {
        boolean hy = LocaleHelper.ARMENIAN.equals(lang);
        boolean ru = LocaleHelper.RUSSIAN.equals(lang);
        if (percent >= 90) return hy ? "🏆 Գիտելիքի չեմպիոն" : ru ? "🏆 Чемпион знаний" : "🏆 Knowledge Champion";
        if (percent >= 70) return hy ? "⭐ Ուժեղ սովորող" : ru ? "⭐ Сильный ученик" : "⭐ Strong Learner";
        if (getTotalQuizzes(ctx) >= 5) return hy ? "🔥 Համառ սովորող" : ru ? "🔥 Настойчивый ученик" : "🔥 Persistent Learner";
        return hy ? "🎯 Սկիզբը դրված է" : ru ? "🎯 Отличное начало" : "🎯 Great Start";
    }
}
