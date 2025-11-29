package p063c.p120j.p121a.p122a.p131i2.p137j0;

import p063c.p120j.p121a.p122a.p124c2.C1714d0;
import p063c.p120j.p121a.p122a.p131i2.AbstractC2084y;
import p063c.p120j.p121a.p122a.p131i2.C2087z;
import p063c.p120j.p121a.p122a.p167p2.C2461b0;
import p063c.p120j.p121a.p122a.p167p2.C2469f;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;
import p063c.p120j.p121a.p122a.p167p2.C2509u;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.j.a.a.i2.j0.i */
/* loaded from: classes.dex */
public final class C1951i implements AbstractC1948g {

    /* renamed from: a */
    private final long f8355a;

    /* renamed from: b */
    private final int f8356b;

    /* renamed from: c */
    private final long f8357c;

    /* renamed from: d */
    private final long f8358d;

    /* renamed from: e */
    private final long f8359e;

    /* renamed from: f */
    private final long[] f8360f;

    private C1951i(long j, int i, long j2) {
        this(j, i, j2, -1L, null);
    }

    private C1951i(long j, int i, long j2, long j3, long[] jArr) {
        this.f8355a = j;
        this.f8356b = i;
        this.f8357c = j2;
        this.f8360f = jArr;
        this.f8358d = j3;
        this.f8359e = j3 != -1 ? j + j3 : -1L;
    }

    /* renamed from: b */
    public static C1951i m20359b(long j, long j2, C1714d0.C1715a c1715a, C2461b0 c2461b0) {
        int m18624H;
        int i = c1715a.f7442g;
        int i2 = c1715a.f7439d;
        int m18601n = c2461b0.m18601n();
        if ((m18601n & 1) != 1 || (m18624H = c2461b0.m18624H()) == 0) {
            return null;
        }
        long m18445I0 = C2500p0.m18445I0(m18624H, i * 1000000, i2);
        if ((m18601n & 6) != 6) {
            return new C1951i(j2, c1715a.f7438c, m18445I0);
        }
        long m18626F = c2461b0.m18626F();
        long[] jArr = new long[100];
        for (int i3 = 0; i3 < 100; i3++) {
            jArr[i3] = c2461b0.m18628D();
        }
        if (j != -1) {
            long j3 = j2 + m18626F;
            if (j != j3) {
                StringBuilder sb = new StringBuilder(67);
                sb.append("XING data size mismatch: ");
                sb.append(j);
                sb.append(", ");
                sb.append(j3);
                C2509u.m18303h("XingSeeker", sb.toString());
            }
        }
        return new C1951i(j2, c1715a.f7438c, m18445I0, m18626F, jArr);
    }

    /* renamed from: c */
    private long m20358c(int i) {
        return (this.f8357c * i) / 100;
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.p137j0.AbstractC1948g
    /* renamed from: a */
    public long mo20360a(long j) {
        long j2 = j - this.f8355a;
        if (!mo19890f() || j2 <= this.f8356b) {
            return 0L;
        }
        long[] jArr = (long[]) C2469f.m18564h(this.f8360f);
        double d = (j2 * 256.0d) / this.f8358d;
        int m18396h = C2500p0.m18396h(jArr, (long) d, true, true);
        long m20358c = m20358c(m18396h);
        long j3 = jArr[m18396h];
        int i = m18396h + 1;
        long m20358c2 = m20358c(i);
        long j4 = m18396h == 99 ? 256L : jArr[i];
        return m20358c + Math.round((j3 == j4 ? 0.0d : (d - j3) / (j4 - j3)) * (m20358c2 - m20358c));
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.p137j0.AbstractC1948g
    /* renamed from: d */
    public long mo20357d() {
        return this.f8359e;
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC2084y
    /* renamed from: f */
    public boolean mo19890f() {
        return this.f8360f != null;
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC2084y
    /* renamed from: h */
    public AbstractC2084y.C2085a mo19889h(long j) {
        long[] jArr;
        if (!mo19890f()) {
            return new AbstractC2084y.C2085a(new C2087z(0L, this.f8355a + this.f8356b));
        }
        long m18376r = C2500p0.m18376r(j, 0L, this.f8357c);
        double d = (m18376r * 100.0d) / this.f8357c;
        double d2 = 0.0d;
        if (d > 0.0d) {
            if (d >= 100.0d) {
                d2 = 256.0d;
            } else {
                int i = (int) d;
                double d3 = ((long[]) C2469f.m18564h(this.f8360f))[i];
                d2 = d3 + ((d - i) * ((i == 99 ? 256.0d : jArr[i + 1]) - d3));
            }
        }
        return new AbstractC2084y.C2085a(new C2087z(m18376r, this.f8355a + C2500p0.m18376r(Math.round((d2 / 256.0d) * this.f8358d), this.f8356b, this.f8358d - 1)));
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC2084y
    /* renamed from: i */
    public long mo19888i() {
        return this.f8357c;
    }
}
