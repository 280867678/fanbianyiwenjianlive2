package p063c.p118i.p119a.p120a.p154n2.p163v;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import p063c.p118i.p119a.p120a.p154n2.AbstractC2319f;
import p063c.p118i.p119a.p120a.p154n2.C2314c;
import p063c.p118i.p119a.p120a.p165p2.C2445f;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;

/* renamed from: c.i.a.a.n2.v.k */
/* loaded from: classes.dex */
final class C2394k implements AbstractC2319f {

    /* renamed from: a */
    private final List<C2385g> f10194a;

    /* renamed from: b */
    private final long[] f10195b;

    /* renamed from: c */
    private final long[] f10196c;

    public C2394k(List<C2385g> list) {
        this.f10194a = Collections.unmodifiableList(new ArrayList(list));
        this.f10195b = new long[list.size() * 2];
        for (int i = 0; i < list.size(); i++) {
            C2385g c2385g = list.get(i);
            int i2 = i * 2;
            long[] jArr = this.f10195b;
            jArr[i2] = c2385g.f10165b;
            jArr[i2 + 1] = c2385g.f10166c;
        }
        long[] jArr2 = this.f10195b;
        long[] copyOf = Arrays.copyOf(jArr2, jArr2.length);
        this.f10196c = copyOf;
        Arrays.sort(copyOf);
    }

    @Override // p063c.p118i.p119a.p120a.p154n2.AbstractC2319f
    /* renamed from: a */
    public int mo17789a(long j) {
        int m17397d = C2476p0.m17397d(this.f10196c, j, false, false);
        if (m17397d < this.f10196c.length) {
            return m17397d;
        }
        return -1;
    }

    @Override // p063c.p118i.p119a.p120a.p154n2.AbstractC2319f
    /* renamed from: b */
    public long mo17788b(int i) {
        boolean z = true;
        C2445f.m17564a(i >= 0);
        if (i >= this.f10196c.length) {
            z = false;
        }
        C2445f.m17564a(z);
        return this.f10196c[i];
    }

    @Override // p063c.p118i.p119a.p120a.p154n2.AbstractC2319f
    /* renamed from: c */
    public List<C2314c> mo17787c(long j) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < this.f10194a.size(); i++) {
            long[] jArr = this.f10195b;
            int i2 = i * 2;
            if (jArr[i2] <= j && j < jArr[i2 + 1]) {
                C2385g c2385g = this.f10194a.get(i);
                C2314c c2314c = c2385g.f10164a;
                if (c2314c.f9818e == -3.4028235E38f) {
                    arrayList2.add(c2385g);
                } else {
                    arrayList.add(c2314c);
                }
            }
        }
        Collections.sort(arrayList2, C2380b.f10141a);
        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
            arrayList.add(((C2385g) arrayList2.get(i3)).f10164a.m18142a().m18134h((-1) - i3, 1).m18141a());
        }
        return arrayList;
    }

    @Override // p063c.p118i.p119a.p120a.p154n2.AbstractC2319f
    /* renamed from: d */
    public int mo17786d() {
        return this.f10196c.length;
    }
}
