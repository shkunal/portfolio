package com.android.portfolio;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;

public class SectionsPagerAdapter extends FragmentPagerAdapter {

    public SectionsPagerAdapter(@NonNull FragmentManager fm) {
        super(fm, BEHAVIOR_RESUME_ONLY_CURRENT_FRAGMENT);
    }

    @NonNull
    @Override
    public Fragment getItem(int position) {
        switch (position) {
            case 1:
                return new ProjectFragment(); // Show Portfolio (ProjectFragment) on index 1
            default:
                return PlaceholderFragment.newInstance(); // Placeholder for other tabs
        }
    }

    @Override
    public int getCount() {
        return 4; // Project, Saved, Shared, Achievement
    }
}
