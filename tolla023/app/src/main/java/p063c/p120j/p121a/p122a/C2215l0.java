package p063c.p120j.p121a.p122a;

import android.os.SystemClock;
import p063c.p120j.p121a.p122a.C1627a1;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;
import p063c.p120j.p184b.p188d.C2790d;

/* renamed from: c.j.a.a.l0 */
/* loaded from: classes.dex */
public final class C2215l0 implements AbstractC2562y0 {

    /* renamed from: a */
    private final float f9384a;

    /* renamed from: b */
    private final float f9385b;

    /* renamed from: c */
    private final long f9386c;

    /* renamed from: d */
    private final float f9387d;

    /* renamed from: e */
    private final long f9388e;

    /* renamed from: f */
    private final long f9389f;

    /* renamed from: g */
    private final float f9390g;

    /* renamed from: h */
    private long f9391h;

    /* renamed from: i */
    private long f9392i;

    /* renamed from: j */
    private long f9393j;

    /* renamed from: k */
    private long f9394k;

    /* renamed from: l */
    private long f9395l;

    /* renamed from: m */
    private long f9396m;

    /* renamed from: n */
    private float f9397n;

    /* renamed from: o */
    private float f9398o;

    /* renamed from: p */
    private float f9399p;

    /* renamed from: q */
    private long f9400q;

    /* renamed from: r */
    private long f9401r;

    /* renamed from: s */
    private long f9402s;

    /* renamed from: c.j.a.a.l0$b */
    /* loaded from: classes.dex */
    public static final class C2217b {

        /* renamed from: a */
        private float f9403a = 0.97f;

        /* renamed from: b */
        private float f9404b = 1.03f;

        /* renamed from: c */
        private long f9405c = 1000;

        /* renamed from: d */
        private float f9406d = 1.0E-7f;

        /* renamed from: e */
        private long f9407e = C1880i0.m20606c(20);

        /* renamed from: f */
        private long f9408f = C1880i0.m20606c(500);

        /* renamed from: g */
        private float f9409g = 0.999f;

        /* renamed from: a */
        public C2215l0 m19518a() {
            return new C2215l0(this.f9403a, this.f9404b, this.f9405c, this.f9406d, this.f9407e, this.f9408f, this.f9409g);
        }
    }

    private C2215l0(float f, float f2, long j, float f3, long j2, long j3, float f4) {
        this.f9384a = f;
        this.f9385b = f2;
        this.f9386c = j;
        this.f9387d = f3;
        this.f9388e = j2;
        this.f9389f = j3;
        this.f9390g = f4;
        this.f9391h = -9223372036854775807L;
        this.f9392i = -9223372036854775807L;
        this.f9394k = -9223372036854775807L;
        this.f9395l = -9223372036854775807L;
        this.f9398o = f;
        this.f9397n = f2;
        this.f9399p = 1.0f;
        this.f9400q = -9223372036854775807L;
        this.f9393j = -9223372036854775807L;
        this.f9396m = -9223372036854775807L;
        this.f9401r = -9223372036854775807L;
        this.f9402s = -9223372036854775807L;
    }

    /* renamed from: f */
    private void m19522f(long j) {
        long j2 = this.f9401r + (this.f9402s * 3);
        if (this.f9396m > j2) {
            float m20606c = (float) C1880i0.m20606c(this.f9386c);
            this.f9396m = C2790d.m17102c(j2, this.f9393j, this.f9396m - (((this.f9399p - 1.0f) * m20606c) + ((this.f9397n - 1.0f) * m20606c)));
            return;
        }
        long m18376r = C2500p0.m18376r(j - (Math.max(0.0f, this.f9399p - 1.0f) / this.f9387d), this.f9396m, j2);
        this.f9396m = m18376r;
        long j3 = this.f9395l;
        if (j3 == -9223372036854775807L || m18376r <= j3) {
            return;
        }
        this.f9396m = j3;
    }

    /* renamed from: g */
    private void m19521g() {
        long j = this.f9391h;
        if (j != -9223372036854775807L) {
            long j2 = this.f9392i;
            if (j2 != -9223372036854775807L) {
                j = j2;
            }
            long j3 = this.f9394k;
            if (j3 != -9223372036854775807L && j < j3) {
                j = j3;
            }
            long j4 = this.f9395l;
            if (j4 != -9223372036854775807L && j > j4) {
                j = j4;
            }
        } else {
            j = -9223372036854775807L;
        }
        if (this.f9393j == j) {
            return;
        }
        this.f9393j = j;
        this.f9396m = j;
        this.f9401r = -9223372036854775807L;
        this.f9402s = -9223372036854775807L;
        this.f9400q = -9223372036854775807L;
    }

    /* renamed from: h */
    private static long m19520h(long j, long j2, float f) {
        return (((float) j) * f) + ((1.0f - f) * ((float) j2));
    }

    /* renamed from: i */
    private void m19519i(long j, long j2) {
        long m19520h;
        long j3 = j - j2;
        long j4 = this.f9401r;
        if (j4 == -9223372036854775807L) {
            this.f9401r = j3;
            m19520h = 0;
        } else {
            long max = Math.max(j3, m19520h(j4, j3, this.f9390g));
            this.f9401r = max;
            m19520h = m19520h(this.f9402s, Math.abs(j3 - max), this.f9390g);
        }
        this.f9402s = m19520h;
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2562y0
    /* renamed from: a */
    public void mo17844a(C1627a1.C1633f c1633f) {
        this.f9391h = C1880i0.m20606c(c1633f.f7214b);
        this.f9394k = C1880i0.m20606c(c1633f.f7215c);
        this.f9395l = C1880i0.m20606c(c1633f.f7216d);
        float f = c1633f.f7217e;
        if (f == -3.4028235E38f) {
            f = this.f9384a;
        }
        this.f9398o = f;
        float f2 = c1633f.f7218f;
        if (f2 == -3.4028235E38f) {
            f2 = this.f9385b;
        }
        this.f9397n = f2;
        m19521g();
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2562y0
    /* renamed from: b */
    public float mo17843b(long j, long j2) {
        if (this.f9391h == -9223372036854775807L) {
            return 1.0f;
        }
        m19519i(j, j2);
        if (this.f9400q != -9223372036854775807L && SystemClock.elapsedRealtime() - this.f9400q < this.f9386c) {
            return this.f9399p;
        }
        this.f9400q = SystemClock.elapsedRealtime();
        m19522f(j);
        long j3 = j - this.f9396m;
        if (Math.abs(j3) < this.f9388e) {
            this.f9399p = 1.0f;
        } else {
            this.f9399p = C2500p0.m18380p((this.f9387d * ((float) j3)) + 1.0f, this.f9398o, this.f9397n);
        }
        return this.f9399p;
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2562y0
    /* renamed from: c */
    public long mo17842c() {
        return this.f9396m;
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2562y0
    /* renamed from: d */
    public void mo17841d() {
        long j = this.f9396m;
        if (j == -9223372036854775807L) {
            return;
        }
        long j2 = j + this.f9389f;
        this.f9396m = j2;
        long j3 = this.f9395l;
        if (j3 != -9223372036854775807L && j2 > j3) {
            this.f9396m = j3;
        }
        this.f9400q = -9223372036854775807L;
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2562y0
    /* renamed from: e */
    public void mo17840e(long j) {
        this.f9392i = j;
        m19521g();
    }
}
