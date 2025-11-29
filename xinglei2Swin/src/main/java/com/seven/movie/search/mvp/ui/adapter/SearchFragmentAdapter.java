package com.seven.movie.search.mvp.ui.adapter;

import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;
import java.util.List;

public class SearchFragmentAdapter extends FragmentStatePagerAdapter {
    private List<Fragment> mFragments;
    private String[] mTitles;

    public int getItemPosition(Object obj) {
        return -2;
    }

    public SearchFragmentAdapter(FragmentManager fragmentManager, List<Fragment> list) {
        super(fragmentManager);
        this.mFragments = list;
    }

    public SearchFragmentAdapter(FragmentManager fragmentManager, List<Fragment> list, String[] strArr) {
        super(fragmentManager);
        this.mFragments = list;
        this.mTitles = strArr;
    }

    public Fragment getItem(int i) {
        return (Fragment) this.mFragments.get(i);
    }

    public int getCount() {
        List list = this.mFragments;
        return list != null ? list.size() : 0;
    }

    @Nullable
    public CharSequence getPageTitle(int i) {
        String[] strArr = this.mTitles;
        if (strArr.length > 0) {
            return strArr[i];
        }
        return super.getPageTitle(i);
    }
}
