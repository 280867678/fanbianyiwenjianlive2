package p063c.p118i.p119a.p120a.p154n2.p163v;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import p063c.p118i.p119a.p120a.p154n2.AbstractC2301f;
import p063c.p118i.p119a.p120a.p154n2.C2296c;
import p063c.p118i.p119a.p120a.p165p2.C2427f;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;

/* renamed from: c.i.a.a.n2.v.k */
/* loaded from: classes.dex */
final class C2376k implements AbstractC2301f {

    /* renamed from: a */
    private final List<C2367g> f10188a;

    /* renamed from: b */
    private final long[] f10189b;

    /* renamed from: c */
    private final long[] f10190c;

    public C2376k(List<C2367g> list) {
        this.f10188a = Collections.unmodifiableList(new ArrayList(list));
        this.f10189b = new long[list.size() * 2];
        for (int i = 0; i < list.size(); i++) {
            C2367g c2367g = list.get(i);
            int i2 = i * 2;
            long[] jArr = this.f10189b;
            jArr[i2] = c2367g.f10159b;
            jArr[i2 + 1] = c2367g.f10160c;
        }
        long[] jArr2 = this.f10189b;
        long[] copyOf = Arrays.copyOf(jArr2, jArr2.length);
        this.f10190c = copyOf;
        Arrays.sort(copyOf);
    }

    @Override // p063c.p118i.p119a.p120a.p154n2.AbstractC2301f
    /* renamed from: a */
    public int mo8593a(long j) {
        int m11952d = C2458p0.m11952d(this.f10190c, j, false, false);
        if (m11952d < this.f10190c.length) {
            return m11952d;
        }
        return -1;
    }

    @Override // p063c.p118i.p119a.p120a.p154n2.AbstractC2301f
    /* renamed from: b */
    public long mo8594b(int i) {
        boolean z = true;
        C2427f.m11762a(i >= 0);
        if (i >= this.f10190c.length) {
            z = false;
        }
        C2427f.m11762a(z);
        return this.f10190c[i];
    }

    @Override // p063c.p118i.p119a.p120a.p154n2.AbstractC2301f
    /* renamed from: c */
    public List<C2296c> mo8595c(long j) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < this.f10188a.size(); i++) {
            long[] jArr = this.f10189b;
            int i2 = i * 2;
            if (jArr[i2] <= j && j < jArr[i2 + 1]) {
                C2367g c2367g = this.f10188a.get(i);
                C2296c c2296c = c2367g.f10158a;
                if (c2296c.f9812e == -3.4028235E38f) {
                    arrayList2.add(c2367g);
                } else {
                    arrayList.add(c2296c);
                }
            }
        }
        Collections.sort(arrayList2, C2362b.f10135a);
        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
            arrayList.add(((C2367g) arrayList2.get(i3)).f10158a.mo8569a().mo8577h((-1) - i3, 1).mo8570a());
        }
        return arrayList;
    }

    @Override // p063c.p118i.p119a.p120a.p154n2.AbstractC2301f
    /* renamed from: d */
    public int mo8596d() {
        return this.f10190c.length;
    }
}
