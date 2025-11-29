package p063c.p118i.p119a.p120a.p154n2.p160s;

import java.util.Collections;
import java.util.List;
import p063c.p118i.p119a.p120a.p154n2.AbstractC2301f;
import p063c.p118i.p119a.p120a.p154n2.C2296c;
import p063c.p118i.p119a.p120a.p165p2.C2427f;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;

/* renamed from: c.i.a.a.n2.s.b */
/* loaded from: classes.dex */
final class C2348b implements AbstractC2301f {

    /* renamed from: a */
    private final C2296c[] f10063a;

    /* renamed from: b */
    private final long[] f10064b;

    public C2348b(C2296c[] c2296cArr, long[] jArr) {
        this.f10063a = c2296cArr;
        this.f10064b = jArr;
    }

    @Override // p063c.p118i.p119a.p120a.p154n2.AbstractC2301f
    /* renamed from: a */
    public int mo8593a(long j) {
        int m11952d = C2458p0.m11952d(this.f10064b, j, false, false);
        if (m11952d < this.f10064b.length) {
            return m11952d;
        }
        return -1;
    }

    @Override // p063c.p118i.p119a.p120a.p154n2.AbstractC2301f
    /* renamed from: b */
    public long mo8594b(int i) {
        boolean z = true;
        C2427f.m11762a(i >= 0);
        if (i >= this.f10064b.length) {
            z = false;
        }
        C2427f.m11762a(z);
        return this.f10064b[i];
    }

    @Override // p063c.p118i.p119a.p120a.p154n2.AbstractC2301f
    /* renamed from: c */
    public List<C2296c> mo8595c(long j) {
        int m11960h = C2458p0.m11960h(this.f10064b, j, true, false);
        if (m11960h != -1) {
            C2296c[] c2296cArr = this.f10063a;
            if (c2296cArr[m11960h] != C2296c.f9808a) {
                return Collections.singletonList(c2296cArr[m11960h]);
            }
        }
        return Collections.emptyList();
    }

    @Override // p063c.p118i.p119a.p120a.p154n2.AbstractC2301f
    /* renamed from: d */
    public int mo8596d() {
        return this.f10064b.length;
    }
}
