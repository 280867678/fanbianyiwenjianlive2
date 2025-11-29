package com.limit.cache.adapter;

import androidx.fragment.app.AbstractC0557j;
import androidx.fragment.app.AbstractC0577p;
import androidx.fragment.app.Fragment;
import java.util.List;
import p421f.p435x.p437c.C7261l;

/* renamed from: com.limit.cache.adapter.p */
/* loaded from: classes.dex */
public final class C5322p extends AbstractC0577p {

    /* renamed from: j */
    private final List<Fragment> f22772j;

    /* renamed from: k */
    private final List<String> f22773k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C5322p(AbstractC0557j abstractC0557j, List<? extends Fragment> list, List<String> list2) {
        super(abstractC0557j);
        C7261l.m1863e(abstractC0557j, "fm");
        C7261l.m1863e(list, "fragmentList");
        C7261l.m1863e(list2, "titles");
        this.f22772j = list;
        this.f22773k = list2;
    }

    @Override // androidx.viewpager.widget.AbstractC0834a
    /* renamed from: e */
    public int mo4847e() {
        return this.f22772j.size();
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
        return this.f22773k.get(i);
    }

    @Override // androidx.fragment.app.AbstractC0577p
    /* renamed from: v */
    public Fragment mo5361v(int i) {
        return this.f22772j.get(i);
    }
}
