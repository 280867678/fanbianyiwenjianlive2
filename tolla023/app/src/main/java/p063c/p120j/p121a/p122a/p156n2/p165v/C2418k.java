package p063c.p120j.p121a.p122a.p156n2.p165v;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import p063c.p120j.p121a.p122a.p156n2.AbstractC2343f;
import p063c.p120j.p121a.p122a.p156n2.C2338c;
import p063c.p120j.p121a.p122a.p167p2.C2469f;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;

/* renamed from: c.j.a.a.n2.v.k */
/* loaded from: classes.dex */
final class C2418k implements AbstractC2343f {

    /* renamed from: a */
    private final List<C2409g> f10222a;

    /* renamed from: b */
    private final long[] f10223b;

    /* renamed from: c */
    private final long[] f10224c;

    public C2418k(List<C2409g> list) {
        this.f10222a = Collections.unmodifiableList(new ArrayList(list));
        this.f10223b = new long[list.size() * 2];
        for (int i = 0; i < list.size(); i++) {
            C2409g c2409g = list.get(i);
            int i2 = i * 2;
            long[] jArr = this.f10223b;
            jArr[i2] = c2409g.f10193b;
            jArr[i2 + 1] = c2409g.f10194c;
        }
        long[] jArr2 = this.f10223b;
        long[] copyOf = Arrays.copyOf(jArr2, jArr2.length);
        this.f10224c = copyOf;
        Arrays.sort(copyOf);
    }

    @Override // p063c.p120j.p121a.p122a.p156n2.AbstractC2343f
    /* renamed from: a */
    public int mo18796a(long j) {
        int m18404d = C2500p0.m18404d(this.f10224c, j, false, false);
        if (m18404d < this.f10224c.length) {
            return m18404d;
        }
        return -1;
    }

    @Override // p063c.p120j.p121a.p122a.p156n2.AbstractC2343f
    /* renamed from: b */
    public long mo18795b(int i) {
        boolean z = true;
        C2469f.m18571a(i >= 0);
        if (i >= this.f10224c.length) {
            z = false;
        }
        C2469f.m18571a(z);
        return this.f10224c[i];
    }

    @Override // p063c.p120j.p121a.p122a.p156n2.AbstractC2343f
    /* renamed from: c */
    public List<C2338c> mo18794c(long j) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < this.f10222a.size(); i++) {
            long[] jArr = this.f10223b;
            int i2 = i * 2;
            if (jArr[i2] <= j && j < jArr[i2 + 1]) {
                C2409g c2409g = this.f10222a.get(i);
                C2338c c2338c = c2409g.f10192a;
                if (c2338c.f9846e == -3.4028235E38f) {
                    arrayList2.add(c2409g);
                } else {
                    arrayList.add(c2338c);
                }
            }
        }
        Collections.sort(arrayList2, C2404b.f10169a);
        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
            arrayList.add(((C2409g) arrayList2.get(i3)).f10192a.m19149a().m19141h((-1) - i3, 1).m19148a());
        }
        return arrayList;
    }

    @Override // p063c.p120j.p121a.p122a.p156n2.AbstractC2343f
    /* renamed from: d */
    public int mo18793d() {
        return this.f10224c.length;
    }
}
