package com.example.studyhubproject;

import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.content.ContextCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.Fragment;

import com.example.studyhubproject.fragment.contactus;
import com.example.studyhubproject.fragment.DocumentsFragment;
import com.example.studyhubproject.fragment.feedback;
import com.example.studyhubproject.fragment.home;
import com.example.studyhubproject.fragment.privacy_policy;
import com.example.studyhubproject.fragment.profile;
import com.example.studyhubproject.fragment.SettingsFragment;
import com.example.studyhubproject.fragment.share;
import com.example.studyhubproject.fragment.signout;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.navigation.NavigationView;

public class Dashboard extends AppCompatActivity {

    private DrawerLayout drawerLayout;
    private Toolbar toolbar;
    private BottomNavigationView bottomNavigationView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        // ---------- Toolbar ----------
        toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        // ---------- Drawer ----------
        drawerLayout = findViewById(R.id.drawerLayout);
        NavigationView navigationView = findViewById(R.id.navigation);
        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(
                this, drawerLayout, toolbar, R.string.open_drawer, R.string.close_drawer);

        // FIX: getColor deprecated → use ContextCompat
        toggle.getDrawerArrowDrawable().setColor(
                ContextCompat.getColor(this, R.color.white)
        );

        drawerLayout.addDrawerListener(toggle);
        toggle.syncState();

        navigationView.setNavigationItemSelectedListener(item -> {
            int itemId = item.getItemId();
            if (itemId == R.id.contactus) {
                loadFragment(new contactus());
            } else if (itemId == R.id.feedback) {
                loadFragment(new feedback());
            } else if (itemId == R.id.share) {
                loadFragment(new share());
            } else if (itemId == R.id.nav_settings) {
                loadFragment(new SettingsFragment());
            } else if (itemId == R.id.signout) {
                loadFragment(new signout());
            } else if (itemId == R.id.privacy_policy) {
                loadFragment(new privacy_policy());
            }
            drawerLayout.closeDrawers();
            return true;
        });

        // ---------- Bottom Navigation ----------
        bottomNavigationView = findViewById(R.id.bottom_navigation);

        // FIX: setOnNavigationItemSelectedListener deprecated → use setOnItemSelectedListener
        bottomNavigationView.setOnItemSelectedListener(item -> {
            int itemId = item.getItemId();
            if (itemId == R.id.nav_home) {
                loadFragment(new home());
                return true;
            } else if (itemId == R.id.nav_doc) {
                loadFragment(new DocumentsFragment());
                return true;
            } else if (itemId == R.id.profile) {
                loadFragment(new profile());
                return true;
            }
            return false;
        });

        // ---------- Default Fragment ----------
        if (savedInstanceState == null) {
            loadFragment(new home());
            bottomNavigationView.setSelectedItemId(R.id.nav_home);
        }
    }

    // ---------- Control Toolbar and Bottom Navigation Visibility ----------
    private void setToolbarAndBottomNavVisibility(boolean isVisible) {
        if (toolbar != null) {
            toolbar.setVisibility(isVisible ? View.VISIBLE : View.GONE);
        }
        if (bottomNavigationView != null) {
            bottomNavigationView.setVisibility(isVisible ? View.VISIBLE : View.GONE);
        }
    }

    // ---------- Load Fragment & Handle Visibility ----------
    public void loadFragment(Fragment fragment) {
        setToolbarAndBottomNavVisibility(!(fragment instanceof feedback) &&
                !(fragment instanceof contactus) &&
                !(fragment instanceof SettingsFragment) &&
                !(fragment instanceof share) &&
                !(fragment instanceof privacy_policy) &&
                !(fragment instanceof signout));

        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragment_container, fragment)
                //.addToBackStack(null)
                .commit();
    }
}
