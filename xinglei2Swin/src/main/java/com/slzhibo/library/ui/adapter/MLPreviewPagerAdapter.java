package com.slzhibo.library.ui.adapter;

import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import com.slzhibo.library.base.BaseFragment;
import java.util.List;

public class MLPreviewPagerAdapter extends FragmentPagerAdapter {
    private List<BaseFragment> mFragments;

    public MLPreviewPagerAdapter(List<BaseFragment> list, FragmentManager fragmentManager) {
        super(fragmentManager);
        this.mFragments = list;
    }

    public BaseFragment getItem(int i) {
        return (BaseFragment) this.mFragments.get(i);
    }

    public int getCount() {
        return this.mFragments.size();
    }
}
