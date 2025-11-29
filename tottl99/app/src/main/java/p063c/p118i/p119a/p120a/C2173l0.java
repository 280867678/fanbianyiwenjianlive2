package p063c.p118i.p119a.p120a;

import android.os.SystemClock;
import p063c.p118i.p119a.p120a.C1585a1;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;
import p063c.p118i.p182b.p186d.C2748d;

/* renamed from: c.i.a.a.l0 */
/* loaded from: classes.dex */
public final class C2173l0 implements AbstractC2520y0 {

    /* renamed from: a */
    private final float f9350a;

    /* renamed from: b */
    private final float f9351b;

    /* renamed from: c */
    private final long f9352c;

    /* renamed from: d */
    private final float f9353d;

    /* renamed from: e */
    private final long f9354e;

    /* renamed from: f */
    private final long f9355f;

    /* renamed from: g */
    private final float f9356g;

    /* renamed from: h */
    private long f9357h;

    /* renamed from: i */
    private long f9358i;

    /* renamed from: j */
    private long f9359j;

    /* renamed from: k */
    private long f9360k;

    /* renamed from: l */
    private long f9361l;

    /* renamed from: m */
    private long f9362m;

    /* renamed from: n */
    private float f9363n;

    /* renamed from: o */
    private float f9364o;

    /* renamed from: p */
    private float f9365p;

    /* renamed from: q */
    private long f9366q;

    /* renamed from: r */
    private long f9367r;

    /* renamed from: s */
    private long f9368s;

    /* renamed from: c.i.a.a.l0$b */
    /* loaded from: classes.dex */
    public static final class C2175b {

        /* renamed from: a */
        private float f9369a = 0.97f;

        /* renamed from: b */
        private float f9370b = 1.03f;

        /* renamed from: c */
        private long f9371c = 1000;

        /* renamed from: d */
        private float f9372d = 1.0E-7f;

        /* renamed from: e */
        private long f9373e = C1838i0.m8817c(20);

        /* renamed from: f */
        private long f9374f = C1838i0.m8817c(500);

        /* renamed from: g */
        private float f9375g = 0.999f;

        /* renamed from: a */
        public C2173l0 mo8202a() {
            return new C2173l0(this.f9369a, this.f9370b, this.f9371c, this.f9372d, this.f9373e, this.f9374f, this.f9375g);
        }
    }

    private C2173l0(float f, float f2, long j, float f3, long j2, long j3, float f4) {
        this.f9350a = f;
        this.f9351b = f2;
        this.f9352c = j;
        this.f9353d = f3;
        this.f9354e = j2;
        this.f9355f = j3;
        this.f9356g = f4;
        this.f9357h = -9223372036854775807L;
        this.f9358i = -9223372036854775807L;
        this.f9360k = -9223372036854775807L;
        this.f9361l = -9223372036854775807L;
        this.f9364o = f;
        this.f9363n = f2;
        this.f9365p = 1.0f;
        this.f9366q = -9223372036854775807L;
        this.f9359j = -9223372036854775807L;
        this.f9362m = -9223372036854775807L;
        this.f9367r = -9223372036854775807L;
        this.f9368s = -9223372036854775807L;
    }

    /* renamed from: f */
    private void m10362f(long j) {
        long j2 = this.f9367r + (this.f9368s * 3);
        if (this.f9362m > j2) {
            float m8817c = (float) C1838i0.m8817c(this.f9352c);
            this.f9362m = C2748d.m13445c(j2, this.f9359j, this.f9362m - (((this.f9365p - 1.0f) * m8817c) + ((this.f9363n - 1.0f) * m8817c)));
            return;
        }
        long m11980r = C2458p0.m11980r(j - (Math.max(0.0f, this.f9365p - 1.0f) / this.f9353d), this.f9362m, j2);
        this.f9362m = m11980r;
        long j3 = this.f9361l;
        if (j3 == -9223372036854775807L || m11980r <= j3) {
            return;
        }
        this.f9362m = j3;
    }

    /* renamed from: g */
    private void m10363g() {
        long j = this.f9357h;
        if (j != -9223372036854775807L) {
            long j2 = this.f9358i;
            if (j2 != -9223372036854775807L) {
                j = j2;
            }
            long j3 = this.f9360k;
            if (j3 != -9223372036854775807L && j < j3) {
                j = j3;
            }
            long j4 = this.f9361l;
            if (j4 != -9223372036854775807L && j > j4) {
                j = j4;
            }
        } else {
            j = -9223372036854775807L;
        }
        if (this.f9359j == j) {
            return;
        }
        this.f9359j = j;
        this.f9362m = j;
        this.f9367r = -9223372036854775807L;
        this.f9368s = -9223372036854775807L;
        this.f9366q = -9223372036854775807L;
    }

    /* renamed from: h */
    private static long m10364h(long j, long j2, float f) {
        return (((float) j) * f) + ((1.0f - f) * ((float) j2));
    }

    /* renamed from: i */
    private void m10365i(long j, long j2) {
        long m10364h;
        long j3 = j - j2;
        long j4 = this.f9367r;
        if (j4 == -9223372036854775807L) {
            this.f9367r = j3;
            m10364h = 0;
        } else {
            long max = Math.max(j3, m10364h(j4, j3, this.f9356g));
            this.f9367r = max;
            m10364h = m10364h(this.f9368s, Math.abs(j3 - max), this.f9356g);
        }
        this.f9368s = m10364h;
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2520y0
    /* renamed from: a */
    public void mo8197a(C1585a1.C1591f c1591f) {
        this.f9357h = C1838i0.m8817c(c1591f.f7180b);
        this.f9360k = C1838i0.m8817c(c1591f.f7181c);
        this.f9361l = C1838i0.m8817c(c1591f.f7182d);
        float f = c1591f.f7183e;
        if (f == -3.4028235E38f) {
            f = this.f9350a;
        }
        this.f9364o = f;
        float f2 = c1591f.f7184f;
        if (f2 == -3.4028235E38f) {
            f2 = this.f9351b;
        }
        this.f9363n = f2;
        m10363g();
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2520y0
    /* renamed from: b */
    public float mo8198b(long j, long j2) {
        if (this.f9357h == -9223372036854775807L) {
            return 1.0f;
        }
        m10365i(j, j2);
        if (this.f9366q != -9223372036854775807L && SystemClock.elapsedRealtime() - this.f9366q < this.f9352c) {
            return this.f9365p;
        }
        this.f9366q = SystemClock.elapsedRealtime();
        m10362f(j);
        long j3 = j - this.f9362m;
        if (Math.abs(j3) < this.f9354e) {
            this.f9365p = 1.0f;
        } else {
            this.f9365p = C2458p0.m11976p((this.f9353d * ((float) j3)) + 1.0f, this.f9364o, this.f9363n);
        }
        return this.f9365p;
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2520y0
    /* renamed from: c */
    public long mo8199c() {
        return this.f9362m;
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2520y0
    /* renamed from: d */
    public void mo8200d() {
        long j = this.f9362m;
        if (j == -9223372036854775807L) {
            return;
        }
        long j2 = j + this.f9355f;
        this.f9362m = j2;
        long j3 = this.f9361l;
        if (j3 != -9223372036854775807L && j2 > j3) {
            this.f9362m = j3;
        }
        this.f9366q = -9223372036854775807L;
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2520y0
    /* renamed from: e */
    public void mo8201e(long j) {
        this.f9358i = j;
        m10363g();
    }
}
