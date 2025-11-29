package p063c.p118i.p119a.p120a.p129i2.p139n0;

import p063c.p118i.p119a.p120a.p129i2.AbstractC1910k;
import p063c.p118i.p119a.p120a.p129i2.C2041x;
import p063c.p118i.p119a.p120a.p165p2.C2419b0;
import p063c.p118i.p119a.p120a.p165p2.C2449m0;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;

/* renamed from: c.i.a.a.i2.n0.a0 */
/* loaded from: classes.dex */
final class C1967a0 {

    /* renamed from: c */
    private boolean f8586c;

    /* renamed from: d */
    private boolean f8587d;

    /* renamed from: e */
    private boolean f8588e;

    /* renamed from: a */
    private final C2449m0 f8584a = new C2449m0(0);

    /* renamed from: f */
    private long f8589f = -9223372036854775807L;

    /* renamed from: g */
    private long f8590g = -9223372036854775807L;

    /* renamed from: h */
    private long f8591h = -9223372036854775807L;

    /* renamed from: b */
    private final C2419b0 f8585b = new C2419b0();

    /* renamed from: a */
    private static boolean m9483a(byte[] bArr) {
        return (bArr[0] & 196) == 68 && (bArr[2] & 4) == 4 && (bArr[4] & 4) == 4 && (bArr[5] & 1) == 1 && (bArr[8] & 3) == 3;
    }

    /* renamed from: b */
    private int m9484b(AbstractC1910k abstractC1910k) {
        this.f8585b.mo8862M(C2458p0.f10471f);
        this.f8586c = true;
        abstractC1910k.mo7650k();
        return 0;
    }

    /* renamed from: f */
    private int m9485f(byte[] bArr, int i) {
        return (bArr[i + 3] & 255) | ((bArr[i] & 255) << 24) | ((bArr[i + 1] & 255) << 16) | ((bArr[i + 2] & 255) << 8);
    }

    /* renamed from: h */
    private int m9486h(AbstractC1910k abstractC1910k, C2041x c2041x) {
        int min = (int) Math.min(20000L, abstractC1910k.mo7642b());
        long j = 0;
        if (abstractC1910k.getPosition() != j) {
            c2041x.f9021a = j;
            return 1;
        }
        this.f8585b.mo8861L(min);
        abstractC1910k.mo7650k();
        abstractC1910k.mo7653o(this.f8585b.mo8870d(), 0, min);
        this.f8589f = m9487i(this.f8585b);
        this.f8587d = true;
        return 0;
    }

    /* renamed from: i */
    private long m9487i(C2419b0 c2419b0) {
        int mo8872f = c2419b0.mo8872f();
        for (int mo8871e = c2419b0.mo8871e(); mo8871e < mo8872f - 3; mo8871e++) {
            if (m9485f(c2419b0.mo8870d(), mo8871e) == 442) {
                c2419b0.mo8865P(mo8871e + 4);
                long m9490l = m9490l(c2419b0);
                if (m9490l != -9223372036854775807L) {
                    return m9490l;
                }
            }
        }
        return -9223372036854775807L;
    }

    /* renamed from: j */
    private int m9488j(AbstractC1910k abstractC1910k, C2041x c2041x) {
        long mo7642b = abstractC1910k.mo7642b();
        int min = (int) Math.min(20000L, mo7642b);
        long j = mo7642b - min;
        if (abstractC1910k.getPosition() != j) {
            c2041x.f9021a = j;
            return 1;
        }
        this.f8585b.mo8861L(min);
        abstractC1910k.mo7650k();
        abstractC1910k.mo7653o(this.f8585b.mo8870d(), 0, min);
        this.f8590g = m9489k(this.f8585b);
        this.f8588e = true;
        return 0;
    }

    /* renamed from: k */
    private long m9489k(C2419b0 c2419b0) {
        int mo8871e = c2419b0.mo8871e();
        for (int mo8872f = c2419b0.mo8872f() - 4; mo8872f >= mo8871e; mo8872f--) {
            if (m9485f(c2419b0.mo8870d(), mo8872f) == 442) {
                c2419b0.mo8865P(mo8872f + 4);
                long m9490l = m9490l(c2419b0);
                if (m9490l != -9223372036854775807L) {
                    return m9490l;
                }
            }
        }
        return -9223372036854775807L;
    }

    /* renamed from: l */
    public static long m9490l(C2419b0 c2419b0) {
        int mo8871e = c2419b0.mo8871e();
        if (c2419b0.mo8867a() < 9) {
            return -9223372036854775807L;
        }
        byte[] bArr = new byte[9];
        c2419b0.mo8876j(bArr, 0, 9);
        c2419b0.mo8865P(mo8871e);
        if (m9483a(bArr)) {
            return m9491m(bArr);
        }
        return -9223372036854775807L;
    }

    /* renamed from: m */
    private static long m9491m(byte[] bArr) {
        return (((bArr[0] & 56) >> 3) << 30) | ((bArr[0] & 3) << 28) | ((bArr[1] & 255) << 20) | (((bArr[2] & 248) >> 3) << 15) | ((bArr[2] & 3) << 13) | ((bArr[3] & 255) << 5) | ((bArr[4] & 248) >> 3);
    }

    /* renamed from: c */
    public long mo7765c() {
        return this.f8591h;
    }

    /* renamed from: d */
    public C2449m0 mo7766d() {
        return this.f8584a;
    }

    /* renamed from: e */
    public boolean mo7767e() {
        return this.f8586c;
    }

    /* renamed from: g */
    public int mo7768g(AbstractC1910k abstractC1910k, C2041x c2041x) {
        if (!this.f8588e) {
            return m9488j(abstractC1910k, c2041x);
        }
        if (this.f8590g == -9223372036854775807L) {
            return m9484b(abstractC1910k);
        }
        if (!this.f8587d) {
            return m9486h(abstractC1910k, c2041x);
        }
        long j = this.f8589f;
        if (j == -9223372036854775807L) {
            return m9484b(abstractC1910k);
        }
        this.f8591h = this.f8584a.mo8956b(this.f8590g) - this.f8584a.mo8956b(j);
        return m9484b(abstractC1910k);
    }
}
