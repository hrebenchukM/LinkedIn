package site.hrebenchukM.linkedin.api;

import android.content.Context;

import java.io.IOException;

import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import site.hrebenchukM.linkedin.util.TokenStorage;

public class AuthInterceptor implements Interceptor {

    private final Context context;

    public AuthInterceptor(Context context) {
        this.context = context.getApplicationContext();
    }

    @Override
    public Response intercept(Chain chain) throws IOException {

        Request original = chain.request();
        String token = TokenStorage.get(context);

        // если токена нет — отправляем запрос как есть
        if (token == null) {
            return chain.proceed(original);
        }

        Request request = original.newBuilder()
                .addHeader("Authorization", "Bearer " + token)
                .build();

        return chain.proceed(request);
    }
}
