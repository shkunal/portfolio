package com.android.portfolio;

import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.viewpager.widget.ViewPager;

import com.google.android.material.tabs.TabLayout;

public class MainActivity extends AppCompatActivity {

    private ViewPager viewPager;
    private TabLayout tabLayout;
    private SectionsPagerAdapter sectionsPagerAdapter;

    // Bottom nav items
    private LinearLayout navHome, navPortfolio, navInput, navProfile;
    private int colorActive, colorInactive;
    private int selectedIndex = 1; // Portfolio default

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        colorActive = ContextCompat.getColor(this, R.color.orange);
        colorInactive = ContextCompat.getColor(this, R.color.text_secondary);

        viewPager = findViewById(R.id.view_pager);
        tabLayout = findViewById(R.id.tab_layout);

        // Set up adapter (make sure your adapter handles all fragments properly)
        sectionsPagerAdapter = new SectionsPagerAdapter(getSupportFragmentManager());
        viewPager.setAdapter(sectionsPagerAdapter);
        tabLayout.setupWithViewPager(viewPager);

        // Set tab titles (for Portfolio only)
        tabLayout.getTabAt(0).setText("Project");
        tabLayout.getTabAt(1).setText("Saved");
        tabLayout.getTabAt(2).setText("Shared");
        tabLayout.getTabAt(3).setText("Achievement");

        // Bottom nav items
        navHome = findViewById(R.id.nav_home);
        navPortfolio = findViewById(R.id.nav_portfolio);
        navInput = findViewById(R.id.nav_input);
        navProfile = findViewById(R.id.nav_profile);

        setupBottomNav();
        updateBottomSelection(selectedIndex);
    }

    private void setupBottomNav() {
        setupNavClick(navHome, 0);
        setupNavClick(navPortfolio, 1);
        setupNavClick(navInput, 2);
        setupNavClick(navProfile, 3);
        viewPager.setCurrentItem(selectedIndex, false);

    }

    private void setupNavClick(LinearLayout navItem, int index) {
        navItem.setOrientation(LinearLayout.VERTICAL);
        navItem.setGravity(Gravity.CENTER);

        navItem.setOnClickListener(v -> {
            selectedIndex = index;
            updateBottomSelection(selectedIndex);
            viewPager.setCurrentItem(index, true); // switch pages
        });
    }

    private void updateBottomSelection(int selected) {
        LinearLayout[] all = new LinearLayout[]{navHome, navPortfolio, navInput, navProfile};

        for (int i = 0; i < all.length; i++) {
            LinearLayout c = all[i];
            ImageView iv = (ImageView) c.getChildAt(0);
            TextView tv = (TextView) c.getChildAt(1);

            if (i == selected) {
                iv.setColorFilter(colorActive);
                tv.setTextColor(colorActive);
            } else {
                iv.setColorFilter(colorInactive);
                tv.setTextColor(colorInactive);
            }
        }
    }
}
