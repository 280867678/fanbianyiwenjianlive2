package p063c.p118i.p119a.p120a.p129i2.p135j0;

import p063c.p118i.p119a.p120a.p122c2.C1690d0;
import p063c.p118i.p119a.p120a.p129i2.AbstractC2060y;
import p063c.p118i.p119a.p120a.p129i2.C2063z;
import p063c.p118i.p119a.p120a.p165p2.C2437b0;
import p063c.p118i.p119a.p120a.p165p2.C2445f;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;
import p063c.p118i.p119a.p120a.p165p2.C2485u;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.i.a.a.i2.j0.i */
/* loaded from: classes.dex */
public final class C1927i implements AbstractC1924g {

    /* renamed from: a */
    private final long f8327a;

    /* renamed from: b */
    private final int f8328b;

    /* renamed from: c */
    private final long f8329c;

    /* renamed from: d */
    private final long f8330d;

    /* renamed from: e */
    private final long f8331e;

    /* renamed from: f */
    private final long[] f8332f;

    private C1927i(long j, int i, long j2) {
        this(j, i, j2, -1L, null);
    }

    private C1927i(long j, int i, long j2, long j3, long[] jArr) {
        this.f8327a = j;
        this.f8328b = i;
        this.f8329c = j2;
        this.f8332f = jArr;
        this.f8330d = j3;
        this.f8331e = j3 != -1 ? j + j3 : -1L;
    }

    /* renamed from: b */
    public static C1927i m19352b(long j, long j2, C1690d0.C1691a c1691a, C2437b0 c2437b0) {
        int m17617H;
        int i = c1691a.f7414g;
        int i2 = c1691a.f7411d;
        int m17594n = c2437b0.m17594n();
        if ((m17594n & 1) != 1 || (m17617H = c2437b0.m17617H()) == 0) {
            return null;
        }
        long m17438I0 = C2476p0.m17438I0(m17617H, i * 1000000, i2);
        if ((m17594n & 6) != 6) {
            return new C1927i(j2, c1691a.f7410c, m17438I0);
        }
        long m17619F = c2437b0.m17619F();
        long[] jArr = new long[100];
        for (int i3 = 0; i3 < 100; i3++) {
            jArr[i3] = c2437b0.m17621D();
        }
        if (j != -1) {
            long j3 = j2 + m17619F;
            if (j != j3) {
                StringBuilder sb = new StringBuilder(67);
                sb.append("XING data size mismatch: ");
                sb.append(j);
                sb.append(", ");
                sb.append(j3);
                C2485u.m17296h("XingSeeker", sb.toString());
            }
        }
        return new C1927i(j2, c1691a.f7410c, m17438I0, m17619F, jArr);
    }

    /* renamed from: c */
    private long m19351c(int i) {
        return (this.f8329c * i) / 100;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p135j0.AbstractC1924g
    /* renamed from: a */
    public long mo19353a(long j) {
        long j2 = j - this.f8327a;
        if (!mo18883f() || j2 <= this.f8328b) {
            return 0L;
        }
        long[] jArr = (long[]) C2445f.m17557h(this.f8332f);
        double d = (j2 * 256.0d) / this.f8330d;
        int m17389h = C2476p0.m17389h(jArr, (long) d, true, true);
        long m19351c = m19351c(m17389h);
        long j3 = jArr[m17389h];
        int i = m17389h + 1;
        long m19351c2 = m19351c(i);
        long j4 = m17389h == 99 ? 256L : jArr[i];
        return m19351c + Math.round((j3 == j4 ? 0.0d : (d - j3) / (j4 - j3)) * (m19351c2 - m19351c));
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p135j0.AbstractC1924g
    /* renamed from: d */
    public long mo19350d() {
        return this.f8331e;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC2060y
    /* renamed from: f */
    public boolean mo18883f() {
        return this.f8332f != null;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC2060y
    /* renamed from: h */
    public AbstractC2060y.C2061a mo18882h(long j) {
        long[] jArr;
        if (!mo18883f()) {
            return new AbstractC2060y.C2061a(new C2063z(0L, this.f8327a + this.f8328b));
        }
        long m17369r = C2476p0.m17369r(j, 0L, this.f8329c);
        double d = (m17369r * 100.0d) / this.f8329c;
        double d2 = 0.0d;
        if (d > 0.0d) {
            if (d >= 100.0d) {
                d2 = 256.0d;
            } else {
                int i = (int) d;
                double d3 = ((long[]) C2445f.m17557h(this.f8332f))[i];
                d2 = d3 + ((d - i) * ((i == 99 ? 256.0d : jArr[i + 1]) - d3));
            }
        }
        return new AbstractC2060y.C2061a(new C2063z(m17369r, this.f8327a + C2476p0.m17369r(Math.round((d2 / 256.0d) * this.f8330d), this.f8328b, this.f8330d - 1)));
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC2060y
    /* renamed from: i */
    public long mo18881i() {
        return this.f8329c;
    }
}
