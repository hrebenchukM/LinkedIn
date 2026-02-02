package site.hrebenchukM.linkedin.util;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.OpenableColumns;

import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;

public class FileUtil {

    private static final String BASE_FILE_URL =
            "http://192.168.1.2:8080/JavaWeb222/file/";

    // ===== URL для загрузки картинок =====
    public static String fileUrl(String name) {
        if (name == null || name.isBlank()) return null;
        return BASE_FILE_URL + name;
    }

    // ===== URI → File (для POST /post) =====
    public static File fromUri(Context context, Uri uri) {

        try {
            InputStream input =
                    context.getContentResolver().openInputStream(uri);

            String fileName = getFileName(context, uri);
            File tempFile = new File(context.getCacheDir(), fileName);

            FileOutputStream output = new FileOutputStream(tempFile);

            byte[] buffer = new byte[4096];
            int read;

            while ((read = input.read(buffer)) != -1) {
                output.write(buffer, 0, read);
            }

            output.flush();
            output.close();
            input.close();

            return tempFile;
        }
        catch (Exception e) {
            throw new RuntimeException("Failed to read file from URI", e);
        }
    }

    private static String getFileName(Context context, Uri uri) {

        String result = "upload.jpg";

        if ("content".equals(uri.getScheme())) {
            try (Cursor cursor = context.getContentResolver()
                    .query(uri, null, null, null, null)) {

                if (cursor != null && cursor.moveToFirst()) {
                    int idx = cursor.getColumnIndex(
                            OpenableColumns.DISPLAY_NAME
                    );
                    if (idx >= 0) {
                        result = cursor.getString(idx);
                    }
                }
            }
        }

        return result;
    }
}
