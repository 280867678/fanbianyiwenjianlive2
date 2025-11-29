package com.slzhibo.library.p018ui.adapter;

import android.support.p001v4.app.FragmentManager;
import android.support.p001v4.app.FragmentStatePagerAdapter;
import com.slzhibo.library.base.BaseFragment;
import java.util.List;

/* renamed from: com.slzhibo.library.ui.adapter.MenuTabAdapter */
/* loaded from: classes2.dex */
public class MenuTabAdapter extends FragmentStatePagerAdapter {

    /* renamed from: a */
    public List<BaseFragment> f5689a;

    /* renamed from: b */
    public List<String> f5690b;

    public MenuTabAdapter(List<BaseFragment> list, List<String> list2, FragmentManager fragmentManager) {
        super(fragmentManager);
        this.f5689a = list;
        this.f5690b = list2;
    }

    @Override // android.support.p001v4.view.PagerAdapter
    public int getCount() {
        return this.f5689a.size();
    }

    @Override // android.support.p001v4.view.PagerAdapter
    public CharSequence getPageTitle(int i) {
        return this.f5690b.get(i);
    }

    @Override // android.support.p001v4.app.FragmentStatePagerAdapter
    public BaseFragment getItem(int i) {
        return this.f5689a.get(i);
    }
}
