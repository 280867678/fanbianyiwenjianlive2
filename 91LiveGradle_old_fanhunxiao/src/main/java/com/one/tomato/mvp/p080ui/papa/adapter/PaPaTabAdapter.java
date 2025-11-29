package com.one.tomato.mvp.p080ui.papa.adapter;

import android.support.p002v4.app.Fragment;
import android.support.p002v4.app.FragmentManager;
import android.support.p002v4.app.FragmentPagerAdapter;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.one.tomato.mvp.ui.papa.adapter.PaPaTabAdapter */
/* compiled from: PaPaTabAdapter.kt */
public final class PaPaTabAdapter extends FragmentPagerAdapter {
    private List<Fragment> fragmentList = new ArrayList();
    private List<String> stringList = new ArrayList();

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public PaPaTabAdapter(FragmentManager fragmentManager, List<Fragment> list, List<String> list2) {
        super(fragmentManager);
        Intrinsics.checkParameterIsNotNull(list, "fragmentList");
        Intrinsics.checkParameterIsNotNull(list2, "stringList");
        this.stringList = list2;
        this.fragmentList = list;
    }

    @Override // android.support.p002v4.app.FragmentPagerAdapter
    public Fragment getItem(int i) {
        return this.fragmentList.get(i);
    }

    @Override // android.support.p002v4.view.PagerAdapter
    public int getCount() {
        return this.fragmentList.size();
    }

    @Override // android.support.p002v4.view.PagerAdapter
    public CharSequence getPageTitle(int i) {
        return this.stringList.get(i);
    }
}
