package p063c.p118i.p119a.p120a.p129i2.p135j0;

import p063c.p118i.p119a.p120a.p122c2.C1672d0;
import p063c.p118i.p119a.p120a.p129i2.AbstractC2042y;
import p063c.p118i.p119a.p120a.p129i2.C2045z;
import p063c.p118i.p119a.p120a.p165p2.C2419b0;
import p063c.p118i.p119a.p120a.p165p2.C2427f;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;
import p063c.p118i.p119a.p120a.p165p2.C2467u;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.i.a.a.i2.j0.i */
/* loaded from: classes.dex */
public final class C1909i implements AbstractC1906g {

    /* renamed from: a */
    private final long f8321a;

    /* renamed from: b */
    private final int f8322b;

    /* renamed from: c */
    private final long f8323c;

    /* renamed from: d */
    private final long f8324d;

    /* renamed from: e */
    private final long f8325e;

    /* renamed from: f */
    private final long[] f8326f;

    private C1909i(long j, int i, long j2) {
        this(j, i, j2, -1L, null);
    }

    private C1909i(long j, int i, long j2, long j3, long[] jArr) {
        this.f8321a = j;
        this.f8322b = i;
        this.f8323c = j2;
        this.f8326f = jArr;
        this.f8324d = j3;
        this.f8325e = j3 != -1 ? j + j3 : -1L;
    }

    /* renamed from: b */
    public static C1909i m9189b(long j, long j2, C1672d0.C1673a c1673a, C2419b0 c2419b0) {
        int mo8857H;
        int i = c1673a.f7408g;
        int i2 = c1673a.f7405d;
        int mo8880n = c2419b0.mo8880n();
        if ((mo8880n & 1) != 1 || (mo8857H = c2419b0.mo8857H()) == 0) {
            return null;
        }
        long m11911I0 = C2458p0.m11911I0(mo8857H, i * 1000000, i2);
        if ((mo8880n & 6) != 6) {
            return new C1909i(j2, c1673a.f7404c, m11911I0);
        }
        long mo8855F = c2419b0.mo8855F();
        long[] jArr = new long[100];
        for (int i3 = 0; i3 < 100; i3++) {
            jArr[i3] = c2419b0.mo8853D();
        }
        if (j != -1) {
            long j3 = j2 + mo8855F;
            if (j != j3) {
                StringBuilder sb = new StringBuilder(67);
                sb.append("XING data size mismatch: ");
                sb.append(j);
                sb.append(", ");
                sb.append(j3);
                C2467u.m12054h("XingSeeker", sb.toString());
            }
        }
        return new C1909i(j2, c1673a.f7404c, m11911I0, mo8855F, jArr);
    }

    /* renamed from: c */
    private long m9190c(int i) {
        return (this.f8323c * i) / 100;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p135j0.AbstractC1906g
    /* renamed from: a */
    public long mo7699a(long j) {
        long j2 = j - this.f8321a;
        if (!mo7615f() || j2 <= this.f8322b) {
            return 0L;
        }
        long[] jArr = (long[]) C2427f.m11769h(this.f8326f);
        double d = (j2 * 256.0d) / this.f8324d;
        int m11960h = C2458p0.m11960h(jArr, (long) d, true, true);
        long m9190c = m9190c(m11960h);
        long j3 = jArr[m11960h];
        int i = m11960h + 1;
        long m9190c2 = m9190c(i);
        long j4 = m11960h == 99 ? 256L : jArr[i];
        return m9190c + Math.round((j3 == j4 ? 0.0d : (d - j3) / (j4 - j3)) * (m9190c2 - m9190c));
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p135j0.AbstractC1906g
    /* renamed from: d */
    public long mo7700d() {
        return this.f8325e;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC2042y
    /* renamed from: f */
    public boolean mo7615f() {
        return this.f8326f != null;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC2042y
    /* renamed from: h */
    public AbstractC2042y.C2043a mo7616h(long j) {
        long[] jArr;
        if (!mo7615f()) {
            return new AbstractC2042y.C2043a(new C2045z(0L, this.f8321a + this.f8322b));
        }
        long m11980r = C2458p0.m11980r(j, 0L, this.f8323c);
        double d = (m11980r * 100.0d) / this.f8323c;
        double d2 = 0.0d;
        if (d > 0.0d) {
            if (d >= 100.0d) {
                d2 = 256.0d;
            } else {
                int i = (int) d;
                double d3 = ((long[]) C2427f.m11769h(this.f8326f))[i];
                d2 = d3 + ((d - i) * ((i == 99 ? 256.0d : jArr[i + 1]) - d3));
            }
        }
        return new AbstractC2042y.C2043a(new C2045z(m11980r, this.f8321a + C2458p0.m11980r(Math.round((d2 / 256.0d) * this.f8324d), this.f8322b, this.f8324d - 1)));
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC2042y
    /* renamed from: i */
    public long mo7617i() {
        return this.f8323c;
    }
}
