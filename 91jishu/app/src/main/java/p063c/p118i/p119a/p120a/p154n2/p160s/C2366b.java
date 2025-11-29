package p063c.p118i.p119a.p120a.p154n2.p160s;

import java.util.Collections;
import java.util.List;
import p063c.p118i.p119a.p120a.p154n2.AbstractC2319f;
import p063c.p118i.p119a.p120a.p154n2.C2314c;
import p063c.p118i.p119a.p120a.p165p2.C2445f;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;

/* renamed from: c.i.a.a.n2.s.b */
/* loaded from: classes.dex */
final class C2366b implements AbstractC2319f {

    /* renamed from: a */
    private final C2314c[] f10069a;

    /* renamed from: b */
    private final long[] f10070b;

    public C2366b(C2314c[] c2314cArr, long[] jArr) {
        this.f10069a = c2314cArr;
        this.f10070b = jArr;
    }

    @Override // p063c.p118i.p119a.p120a.p154n2.AbstractC2319f
    /* renamed from: a */
    public int mo17789a(long j) {
        int m17397d = C2476p0.m17397d(this.f10070b, j, false, false);
        if (m17397d < this.f10070b.length) {
            return m17397d;
        }
        return -1;
    }

    @Override // p063c.p118i.p119a.p120a.p154n2.AbstractC2319f
    /* renamed from: b */
    public long mo17788b(int i) {
        boolean z = true;
        C2445f.m17564a(i >= 0);
        if (i >= this.f10070b.length) {
            z = false;
        }
        C2445f.m17564a(z);
        return this.f10070b[i];
    }

    @Override // p063c.p118i.p119a.p120a.p154n2.AbstractC2319f
    /* renamed from: c */
    public List<C2314c> mo17787c(long j) {
        int m17389h = C2476p0.m17389h(this.f10070b, j, true, false);
        if (m17389h != -1) {
            C2314c[] c2314cArr = this.f10069a;
            if (c2314cArr[m17389h] != C2314c.f9814a) {
                return Collections.singletonList(c2314cArr[m17389h]);
            }
        }
        return Collections.emptyList();
    }

    @Override // p063c.p118i.p119a.p120a.p154n2.AbstractC2319f
    /* renamed from: d */
    public int mo17786d() {
        return this.f10070b.length;
    }
}
