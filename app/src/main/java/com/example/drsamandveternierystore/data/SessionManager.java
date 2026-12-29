package com.example.drsamandveternierystore.data;

import android.content.Context;
import android.content.SharedPreferences;

public class SessionManager {
    private static final String PREF_NAME = "DarsmandVetStorePrefs";
    private static final String KEY_IS_LOGGED_IN = "isLoggedIn";
    private static final String KEY_USER_EMAIL = "userEmail";
    private static final String KEY_USER_NAME = "userName";
    private static final String KEY_LAST_SYNC = "lastSyncTimestamp";
    private static final String KEY_NOTIFICATIONS = "notificationsEnabled";

    private final SharedPreferences pref;
    private final SharedPreferences.Editor editor;

    public SessionManager(Context context) {
        pref = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        editor = pref.edit();
    }

    public void createLoginSession(String name, String email) {
        editor.putBoolean(KEY_IS_LOGGED_IN, true);
        editor.putString(KEY_USER_NAME, name);
        editor.putString(KEY_USER_EMAIL, email);
        editor.apply();
    }

    public boolean isLoggedIn() {
        return pref.getBoolean(KEY_IS_LOGGED_IN, false);
    }

    public String getUserName() {
        return pref.getString(KEY_USER_NAME, "Admin User");
    }

    public String getUserEmail() {
        return pref.getString(KEY_USER_EMAIL, "admin@darsmandvet.com");
    }

    public void saveLastSyncTimestamp(long timestamp) {
        editor.putLong(KEY_LAST_SYNC, timestamp);
        editor.apply();
    }

    public long getLastSyncTimestamp() {
        return pref.getLong(KEY_LAST_SYNC, System.currentTimeMillis());
    }

    public void setNotificationsEnabled(boolean enabled) {
        editor.putBoolean(KEY_NOTIFICATIONS, enabled);
        editor.apply();
    }

    public boolean areNotificationsEnabled() {
        return pref.getBoolean(KEY_NOTIFICATIONS, true);
    }

    public void logoutUser() {
        editor.clear();
        editor.apply();
    }
}
