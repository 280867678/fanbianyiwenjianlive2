package p063c.p120j.p121a.p122a.p156n2.p162s;

import java.util.Collections;
import java.util.List;
import p063c.p120j.p121a.p122a.p156n2.AbstractC2343f;
import p063c.p120j.p121a.p122a.p156n2.C2338c;
import p063c.p120j.p121a.p122a.p167p2.C2469f;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;

/* renamed from: c.j.a.a.n2.s.b */
/* loaded from: classes.dex */
final class C2390b implements AbstractC2343f {

    /* renamed from: a */
    private final C2338c[] f10097a;

    /* renamed from: b */
    private final long[] f10098b;

    public C2390b(C2338c[] c2338cArr, long[] jArr) {
        this.f10097a = c2338cArr;
        this.f10098b = jArr;
    }

    @Override // p063c.p120j.p121a.p122a.p156n2.AbstractC2343f
    /* renamed from: a */
    public int mo18796a(long j) {
        int m18404d = C2500p0.m18404d(this.f10098b, j, false, false);
        if (m18404d < this.f10098b.length) {
            return m18404d;
        }
        return -1;
    }

    @Override // p063c.p120j.p121a.p122a.p156n2.AbstractC2343f
    /* renamed from: b */
    public long mo18795b(int i) {
        boolean z = true;
        C2469f.m18571a(i >= 0);
        if (i >= this.f10098b.length) {
            z = false;
        }
        C2469f.m18571a(z);
        return this.f10098b[i];
    }

    @Override // p063c.p120j.p121a.p122a.p156n2.AbstractC2343f
    /* renamed from: c */
    public List<C2338c> mo18794c(long j) {
        int m18396h = C2500p0.m18396h(this.f10098b, j, true, false);
        if (m18396h != -1) {
            C2338c[] c2338cArr = this.f10097a;
            if (c2338cArr[m18396h] != C2338c.f9842a) {
                return Collections.singletonList(c2338cArr[m18396h]);
            }
        }
        return Collections.emptyList();
    }

    @Override // p063c.p120j.p121a.p122a.p156n2.AbstractC2343f
    /* renamed from: d */
    public int mo18793d() {
        return this.f10098b.length;
    }
}
