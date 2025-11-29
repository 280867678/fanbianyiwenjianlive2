package com.flyco.tablayout;

import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import java.util.ArrayList;

class SlidingTabLayout$InnerPagerAdapter extends FragmentPagerAdapter {
    private ArrayList<Fragment> fragments = new ArrayList();
    final /* synthetic */ SlidingTabLayout this$0;
    private String[] titles;

    public void destroyItem(ViewGroup viewGroup, int i, Object obj) {
    }

    public int getItemPosition(Object obj) {
        return -2;
    }

    public SlidingTabLayout$InnerPagerAdapter(SlidingTabLayout slidingTabLayout, FragmentManager fragmentManager, ArrayList<Fragment> arrayList, String[] strArr) {
        this.this$0 = slidingTabLayout;
        super(fragmentManager);
        this.fragments = arrayList;
        this.titles = strArr;
    }

    public int getCount() {
        return this.fragments.size();
    }

    public CharSequence getPageTitle(int i) {
        return this.titles[i];
    }

    public Fragment getItem(int i) {
        return (Fragment) this.fragments.get(i);
    }
}
