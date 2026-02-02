package site.hrebenchukM.linkedin.util;

import android.content.Context;
import android.content.SharedPreferences;

public class TokenStorage {

    private static final String PREFS_NAME = "auth_prefs";
    private static final String KEY_TOKEN = "jwt_token";

    private TokenStorage() {
        // utility class
    }

    public static void save(Context context, String token) {
        SharedPreferences sp =
                context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);

        sp.edit()
                .putString(KEY_TOKEN, token)
                .apply();
    }

    public static String get(Context context) {
        SharedPreferences sp =
                context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);

        return sp.getString(KEY_TOKEN, null);
    }

    public static void clear(Context context) {
        SharedPreferences sp =
                context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);

        sp.edit()
                .remove(KEY_TOKEN)
                .apply();
    }
}
