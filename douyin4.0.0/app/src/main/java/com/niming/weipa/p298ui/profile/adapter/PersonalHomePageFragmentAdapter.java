package com.niming.weipa.p298ui.profile.adapter;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;
import com.niming.weipa.base.AbstractC5212a;
import java.util.List;

/* renamed from: com.niming.weipa.ui.profile.adapter.h */
/* loaded from: classes2.dex */
public class PersonalHomePageFragmentAdapter extends FragmentStatePagerAdapter {

    /* renamed from: e */
    private List<AbstractC5212a> f31330e;

    public PersonalHomePageFragmentAdapter(FragmentManager gVar, List<AbstractC5212a> list) {
        super(gVar);
        this.f31330e = list;
    }

    @Override // androidx.fragment.app.FragmentStatePagerAdapter
    /* renamed from: a */
    public Fragment mo6675a(int i) {
        return this.f31330e.get(i);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    /* renamed from: b */
    public int mo6275b() {
        return this.f31330e.size();
    }
}
