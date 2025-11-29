package p063c.p120j.p121a.p122a.p156n2.p161r;

import java.util.Collections;
import java.util.List;
import p063c.p120j.p121a.p122a.p156n2.AbstractC2343f;
import p063c.p120j.p121a.p122a.p156n2.C2338c;
import p063c.p120j.p121a.p122a.p167p2.C2469f;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;

/* renamed from: c.j.a.a.n2.r.d */
/* loaded from: classes.dex */
final class C2388d implements AbstractC2343f {

    /* renamed from: a */
    private final List<List<C2338c>> f10091a;

    /* renamed from: b */
    private final List<Long> f10092b;

    public C2388d(List<List<C2338c>> list, List<Long> list2) {
        this.f10091a = list;
        this.f10092b = list2;
    }

    @Override // p063c.p120j.p121a.p122a.p156n2.AbstractC2343f
    /* renamed from: a */
    public int mo18796a(long j) {
        int m18406c = C2500p0.m18406c(this.f10092b, Long.valueOf(j), false, false);
        if (m18406c < this.f10092b.size()) {
            return m18406c;
        }
        return -1;
    }

    @Override // p063c.p120j.p121a.p122a.p156n2.AbstractC2343f
    /* renamed from: b */
    public long mo18795b(int i) {
        boolean z = true;
        C2469f.m18571a(i >= 0);
        if (i >= this.f10092b.size()) {
            z = false;
        }
        C2469f.m18571a(z);
        return this.f10092b.get(i).longValue();
    }

    @Override // p063c.p120j.p121a.p122a.p156n2.AbstractC2343f
    /* renamed from: c */
    public List<C2338c> mo18794c(long j) {
        int m18400f = C2500p0.m18400f(this.f10092b, Long.valueOf(j), true, false);
        return m18400f == -1 ? Collections.emptyList() : this.f10091a.get(m18400f);
    }

    @Override // p063c.p120j.p121a.p122a.p156n2.AbstractC2343f
    /* renamed from: d */
    public int mo18793d() {
        return this.f10092b.size();
    }
}
