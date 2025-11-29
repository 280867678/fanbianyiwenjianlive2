package com.niming.weipa.p298ui.discovered.p301a;

import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;
import com.niming.weipa.base.AbstractC5212a;
import java.util.List;

/* renamed from: com.niming.weipa.ui.discovered.a.e */
/* loaded from: classes2.dex */
public class DiscoveredDetailFragmentAdapter extends FragmentStatePagerAdapter {

    /* renamed from: e */
    private List<String> f29471e;

    /* renamed from: f */
    private List<AbstractC5212a> f29472f;

    public DiscoveredDetailFragmentAdapter(FragmentManager gVar, List<String> list, List<AbstractC5212a> list2) {
        super(gVar);
        this.f29471e = list;
        this.f29472f = list2;
    }

    @Override // androidx.fragment.app.FragmentStatePagerAdapter
    /* renamed from: a */
    public Fragment mo6675a(int i) {
        return this.f29472f.get(i);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    /* renamed from: b */
    public int mo6275b() {
        return this.f29472f.size();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    @Nullable
    /* renamed from: c */
    public CharSequence mo6889c(int i) {
        return this.f29471e.get(i);
    }
}
