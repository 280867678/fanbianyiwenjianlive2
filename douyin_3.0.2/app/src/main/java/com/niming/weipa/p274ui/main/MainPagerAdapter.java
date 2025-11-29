package com.niming.weipa.p274ui.main;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;
import java.util.List;

/* renamed from: com.niming.weipa.ui.main.a */
/* loaded from: classes2.dex */
public class MainPagerAdapter extends FragmentStatePagerAdapter {

    /* renamed from: e */
    private List<Fragment> f28161e;

    public MainPagerAdapter(FragmentManager gVar) {
        super(gVar);
    }

    public MainPagerAdapter(FragmentManager gVar, List<Fragment> list) {
        super(gVar);
        this.f28161e = list;
    }

    @Override // androidx.fragment.app.FragmentStatePagerAdapter
    /* renamed from: a */
    public Fragment mo6500a(int i) {
        return this.f28161e.get(i);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    /* renamed from: b */
    public int mo4051b() {
        return this.f28161e.size();
    }
}
