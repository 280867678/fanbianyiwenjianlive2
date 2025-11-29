package p063c.p118i.p119a.p120a.p129i2.p135j0;

import p063c.p118i.p119a.p120a.p122c2.C1690d0;
import p063c.p118i.p119a.p120a.p129i2.AbstractC2060y;
import p063c.p118i.p119a.p120a.p129i2.C2063z;
import p063c.p118i.p119a.p120a.p165p2.C2437b0;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;
import p063c.p118i.p119a.p120a.p165p2.C2485u;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.i.a.a.i2.j0.h */
/* loaded from: classes.dex */
public final class C1926h implements AbstractC1924g {

    /* renamed from: a */
    private final long[] f8323a;

    /* renamed from: b */
    private final long[] f8324b;

    /* renamed from: c */
    private final long f8325c;

    /* renamed from: d */
    private final long f8326d;

    private C1926h(long[] jArr, long[] jArr2, long j, long j2) {
        this.f8323a = jArr;
        this.f8324b = jArr2;
        this.f8325c = j;
        this.f8326d = j2;
    }

    /* renamed from: b */
    public static C1926h m19354b(long j, long j2, C1690d0.C1691a c1691a, C2437b0 c2437b0) {
        int m17621D;
        c2437b0.m17608Q(10);
        int m17594n = c2437b0.m17594n();
        if (m17594n <= 0) {
            return null;
        }
        int i = c1691a.f7411d;
        long m17438I0 = C2476p0.m17438I0(m17594n, 1000000 * (i >= 32000 ? 1152 : 576), i);
        int m17615J = c2437b0.m17615J();
        int m17615J2 = c2437b0.m17615J();
        int m17615J3 = c2437b0.m17615J();
        c2437b0.m17608Q(2);
        long j3 = j2 + c1691a.f7410c;
        long[] jArr = new long[m17615J];
        long[] jArr2 = new long[m17615J];
        int i2 = 0;
        long j4 = j2;
        while (i2 < m17615J) {
            int i3 = m17615J2;
            long j5 = j3;
            jArr[i2] = (i2 * m17438I0) / m17615J;
            jArr2[i2] = Math.max(j4, j5);
            if (m17615J3 == 1) {
                m17621D = c2437b0.m17621D();
            } else if (m17615J3 == 2) {
                m17621D = c2437b0.m17615J();
            } else if (m17615J3 == 3) {
                m17621D = c2437b0.m17618G();
            } else if (m17615J3 != 4) {
                return null;
            } else {
                m17621D = c2437b0.m17617H();
            }
            j4 += m17621D * i3;
            i2++;
            j3 = j5;
            m17615J2 = i3;
        }
        if (j != -1 && j != j4) {
            StringBuilder sb = new StringBuilder(67);
            sb.append("VBRI data size mismatch: ");
            sb.append(j);
            sb.append(", ");
            sb.append(j4);
            C2485u.m17296h("VbriSeeker", sb.toString());
        }
        return new C1926h(jArr, jArr2, m17438I0, j4);
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p135j0.AbstractC1924g
    /* renamed from: a */
    public long mo19353a(long j) {
        return this.f8323a[C2476p0.m17389h(this.f8324b, j, true, true)];
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p135j0.AbstractC1924g
    /* renamed from: d */
    public long mo19350d() {
        return this.f8326d;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC2060y
    /* renamed from: f */
    public boolean mo18883f() {
        return true;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC2060y
    /* renamed from: h */
    public AbstractC2060y.C2061a mo18882h(long j) {
        int m17389h = C2476p0.m17389h(this.f8323a, j, true, true);
        C2063z c2063z = new C2063z(this.f8323a[m17389h], this.f8324b[m17389h]);
        if (c2063z.f9033b >= j || m17389h == this.f8323a.length - 1) {
            return new AbstractC2060y.C2061a(c2063z);
        }
        int i = m17389h + 1;
        return new AbstractC2060y.C2061a(c2063z, new C2063z(this.f8323a[i], this.f8324b[i]));
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC2060y
    /* renamed from: i */
    public long mo18881i() {
        return this.f8325c;
    }
}
