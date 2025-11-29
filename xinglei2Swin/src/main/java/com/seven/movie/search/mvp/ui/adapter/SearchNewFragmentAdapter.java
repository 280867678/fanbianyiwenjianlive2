package com.seven.movie.search.mvp.ui.adapter;

import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;
import java.util.List;
import org.jetbrains.annotations.NotNull;

public class SearchNewFragmentAdapter extends FragmentStatePagerAdapter {
    private String content;
    private List<Fragment> mFragmentList;
    private List<String> mTitles;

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

    @NotNull
    public Fragment getItem(int i) {
        return (Fragment) this.mFragmentList.get(i);
    }

    @NotNull
    public Object instantiateItem(@NotNull ViewGroup viewGroup, int i) {
        Fragment fragment = (Fragment) super.instantiateItem(viewGroup, i);
        fragment.getArguments().putString("keyWord", this.content);
        return fragment;
    }
}
