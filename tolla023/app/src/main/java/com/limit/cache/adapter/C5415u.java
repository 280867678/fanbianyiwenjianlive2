package com.limit.cache.adapter;

import androidx.fragment.app.AbstractC0557j;
import androidx.fragment.app.AbstractC0577p;
import androidx.fragment.app.Fragment;
import java.util.List;
import p426f.p440x.p442c.C7603l;

/* renamed from: com.limit.cache.adapter.u */
/* loaded from: classes.dex */
public final class C5415u extends AbstractC0577p {

    /* renamed from: j */
    private final List<Fragment> f23020j;

    /* renamed from: k */
    private final List<String> f23021k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C5415u(AbstractC0557j abstractC0557j, List<? extends Fragment> list, List<String> list2) {
        super(abstractC0557j);
        C7603l.m1980e(abstractC0557j, "fm");
        C7603l.m1980e(list2, "titles");
        this.f23020j = list;
        this.f23021k = list2;
    }

    @Override // androidx.viewpager.widget.AbstractC0842a
    /* renamed from: e */
    public int mo4974e() {
        List<Fragment> list = this.f23020j;
        Integer valueOf = list == null ? null : Integer.valueOf(list.size());
        C7603l.m1982c(valueOf);
        return valueOf.intValue();
    }

    @Override // androidx.viewpager.widget.AbstractC0842a
    /* renamed from: f */
    public int mo4973f(Object obj) {
        C7603l.m1980e(obj, "object");
        return -2;
    }

    @Override // androidx.viewpager.widget.AbstractC0842a
    /* renamed from: g */
    public CharSequence mo5493g(int i) {
        return this.f23021k.get(i);
    }

    @Override // androidx.fragment.app.AbstractC0577p
    /* renamed from: v */
    public Fragment mo5492v(int i) {
        List<Fragment> list = this.f23020j;
        Fragment fragment = list == null ? null : list.get(i);
        C7603l.m1982c(fragment);
        return fragment;
    }
}
