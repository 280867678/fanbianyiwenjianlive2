package p063c.p118i.p119a.p120a.p154n2.p155n;

import java.util.Collections;
import java.util.List;
import p063c.p118i.p119a.p120a.p154n2.AbstractC2319f;
import p063c.p118i.p119a.p120a.p154n2.C2314c;
import p063c.p118i.p119a.p120a.p165p2.C2445f;

/* renamed from: c.i.a.a.n2.n.f */
/* loaded from: classes.dex */
final class C2341f implements AbstractC2319f {

    /* renamed from: a */
    private final List<C2314c> f9962a;

    public C2341f(List<C2314c> list) {
        this.f9962a = list;
    }

    @Override // p063c.p118i.p119a.p120a.p154n2.AbstractC2319f
    /* renamed from: a */
    public int mo17789a(long j) {
        return j < 0 ? 0 : -1;
    }

    @Override // p063c.p118i.p119a.p120a.p154n2.AbstractC2319f
    /* renamed from: b */
    public long mo17788b(int i) {
        C2445f.m17564a(i == 0);
        return 0L;
    }

    @Override // p063c.p118i.p119a.p120a.p154n2.AbstractC2319f
    /* renamed from: c */
    public List<C2314c> mo17787c(long j) {
        return j >= 0 ? this.f9962a : Collections.emptyList();
    }

    @Override // p063c.p118i.p119a.p120a.p154n2.AbstractC2319f
    /* renamed from: d */
    public int mo17786d() {
        return 1;
    }
}
