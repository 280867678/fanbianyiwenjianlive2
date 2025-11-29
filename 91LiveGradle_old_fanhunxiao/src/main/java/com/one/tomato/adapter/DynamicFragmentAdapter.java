package com.one.tomato.adapter;

import android.os.Parcelable;
import android.support.p002v4.app.Fragment;
import android.support.p002v4.app.FragmentManager;
import android.support.p002v4.app.FragmentStatePagerAdapter;
import android.view.ViewGroup;
import java.util.List;

public class DynamicFragmentAdapter extends FragmentStatePagerAdapter {
    private FragmentManager mFragmentManager;
    private List<Fragment> mFragments;
    private List<String> stringList;

    @Override // android.support.p002v4.app.FragmentStatePagerAdapter, android.support.p002v4.view.PagerAdapter
    public Parcelable saveState() {
        return null;
    }

    @Override // android.support.p002v4.app.FragmentStatePagerAdapter
    public Fragment getItem(int i) {
        return this.mFragments.get(i);
    }

    @Override // android.support.p002v4.view.PagerAdapter
    public int getCount() {
        return this.mFragments.size();
    }

    @Override // android.support.p002v4.view.PagerAdapter
    public CharSequence getPageTitle(int i) {
        return this.stringList.get(i);
    }

    @Override // android.support.p002v4.view.PagerAdapter
    public int getItemPosition(Object obj) {
        if (!((Fragment) obj).isAdded() || !this.mFragments.contains(obj)) {
            return -2;
        }
        return this.mFragments.indexOf(obj);
    }

    @Override // android.support.p002v4.app.FragmentStatePagerAdapter, android.support.p002v4.view.PagerAdapter
    public Object instantiateItem(ViewGroup viewGroup, int i) {
        Fragment fragment = (Fragment) super.instantiateItem(viewGroup, i);
        Fragment fragment2 = this.mFragments.get(i);
        if (fragment == fragment2) {
            return fragment;
        }
        this.mFragmentManager.beginTransaction().add(viewGroup.getId(), fragment2).commitNowAllowingStateLoss();
        return fragment2;
    }

    @Override // android.support.p002v4.app.FragmentStatePagerAdapter, android.support.p002v4.view.PagerAdapter
    public void destroyItem(ViewGroup viewGroup, int i, Object obj) {
        Fragment fragment = (Fragment) obj;
        if (this.mFragments.contains(fragment)) {
            super.destroyItem(viewGroup, i, (Object) fragment);
        } else {
            this.mFragmentManager.beginTransaction().remove(fragment).commitNowAllowingStateLoss();
        }
    }
}
