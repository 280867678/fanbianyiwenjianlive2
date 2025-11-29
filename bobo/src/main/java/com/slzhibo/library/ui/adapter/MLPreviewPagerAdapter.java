package com.slzhibo.library.ui.adapter;

import android.support.v4.app.FragmentManager;
import android.support.v4.app.FragmentPagerAdapter;
import com.slzhibo.library.base.BaseFragment;
import java.util.List;

public class MLPreviewPagerAdapter extends FragmentPagerAdapter {
    private List<BaseFragment> mFragments;

    public MLPreviewPagerAdapter(List<BaseFragment> list, FragmentManager fragmentManager) {
        super(fragmentManager);
        this.mFragments = list;
    }

    @Override // android.support.v4.app.FragmentPagerAdapter
    public BaseFragment getItem(int i) {
        return this.mFragments.get(i);
    }

    @Override // android.support.v4.view.PagerAdapter
    public int getCount() {
        return this.mFragments.size();
    }
}
