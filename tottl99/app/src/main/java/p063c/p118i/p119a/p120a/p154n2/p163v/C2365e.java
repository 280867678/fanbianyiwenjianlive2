package p063c.p118i.p119a.p120a.p154n2.p163v;

import java.util.Collections;
import java.util.List;
import p063c.p118i.p119a.p120a.p154n2.AbstractC2301f;
import p063c.p118i.p119a.p120a.p154n2.C2296c;
import p063c.p118i.p119a.p120a.p165p2.C2427f;

/* renamed from: c.i.a.a.n2.v.e */
/* loaded from: classes.dex */
final class C2365e implements AbstractC2301f {

    /* renamed from: a */
    private final List<C2296c> f10140a;

    public C2365e(List<C2296c> list) {
        this.f10140a = Collections.unmodifiableList(list);
    }

    @Override // p063c.p118i.p119a.p120a.p154n2.AbstractC2301f
    /* renamed from: a */
    public int mo8593a(long j) {
        return j < 0 ? 0 : -1;
    }

    @Override // p063c.p118i.p119a.p120a.p154n2.AbstractC2301f
    /* renamed from: b */
    public long mo8594b(int i) {
        C2427f.m11762a(i == 0);
        return 0L;
    }

    @Override // p063c.p118i.p119a.p120a.p154n2.AbstractC2301f
    /* renamed from: c */
    public List<C2296c> mo8595c(long j) {
        return j >= 0 ? this.f10140a : Collections.emptyList();
    }

    @Override // p063c.p118i.p119a.p120a.p154n2.AbstractC2301f
    /* renamed from: d */
    public int mo8596d() {
        return 1;
    }
}
