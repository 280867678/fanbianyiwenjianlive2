package com.seven.movie.search.mvp.p101ui.adapter;

import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* renamed from: com.seven.movie.search.mvp.ui.adapter.SearchNewFragmentAdapter */
/* loaded from: classes3.dex */
public class SearchNewFragmentAdapter extends FragmentStatePagerAdapter {
    private String content;
    private List<Fragment> mFragmentList;
    private List<String> mTitles;

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getItemPosition(Object obj) {
        return -2;
    }

    public SearchNewFragmentAdapter(FragmentManager fragmentManager, List<Fragment> list, List<String> list2, String str) {
        super(fragmentManager);
        this.mFragmentList = list;
        this.mTitles = list2;
        this.content = str;
    }

    public SearchNewFragmentAdapter(FragmentManager fragmentManager, List<Fragment> list) {
        super(fragmentManager);
        this.mFragmentList = list;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public CharSequence getPageTitle(int i) {
        List<String> list = this.mTitles;
        if (list == null || list.size() == 0) {
            return null;
        }
        return this.mTitles.get(i);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        List<Fragment> list = this.mFragmentList;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // androidx.fragment.app.FragmentStatePagerAdapter
    @NotNull
    public Fragment getItem(int i) {
        return this.mFragmentList.get(i);
    }

    @Override // androidx.fragment.app.FragmentStatePagerAdapter, androidx.viewpager.widget.PagerAdapter
    @NotNull
    public Object instantiateItem(@NotNull ViewGroup viewGroup, int i) {
        Fragment fragment = (Fragment) super.instantiateItem(viewGroup, i);
        fragment.getArguments().putString("keyWord", this.content);
        return fragment;
    }
}
