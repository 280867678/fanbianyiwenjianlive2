package p063c.p118i.p119a.p120a.p154n2.p159r;

import java.util.Collections;
import java.util.List;
import p063c.p118i.p119a.p120a.p154n2.AbstractC2301f;
import p063c.p118i.p119a.p120a.p154n2.C2296c;
import p063c.p118i.p119a.p120a.p165p2.C2427f;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;

/* renamed from: c.i.a.a.n2.r.d */
/* loaded from: classes.dex */
final class C2346d implements AbstractC2301f {

    /* renamed from: a */
    private final List<List<C2296c>> f10057a;

    /* renamed from: b */
    private final List<Long> f10058b;

    public C2346d(List<List<C2296c>> list, List<Long> list2) {
        this.f10057a = list;
        this.f10058b = list2;
    }

    @Override // p063c.p118i.p119a.p120a.p154n2.AbstractC2301f
    /* renamed from: a */
    public int mo8593a(long j) {
        int m11950c = C2458p0.m11950c(this.f10058b, Long.valueOf(j), false, false);
        if (m11950c < this.f10058b.size()) {
            return m11950c;
        }
        return -1;
    }

    @Override // p063c.p118i.p119a.p120a.p154n2.AbstractC2301f
    /* renamed from: b */
    public long mo8594b(int i) {
        boolean z = true;
        C2427f.m11762a(i >= 0);
        if (i >= this.f10058b.size()) {
            z = false;
        }
        C2427f.m11762a(z);
        return this.f10058b.get(i).longValue();
    }

    @Override // p063c.p118i.p119a.p120a.p154n2.AbstractC2301f
    /* renamed from: c */
    public List<C2296c> mo8595c(long j) {
        int m11956f = C2458p0.m11956f(this.f10058b, Long.valueOf(j), true, false);
        return m11956f == -1 ? Collections.emptyList() : this.f10057a.get(m11956f);
    }

    @Override // p063c.p118i.p119a.p120a.p154n2.AbstractC2301f
    /* renamed from: d */
    public int mo8596d() {
        return this.f10058b.size();
    }
}
