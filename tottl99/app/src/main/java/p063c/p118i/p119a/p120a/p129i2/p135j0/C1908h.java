package p063c.p118i.p119a.p120a.p129i2.p135j0;

import p063c.p118i.p119a.p120a.p122c2.C1672d0;
import p063c.p118i.p119a.p120a.p129i2.AbstractC2042y;
import p063c.p118i.p119a.p120a.p129i2.C2045z;
import p063c.p118i.p119a.p120a.p165p2.C2419b0;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;
import p063c.p118i.p119a.p120a.p165p2.C2467u;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.i.a.a.i2.j0.h */
/* loaded from: classes.dex */
public final class C1908h implements AbstractC1906g {

    /* renamed from: a */
    private final long[] f8317a;

    /* renamed from: b */
    private final long[] f8318b;

    /* renamed from: c */
    private final long f8319c;

    /* renamed from: d */
    private final long f8320d;

    private C1908h(long[] jArr, long[] jArr2, long j, long j2) {
        this.f8317a = jArr;
        this.f8318b = jArr2;
        this.f8319c = j;
        this.f8320d = j2;
    }

    /* renamed from: b */
    public static C1908h m9183b(long j, long j2, C1672d0.C1673a c1673a, C2419b0 c2419b0) {
        int mo8853D;
        c2419b0.mo8866Q(10);
        int mo8880n = c2419b0.mo8880n();
        if (mo8880n <= 0) {
            return null;
        }
        int i = c1673a.f7405d;
        long m11911I0 = C2458p0.m11911I0(mo8880n, 1000000 * (i >= 32000 ? 1152 : 576), i);
        int mo8859J = c2419b0.mo8859J();
        int mo8859J2 = c2419b0.mo8859J();
        int mo8859J3 = c2419b0.mo8859J();
        c2419b0.mo8866Q(2);
        long j3 = j2 + c1673a.f7404c;
        long[] jArr = new long[mo8859J];
        long[] jArr2 = new long[mo8859J];
        int i2 = 0;
        long j4 = j2;
        while (i2 < mo8859J) {
            int i3 = mo8859J2;
            long j5 = j3;
            jArr[i2] = (i2 * m11911I0) / mo8859J;
            jArr2[i2] = Math.max(j4, j5);
            if (mo8859J3 == 1) {
                mo8853D = c2419b0.mo8853D();
            } else if (mo8859J3 == 2) {
                mo8853D = c2419b0.mo8859J();
            } else if (mo8859J3 == 3) {
                mo8853D = c2419b0.mo8856G();
            } else if (mo8859J3 != 4) {
                return null;
            } else {
                mo8853D = c2419b0.mo8857H();
            }
            j4 += mo8853D * i3;
            i2++;
            j3 = j5;
            mo8859J2 = i3;
        }
        if (j != -1 && j != j4) {
            StringBuilder sb = new StringBuilder(67);
            sb.append("VBRI data size mismatch: ");
            sb.append(j);
            sb.append(", ");
            sb.append(j4);
            C2467u.m12054h("VbriSeeker", sb.toString());
        }
        return new C1908h(jArr, jArr2, m11911I0, j4);
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p135j0.AbstractC1906g
    /* renamed from: a */
    public long mo7699a(long j) {
        return this.f8317a[C2458p0.m11960h(this.f8318b, j, true, true)];
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p135j0.AbstractC1906g
    /* renamed from: d */
    public long mo7700d() {
        return this.f8320d;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC2042y
    /* renamed from: f */
    public boolean mo7615f() {
        return true;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC2042y
    /* renamed from: h */
    public AbstractC2042y.C2043a mo7616h(long j) {
        int m11960h = C2458p0.m11960h(this.f8317a, j, true, true);
        C2045z c2045z = new C2045z(this.f8317a[m11960h], this.f8318b[m11960h]);
        if (c2045z.f9027b >= j || m11960h == this.f8317a.length - 1) {
            return new AbstractC2042y.C2043a(c2045z);
        }
        int i = m11960h + 1;
        return new AbstractC2042y.C2043a(c2045z, new C2045z(this.f8317a[i], this.f8318b[i]));
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC2042y
    /* renamed from: i */
    public long mo7617i() {
        return this.f8319c;
    }
}
