package p063c.p118i.p119a.p120a.p154n2.p162u;

import java.util.Collections;
import java.util.List;
import p063c.p118i.p119a.p120a.p154n2.AbstractC2319f;
import p063c.p118i.p119a.p120a.p154n2.C2314c;
import p063c.p118i.p119a.p120a.p165p2.C2445f;

/* renamed from: c.i.a.a.n2.u.b */
/* loaded from: classes.dex */
final class C2378b implements AbstractC2319f {

    /* renamed from: a */
    public static final C2378b f10138a = new C2378b();

    /* renamed from: b */
    private final List<C2314c> f10139b;

    private C2378b() {
        this.f10139b = Collections.emptyList();
    }

    public C2378b(C2314c c2314c) {
        this.f10139b = Collections.singletonList(c2314c);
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
        return j >= 0 ? this.f10139b : Collections.emptyList();
    }

    @Override // p063c.p118i.p119a.p120a.p154n2.AbstractC2319f
    /* renamed from: d */
    public int mo17786d() {
        return 1;
    }
}
