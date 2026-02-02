package site.hrebenchukM.linkedin.ui.main;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.bottomnavigation.BottomNavigationView;

import site.hrebenchukM.linkedin.R;
import site.hrebenchukM.linkedin.ui.main.fragments.*;
import site.hrebenchukM.linkedin.ui.main.fragments.home.HomeFragment;


public class MainActivity extends AppCompatActivity {

    private MaterialToolbar toolbar;
    private BottomNavigationView bottomNav;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        bottomNav = findViewById(R.id.bottom_nav);

        // стартовый экран
        if (savedInstanceState == null) {
            openFragment(new HomeFragment(), "Home");
            bottomNav.setSelectedItemId(R.id.nav_home);
        }

        bottomNav.setOnItemSelectedListener(item -> {

            int id = item.getItemId();

            if (id == R.id.nav_home) {
                openFragment(new HomeFragment(), "Home");
                return true;
            }
            if (id == R.id.nav_network) {
                openFragment(new NetworkFragment(), "Network");
                return true;
            }
            if (id == R.id.nav_jobs) {
                openFragment(new JobsFragment(), "Vacancies");
                return true;
            }
            if (id == R.id.nav_messages) {
                openFragment(new MessagesFragment(), "Messages");
                return true;
            }
            if (id == R.id.nav_notifications) {
                openFragment(new NotificationsFragment(), "Notifications");
                return true;
            }
            if (id == R.id.nav_profile) {
                openFragment(new ProfileFragment(), "Profile");
                return true;
            }

            return false;
        });
    }

    private void openFragment(Fragment fragment, String title) {
        toolbar.setTitle(title);
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragment_container, fragment)
                .commit();
    }
    @Override
    public boolean onCreateOptionsMenu(android.view.Menu menu) {
        getMenuInflater().inflate(R.menu.menu_top, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(android.view.MenuItem item) {

        if (item.getItemId() == R.id.action_logout) {
            showLogoutDialog();
            return true;
        }

        return super.onOptionsItemSelected(item);
    }
    private void showLogoutDialog() {

        new androidx.appcompat.app.AlertDialog.Builder(this)
                .setTitle("Logout")
                .setMessage("Are you sure you want to log out?")
                .setPositiveButton("Yes", (dialog, which) -> doLogout())
                .setNegativeButton("Cancel", null)
                .show();
    }
    private void doLogout() {
        site.hrebenchukM.linkedin.util.TokenStorage.clear(this);

        startActivity(
                new android.content.Intent(
                        this,
                        site.hrebenchukM.linkedin.ui.auth.LoginActivity.class
                )
        );
        finish();
    }

}
