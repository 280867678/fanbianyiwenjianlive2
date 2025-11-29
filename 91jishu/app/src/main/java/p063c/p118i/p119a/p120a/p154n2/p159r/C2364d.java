package p063c.p118i.p119a.p120a.p154n2.p159r;

import java.util.Collections;
import java.util.List;
import p063c.p118i.p119a.p120a.p154n2.AbstractC2319f;
import p063c.p118i.p119a.p120a.p154n2.C2314c;
import p063c.p118i.p119a.p120a.p165p2.C2445f;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;

/* renamed from: c.i.a.a.n2.r.d */
/* loaded from: classes.dex */
final class C2364d implements AbstractC2319f {

    /* renamed from: a */
    private final List<List<C2314c>> f10063a;

    /* renamed from: b */
    private final List<Long> f10064b;

    public C2364d(List<List<C2314c>> list, List<Long> list2) {
        this.f10063a = list;
        this.f10064b = list2;
    }

    @Override // p063c.p118i.p119a.p120a.p154n2.AbstractC2319f
    /* renamed from: a */
    public int mo17789a(long j) {
        int m17399c = C2476p0.m17399c(this.f10064b, Long.valueOf(j), false, false);
        if (m17399c < this.f10064b.size()) {
            return m17399c;
        }
        return -1;
    }

    @Override // p063c.p118i.p119a.p120a.p154n2.AbstractC2319f
    /* renamed from: b */
    public long mo17788b(int i) {
        boolean z = true;
        C2445f.m17564a(i >= 0);
        if (i >= this.f10064b.size()) {
            z = false;
        }
        C2445f.m17564a(z);
        return this.f10064b.get(i).longValue();
    }

    @Override // p063c.p118i.p119a.p120a.p154n2.AbstractC2319f
    /* renamed from: c */
    public List<C2314c> mo17787c(long j) {
        int m17393f = C2476p0.m17393f(this.f10064b, Long.valueOf(j), true, false);
        return m17393f == -1 ? Collections.emptyList() : this.f10063a.get(m17393f);
    }

    @Override // p063c.p118i.p119a.p120a.p154n2.AbstractC2319f
    /* renamed from: d */
    public int mo17786d() {
        return this.f10064b.size();
    }
}
