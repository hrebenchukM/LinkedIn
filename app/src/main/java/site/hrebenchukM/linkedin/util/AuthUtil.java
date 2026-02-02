package site.hrebenchukM.linkedin.util;

import android.util.Base64;

public class AuthUtil {

    private AuthUtil() {
        // utility class
    }

    public static String basic(String login, String password) {
        String credentials = login + ":" + password;
        String encoded = Base64.encodeToString(
                credentials.getBytes(),
                Base64.NO_WRAP
        );
        return "Basic " + encoded;
    }
}
