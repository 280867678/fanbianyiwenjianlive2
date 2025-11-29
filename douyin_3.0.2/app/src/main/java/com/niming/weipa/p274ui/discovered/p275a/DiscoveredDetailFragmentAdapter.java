package com.niming.weipa.p274ui.discovered.p275a;

import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;
import com.niming.weipa.base.AbstractC4808a;
import java.util.List;

/* renamed from: com.niming.weipa.ui.discovered.a.f */
/* loaded from: classes2.dex */
public class DiscoveredDetailFragmentAdapter extends FragmentStatePagerAdapter {

    /* renamed from: e */
    private List<String> f27151e;

    /* renamed from: f */
    private List<AbstractC4808a> f27152f;

    public DiscoveredDetailFragmentAdapter(FragmentManager gVar, List<String> list, List<AbstractC4808a> list2) {
        super(gVar);
        this.f27151e = list;
        this.f27152f = list2;
    }

    @Override // androidx.fragment.app.FragmentStatePagerAdapter
    /* renamed from: a */
    public Fragment mo6500a(int i) {
        return this.f27152f.get(i);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    /* renamed from: b */
    public int mo4051b() {
        return this.f27152f.size();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    @Nullable
    /* renamed from: c */
    public CharSequence mo7095c(int i) {
        return this.f27151e.get(i);
    }
}
