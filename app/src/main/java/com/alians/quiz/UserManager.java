package com.alians.quiz;

import android.content.Context;
import android.content.SharedPreferences;
import org.json.JSONArray;
import org.json.JSONObject;

/**
 * Simple local user manager that simulates registration / sign-in.
 * In a real app you would use Firebase Authentication.
 * For demo/educational purposes: stores hashed credentials locally.
 */
public class UserManager {
    private static final String PREF_NAME = "AliansPref";
    private static final String KEY_USERS = "registered_users";
    private static final String KEY_CURRENT_USER = "current_user";
    private static final String KEY_IS_GUEST = "is_guest";

    public static class AuthResult {
        public final boolean success;
        public final String message;
        public AuthResult(boolean success, String message) {
            this.success = success;
            this.message = message;
        }
    }

    private static SharedPreferences getPrefs(Context ctx) {
        return ctx.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
    }

    public static AuthResult register(Context ctx, String email, String password) {
        try {
            JSONArray users = getUsers(ctx);
            for (int i = 0; i < users.length(); i++) {
                JSONObject u = users.getJSONObject(i);
                if (u.getString("email").equalsIgnoreCase(email)) {
                    return new AuthResult(false, ctx.getString(R.string.error_email_exists));
                }
            }
            JSONObject newUser = new JSONObject();
            newUser.put("email", email.toLowerCase());
            newUser.put("password", simpleHash(password));
            newUser.put("verified", false);
            users.put(newUser);
            getPrefs(ctx).edit().putString(KEY_USERS, users.toString()).apply();
            return new AuthResult(true, ctx.getString(R.string.verification_sent));
        } catch (Exception e) {
            return new AuthResult(false, e.getMessage());
        }
    }

    public static AuthResult signIn(Context ctx, String email, String password) {
        try {
            JSONArray users = getUsers(ctx);
            String hashedPw = simpleHash(password);
            for (int i = 0; i < users.length(); i++) {
                JSONObject u = users.getJSONObject(i);
                if (u.getString("email").equalsIgnoreCase(email)
                        && u.getString("password").equals(hashedPw)) {
                    // Mark as verified (simulate email verification completed)
                    u.put("verified", true);
                    users.put(i, u);
                    getPrefs(ctx).edit().putString(KEY_USERS, users.toString()).apply();
                    getPrefs(ctx).edit()
                            .putString(KEY_CURRENT_USER, email)
                            .putBoolean(KEY_IS_GUEST, false)
                            .apply();
                    return new AuthResult(true, email);
                }
            }
            return new AuthResult(false, ctx.getString(R.string.error_signin));
        } catch (Exception e) {
            return new AuthResult(false, e.getMessage());
        }
    }

    public static void signInAsGuest(Context ctx) {
        getPrefs(ctx).edit()
                .putString(KEY_CURRENT_USER, "guest")
                .putBoolean(KEY_IS_GUEST, true)
                .apply();
    }

    public static void signOut(Context ctx) {
        getPrefs(ctx).edit()
                .remove(KEY_CURRENT_USER)
                .remove(KEY_IS_GUEST)
                .apply();
    }

    public static boolean isSignedIn(Context ctx) {
        return getPrefs(ctx).contains(KEY_CURRENT_USER);
    }

    public static boolean isGuest(Context ctx) {
        return getPrefs(ctx).getBoolean(KEY_IS_GUEST, false);
    }

    public static String getCurrentUser(Context ctx) {
        return getPrefs(ctx).getString(KEY_CURRENT_USER, "");
    }

    private static JSONArray getUsers(Context ctx) {
        try {
            String json = getPrefs(ctx).getString(KEY_USERS, "[]");
            return new JSONArray(json);
        } catch (Exception e) {
            return new JSONArray();
        }
    }

    private static String simpleHash(String input) {
        // Simple deterministic hash for demo — NOT for production
        int hash = 0;
        for (char c : input.toCharArray()) {
            hash = (hash * 31 + c) & 0x7FFFFFFF;
        }
        return "H" + hash;
    }

    public static boolean isValidEmail(String email) {
        return email != null && email.contains("@") && email.contains(".");
    }
}
