package com.seven.movie.commonres.adapter;

import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import androidx.fragment.app.FragmentTransaction;
import java.util.List;

/* loaded from: classes10.dex */
public class HistoryFragmentAdapter extends FragmentPagerAdapter {
    private boolean canReplace;

    /* renamed from: fm */
    private FragmentManager f1885fm;
    private List<Fragment> mFragments;
    private String[] mTitles;
    private int position = 0;
    private Fragment replaceFragment;

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getItemPosition(@NonNull Object obj) {
        return -2;
    }

    public HistoryFragmentAdapter(FragmentManager fragmentManager, List<Fragment> list, String[] strArr) {
        super(fragmentManager);
        this.mFragments = list;
        this.mTitles = strArr;
        this.f1885fm = fragmentManager;
    }

    @Override // androidx.fragment.app.FragmentPagerAdapter
    public Fragment getItem(int i) {
        return this.mFragments.get(i);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public CharSequence getPageTitle(int i) {
        return this.mTitles[i];
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        List<Fragment> list = this.mFragments;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    public void setReplaceFragment(int i, Fragment fragment) {
        if (i >= 0 && i < this.mFragments.size()) {
            this.replaceFragment = fragment;
            this.position = i;
            this.canReplace = true;
            notifyDataSetChanged();
        }
    }

    @Override // androidx.fragment.app.FragmentPagerAdapter, androidx.viewpager.widget.PagerAdapter
    @NonNull
    public Object instantiateItem(@NonNull ViewGroup viewGroup, int i) {
        Fragment fragment = (Fragment) super.instantiateItem(viewGroup, i);
        String tag = fragment.getTag();
        if (!this.canReplace || this.position != i) {
            return fragment;
        }
        FragmentTransaction beginTransaction = this.f1885fm.beginTransaction();
        beginTransaction.remove(fragment);
        Fragment fragment2 = this.replaceFragment;
        beginTransaction.add(viewGroup.getId(), fragment2, tag);
        beginTransaction.attach(fragment2);
        beginTransaction.commit();
        this.canReplace = false;
        return fragment2;
    }
}
