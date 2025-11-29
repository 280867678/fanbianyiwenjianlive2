package com.seven.movie.commonres.adapter;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import java.util.List;

public class NormalFragmentAdapter extends FragmentPagerAdapter {
    private List<Fragment> mFragmentList;
    private List<String> mTitles;

    public NormalFragmentAdapter(FragmentManager fragmentManager, List<Fragment> list, List<String> list2) {
        super(fragmentManager);
        this.mFragmentList = list;
        this.mTitles = list2;
    }

    public NormalFragmentAdapter(FragmentManager fragmentManager, List<Fragment> list) {
        super(fragmentManager);
        this.mFragmentList = list;
    }

    public void setmTitles(List<String> list) {
        this.mTitles = list;
    }

    public Fragment getItem(int i) {
        return (Fragment) this.mFragmentList.get(i);
    }

    public CharSequence getPageTitle(int i) {
        List list = this.mTitles;
        if (list != null) {
            if (list.size() != 0) {
                return (CharSequence) this.mTitles.get(i);
            }
        }
        return 0;
    }

    public int getCount() {
        List list = this.mFragmentList;
        return list != null ? list.size() : 0;
    }
}
