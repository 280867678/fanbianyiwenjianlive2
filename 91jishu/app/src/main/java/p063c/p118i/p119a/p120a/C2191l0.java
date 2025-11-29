package p063c.p118i.p119a.p120a;

import android.os.SystemClock;
import p063c.p118i.p119a.p120a.C1603a1;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;
import p063c.p118i.p182b.p186d.C2766d;

/* renamed from: c.i.a.a.l0 */
/* loaded from: classes.dex */
public final class C2191l0 implements AbstractC2538y0 {

    /* renamed from: a */
    private final float f9356a;

    /* renamed from: b */
    private final float f9357b;

    /* renamed from: c */
    private final long f9358c;

    /* renamed from: d */
    private final float f9359d;

    /* renamed from: e */
    private final long f9360e;

    /* renamed from: f */
    private final long f9361f;

    /* renamed from: g */
    private final float f9362g;

    /* renamed from: h */
    private long f9363h;

    /* renamed from: i */
    private long f9364i;

    /* renamed from: j */
    private long f9365j;

    /* renamed from: k */
    private long f9366k;

    /* renamed from: l */
    private long f9367l;

    /* renamed from: m */
    private long f9368m;

    /* renamed from: n */
    private float f9369n;

    /* renamed from: o */
    private float f9370o;

    /* renamed from: p */
    private float f9371p;

    /* renamed from: q */
    private long f9372q;

    /* renamed from: r */
    private long f9373r;

    /* renamed from: s */
    private long f9374s;

    /* renamed from: c.i.a.a.l0$b */
    /* loaded from: classes.dex */
    public static final class C2193b {

        /* renamed from: a */
        private float f9375a = 0.97f;

        /* renamed from: b */
        private float f9376b = 1.03f;

        /* renamed from: c */
        private long f9377c = 1000;

        /* renamed from: d */
        private float f9378d = 1.0E-7f;

        /* renamed from: e */
        private long f9379e = C1856i0.m19599c(20);

        /* renamed from: f */
        private long f9380f = C1856i0.m19599c(500);

        /* renamed from: g */
        private float f9381g = 0.999f;

        /* renamed from: a */
        public C2191l0 m18511a() {
            return new C2191l0(this.f9375a, this.f9376b, this.f9377c, this.f9378d, this.f9379e, this.f9380f, this.f9381g);
        }
    }

    private C2191l0(float f, float f2, long j, float f3, long j2, long j3, float f4) {
        this.f9356a = f;
        this.f9357b = f2;
        this.f9358c = j;
        this.f9359d = f3;
        this.f9360e = j2;
        this.f9361f = j3;
        this.f9362g = f4;
        this.f9363h = -9223372036854775807L;
        this.f9364i = -9223372036854775807L;
        this.f9366k = -9223372036854775807L;
        this.f9367l = -9223372036854775807L;
        this.f9370o = f;
        this.f9369n = f2;
        this.f9371p = 1.0f;
        this.f9372q = -9223372036854775807L;
        this.f9365j = -9223372036854775807L;
        this.f9368m = -9223372036854775807L;
        this.f9373r = -9223372036854775807L;
        this.f9374s = -9223372036854775807L;
    }

    /* renamed from: f */
    private void m18515f(long j) {
        long j2 = this.f9373r + (this.f9374s * 3);
        if (this.f9368m > j2) {
            float m19599c = (float) C1856i0.m19599c(this.f9358c);
            this.f9368m = C2766d.m16095c(j2, this.f9365j, this.f9368m - (((this.f9371p - 1.0f) * m19599c) + ((this.f9369n - 1.0f) * m19599c)));
            return;
        }
        long m17369r = C2476p0.m17369r(j - (Math.max(0.0f, this.f9371p - 1.0f) / this.f9359d), this.f9368m, j2);
        this.f9368m = m17369r;
        long j3 = this.f9367l;
        if (j3 == -9223372036854775807L || m17369r <= j3) {
            return;
        }
        this.f9368m = j3;
    }

    /* renamed from: g */
    private void m18514g() {
        long j = this.f9363h;
        if (j != -9223372036854775807L) {
            long j2 = this.f9364i;
            if (j2 != -9223372036854775807L) {
                j = j2;
            }
            long j3 = this.f9366k;
            if (j3 != -9223372036854775807L && j < j3) {
                j = j3;
            }
            long j4 = this.f9367l;
            if (j4 != -9223372036854775807L && j > j4) {
                j = j4;
            }
        } else {
            j = -9223372036854775807L;
        }
        if (this.f9365j == j) {
            return;
        }
        this.f9365j = j;
        this.f9368m = j;
        this.f9373r = -9223372036854775807L;
        this.f9374s = -9223372036854775807L;
        this.f9372q = -9223372036854775807L;
    }

    /* renamed from: h */
    private static long m18513h(long j, long j2, float f) {
        return (((float) j) * f) + ((1.0f - f) * ((float) j2));
    }

    /* renamed from: i */
    private void m18512i(long j, long j2) {
        long m18513h;
        long j3 = j - j2;
        long j4 = this.f9373r;
        if (j4 == -9223372036854775807L) {
            this.f9373r = j3;
            m18513h = 0;
        } else {
            long max = Math.max(j3, m18513h(j4, j3, this.f9362g));
            this.f9373r = max;
            m18513h = m18513h(this.f9374s, Math.abs(j3 - max), this.f9362g);
        }
        this.f9374s = m18513h;
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2538y0
    /* renamed from: a */
    public void mo16837a(C1603a1.C1609f c1609f) {
        this.f9363h = C1856i0.m19599c(c1609f.f7186b);
        this.f9366k = C1856i0.m19599c(c1609f.f7187c);
        this.f9367l = C1856i0.m19599c(c1609f.f7188d);
        float f = c1609f.f7189e;
        if (f == -3.4028235E38f) {
            f = this.f9356a;
        }
        this.f9370o = f;
        float f2 = c1609f.f7190f;
        if (f2 == -3.4028235E38f) {
            f2 = this.f9357b;
        }
        this.f9369n = f2;
        m18514g();
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2538y0
    /* renamed from: b */
    public float mo16836b(long j, long j2) {
        if (this.f9363h == -9223372036854775807L) {
            return 1.0f;
        }
        m18512i(j, j2);
        if (this.f9372q != -9223372036854775807L && SystemClock.elapsedRealtime() - this.f9372q < this.f9358c) {
            return this.f9371p;
        }
        this.f9372q = SystemClock.elapsedRealtime();
        m18515f(j);
        long j3 = j - this.f9368m;
        if (Math.abs(j3) < this.f9360e) {
            this.f9371p = 1.0f;
        } else {
            this.f9371p = C2476p0.m17373p((this.f9359d * ((float) j3)) + 1.0f, this.f9370o, this.f9369n);
        }
        return this.f9371p;
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2538y0
    /* renamed from: c */
    public long mo16835c() {
        return this.f9368m;
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2538y0
    /* renamed from: d */
    public void mo16834d() {
        long j = this.f9368m;
        if (j == -9223372036854775807L) {
            return;
        }
        long j2 = j + this.f9361f;
        this.f9368m = j2;
        long j3 = this.f9367l;
        if (j3 != -9223372036854775807L && j2 > j3) {
            this.f9368m = j3;
        }
        this.f9372q = -9223372036854775807L;
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2538y0
    /* renamed from: e */
    public void mo16833e(long j) {
        this.f9364i = j;
        m18514g();
    }
}
