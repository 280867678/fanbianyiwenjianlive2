package com.jess.arms.base;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;
import java.util.List;

public class AdapterViewPager extends FragmentStatePagerAdapter {
    private List<Fragment> mList;
    private CharSequence[] mTitles;

    public AdapterViewPager(FragmentManager fragmentManager, List<Fragment> list) {
        super(fragmentManager);
        this.mList = list;
    }

    public AdapterViewPager(FragmentManager fragmentManager, List<Fragment> list, CharSequence[] charSequenceArr) {
        super(fragmentManager);
        this.mList = list;
        this.mTitles = charSequenceArr;
    }

    public Fragment getItem(int i) {
        return (Fragment) this.mList.get(i);
    }

    public CharSequence getPageTitle(int i) {
        CharSequence[] charSequenceArr = this.mTitles;
        if (charSequenceArr == null || i >= charSequenceArr.length) {
            return super.getPageTitle(i);
        }
        return charSequenceArr[i];
    }

    public int getCount() {
        return this.mList.size();
    }
}
