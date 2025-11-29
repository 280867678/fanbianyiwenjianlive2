package com.seven.movie.commonres.adapter;

import android.os.Parcelable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;
import java.util.ArrayList;
import java.util.List;

public class FragmentStateAdapter extends FragmentStatePagerAdapter {
    private FragmentManager fm;
    private List<Fragment> mFragments = new ArrayList();
    private String[] mTitles;

    public int getItemPosition(Object obj) {
        return -2;
    }

    public Parcelable saveState() {
        return null;
    }

    public FragmentStateAdapter(FragmentManager fragmentManager, List<Fragment> list, String[] strArr) {
        super(fragmentManager);
        this.mTitles = strArr;
        this.fm = fragmentManager;
        if (list != null) {
            this.mFragments.addAll(list);
        }
    }

    public void updateData(List<Fragment> list) {
        if (list != null) {
            this.mFragments.clear();
            this.mFragments.addAll(list);
        }
    }

    public void updateTitle(String[] strArr) {
        this.mTitles = strArr;
    }

    public Fragment getItem(int i) {
        return (Fragment) this.mFragments.get(i);
    }

    public CharSequence getPageTitle(int i) {
        return this.mTitles[i];
    }

    public String[] getTitles() {
        return this.mTitles;
    }

    public int getCount() {
        List list = this.mFragments;
        return list != null ? list.size() : 0;
    }
}
