package com.example.skillswap;

import android.content.Context;
import android.content.SharedPreferences;

public class UserStorage {

    private static final String PREF_NAME = "SkillSwapUsers";
    private static final String CURRENT_USER = "currentUser";

    private static SharedPreferences getPrefs(Context context) {
        return context.getSharedPreferences(
                PREF_NAME, Context.MODE_PRIVATE
        );
    }

    public static void registerUser(
            Context context, String name, String email, String password) {

        getPrefs(context).edit()
                .putString(email + "_name", name)
                .putString(email + "_password", password)
                .apply();
    }

    public static boolean loginUser(
            Context context, String email, String password) {

        SharedPreferences prefs = getPrefs(context);

        String savedPassword =
                prefs.getString(email + "_password", null);

        if (savedPassword != null && savedPassword.equals(password)) {
            prefs.edit()
                    .putString(CURRENT_USER, email)
                    .apply();
            return true;
        }

        return false;
    }

    public static boolean userExists(Context context, String email) {
        return getPrefs(context).contains(email + "_password");
    }

    public static boolean resetPassword(
            Context context, String email, String newPassword) {

        SharedPreferences prefs = getPrefs(context);

        if (!userExists(context, email)) {
            return false;
        }

        prefs.edit()
                .putString(email + "_password", newPassword)
                .apply();

        return true;
    }

    public static String getCurrentEmail(Context context) {
        return getPrefs(context).getString(CURRENT_USER, "");
    }

    public static String getCurrentName(Context context) {
        String email = getCurrentEmail(context);

        return getPrefs(context).getString(
                email + "_name", "SkillSwap User"
        );
    }

    public static void logout(Context context) {
        getPrefs(context).edit()
                .remove(CURRENT_USER)
                .apply();
    }

    public static void saveSkills(
            Context context, String teach, String learn) {

        String email = getCurrentEmail(context);

        getPrefs(context).edit()
                .putString(email + "_teach", teach)
                .putString(email + "_learn", learn)
                .apply();
    }

    public static String getTeachSkills(Context context) {
        String email = getCurrentEmail(context);

        return getPrefs(context).getString(
                email + "_teach",
                "No teaching skills added yet."
        );
    }

    public static String getLearnSkills(Context context) {
        String email = getCurrentEmail(context);

        return getPrefs(context).getString(
                email + "_learn",
                "No learning skills added yet."
        );
    }
}
