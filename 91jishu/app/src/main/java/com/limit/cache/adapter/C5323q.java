package com.limit.cache.adapter;

import androidx.fragment.app.AbstractC0557j;
import androidx.fragment.app.AbstractC0577p;
import androidx.fragment.app.Fragment;
import java.util.List;
import p421f.p435x.p437c.C7261l;

/* renamed from: com.limit.cache.adapter.q */
/* loaded from: classes.dex */
public final class C5323q extends AbstractC0577p {

    /* renamed from: j */
    private final List<Fragment> f22774j;

    /* renamed from: k */
    private final List<String> f22775k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C5323q(AbstractC0557j abstractC0557j, List<? extends Fragment> list, List<String> list2) {
        super(abstractC0557j);
        C7261l.m1863e(abstractC0557j, "fm");
        C7261l.m1863e(list2, "titles");
        this.f22774j = list;
        this.f22775k = list2;
    }

    @Override // androidx.viewpager.widget.AbstractC0834a
    /* renamed from: e */
    public int mo4847e() {
        List<Fragment> list = this.f22774j;
        Integer valueOf = list == null ? null : Integer.valueOf(list.size());
        C7261l.m1865c(valueOf);
        return valueOf.intValue();
    }

    @Override // androidx.viewpager.widget.AbstractC0834a
    /* renamed from: f */
    public int mo4846f(Object obj) {
        C7261l.m1863e(obj, "object");
        return -2;
    }

    @Override // androidx.viewpager.widget.AbstractC0834a
    /* renamed from: g */
    public CharSequence mo5362g(int i) {
        return this.f22775k.get(i);
    }

    @Override // androidx.fragment.app.AbstractC0577p
    /* renamed from: v */
    public Fragment mo5361v(int i) {
        List<Fragment> list = this.f22774j;
        Fragment fragment = list == null ? null : list.get(i);
        C7261l.m1865c(fragment);
        return fragment;
    }
}
