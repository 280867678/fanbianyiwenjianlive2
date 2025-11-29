package com.slzhibo.library.p115ui.adapter;

import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;
import com.slzhibo.library.base.BaseFragment;
import java.util.List;

/* renamed from: com.slzhibo.library.ui.adapter.MenuTabAdapter */
/* loaded from: classes10.dex */
public class MenuTabAdapter extends FragmentStatePagerAdapter {
    private List<String> entityList;
    private List<BaseFragment> mFragments;

    public MenuTabAdapter(List<BaseFragment> list, List<String> list2, FragmentManager fragmentManager) {
        super(fragmentManager);
        this.mFragments = list;
        this.entityList = list2;
    }

    @Override // androidx.fragment.app.FragmentStatePagerAdapter
    public BaseFragment getItem(int i) {
        return this.mFragments.get(i);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        return this.mFragments.size();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public CharSequence getPageTitle(int i) {
        return this.entityList.get(i);
    }
}
