package com.seven.movie.commonres.adapter;

import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import java.util.List;

public class HistoryFragmentAdapter extends FragmentPagerAdapter {
    private boolean canReplace;
    private FragmentManager fm;
    private List<Fragment> mFragments;
    private String[] mTitles;
    private int position = 0;
    private Fragment replaceFragment;

    public int getItemPosition(@NonNull Object obj) {
        return -2;
    }

    public HistoryFragmentAdapter(FragmentManager fragmentManager, List<Fragment> list, String[] strArr) {
        super(fragmentManager);
        this.mFragments = list;
        this.mTitles = strArr;
        this.fm = fragmentManager;
    }

    public Fragment getItem(int i) {
        return (Fragment) this.mFragments.get(i);
    }

    public CharSequence getPageTitle(int i) {
        return this.mTitles[i];
    }

    public int getCount() {
        List list = this.mFragments;
        return list != null ? list.size() : 0;
    }

    public void setReplaceFragment(int i, Fragment fragment) {
        if (i >= 0 && i < this.mFragments.size()) {
            this.replaceFragment = fragment;
            this.position = i;
            this.canReplace = true;
            notifyDataSetChanged();
        }
    }

    @NonNull
    public Object instantiateItem(@NonNull ViewGroup viewGroup, int i) {
        Fragment fragment = (Fragment) super.instantiateItem(viewGroup, i);
        String tag = fragment.getTag();
        if (!this.canReplace || this.position != i) {
            return fragment;
        }
        i = this.fm.beginTransaction();
        i.remove(fragment);
        fragment = this.replaceFragment;
        i.add(viewGroup.getId(), fragment, tag);
        i.attach(fragment);
        i.commit();
        this.canReplace = null;
        return fragment;
    }
}
