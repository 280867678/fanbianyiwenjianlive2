package com.niming.weipa.p298ui.main;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;
import java.util.List;

/* renamed from: com.niming.weipa.ui.main.a */
/* loaded from: classes2.dex */
public class MainPagerAdapter extends FragmentStatePagerAdapter {

    /* renamed from: e */
    private List<Fragment> f31161e;

    public MainPagerAdapter(FragmentManager gVar) {
        super(gVar);
    }

    public MainPagerAdapter(FragmentManager gVar, List<Fragment> list) {
        super(gVar);
        this.f31161e = list;
    }

    @Override // androidx.fragment.app.FragmentStatePagerAdapter
    /* renamed from: a */
    public Fragment mo6675a(int i) {
        return this.f31161e.get(i);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    /* renamed from: b */
    public int mo6275b() {
        return this.f31161e.size();
    }
}
