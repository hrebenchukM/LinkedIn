package site.hrebenchukM.linkedin.ui.auth;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import retrofit2.Call;
import retrofit2.Response;

import site.hrebenchukM.linkedin.R;
import site.hrebenchukM.linkedin.api.ApiClient;
import site.hrebenchukM.linkedin.api.UserApi;
import site.hrebenchukM.linkedin.model.RestResponse;
import site.hrebenchukM.linkedin.ui.main.MainActivity;
import site.hrebenchukM.linkedin.util.AuthUtil;
import site.hrebenchukM.linkedin.util.TokenStorage;

public class LoginActivity extends AppCompatActivity {

    private EditText etLogin;
    private EditText etPassword;
    private ProgressBar progress;

    private UserApi userApi;

    private ExecutorService executor;
    private Handler mainHandler;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // якщо токен уже збережений — одразу в MainActivity
        if (TokenStorage.get(this) != null) {
            openMain();
            return;
        }

        setContentView(R.layout.activity_login);

        etLogin = findViewById(R.id.etLogin);
        etPassword = findViewById(R.id.etPassword);
        Button btnLogin = findViewById(R.id.btnLogin);
        progress = findViewById(R.id.progress);

        userApi = ApiClient.get(this).create(UserApi.class);

        executor = Executors.newSingleThreadExecutor();
        mainHandler = new Handler(Looper.getMainLooper());

        btnLogin.setOnClickListener(v -> tryLogin());
    }

    private void tryLogin() {
        String login = etLogin.getText().toString().trim();
        String pass = etPassword.getText().toString().trim();

        if (login.isEmpty() || pass.isEmpty()) {
            Toast.makeText(this,
                    "Enter login and password",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        progress.setVisibility(View.VISIBLE);

        String basic = AuthUtil.basic(login, pass);

        executor.execute(() -> {
            try {
                Call<RestResponse<String>> call =
                        userApi.login(basic);

                Response<RestResponse<String>> response =
                        call.execute();

                mainHandler.post(() -> {
                    progress.setVisibility(View.GONE);

                    if (!response.isSuccessful() || response.body() == null) {
                        Toast.makeText(
                                LoginActivity.this,
                                "Server error",
                                Toast.LENGTH_LONG
                        ).show();
                        return;
                    }

                    RestResponse<String> rest = response.body();

                    if (!rest.status.isOk) {
                        Toast.makeText(
                                LoginActivity.this,
                                "Login failed",
                                Toast.LENGTH_LONG
                        ).show();
                        return;
                    }

                    // зберігаємо JWT
                    TokenStorage.save(LoginActivity.this, rest.data);
                    openMain();
                });

            } catch (Exception e) {
                mainHandler.post(() -> {
                    progress.setVisibility(View.GONE);
                    Toast.makeText(
                            LoginActivity.this,
                            "Network error",
                            Toast.LENGTH_LONG
                    ).show();
                });
            }
        });
    }

    private void openMain() {
        startActivity(new Intent(this, MainActivity.class));
        finish();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (executor != null) {
            executor.shutdown();
        }
    }
}
