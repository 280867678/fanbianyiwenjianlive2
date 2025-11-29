package p063c.p118i.p119a.p120a.p165p2;

import p485tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: c.i.a.a.p2.m0 */
/* loaded from: classes.dex */
public final class C2449m0 {

    /* renamed from: a */
    private long f10455a;

    /* renamed from: b */
    private long f10456b;

    /* renamed from: c */
    private volatile long f10457c = -9223372036854775807L;

    public C2449m0(long j) {
        mo8961h(j);
    }

    /* renamed from: f */
    public static long m11861f(long j) {
        return (j * 1000000) / 90000;
    }

    /* renamed from: i */
    public static long m11862i(long j) {
        return (j * 90000) / 1000000;
    }

    /* renamed from: j */
    public static long m11863j(long j) {
        return m11862i(j) % IjkMediaMeta.AV_CH_SURROUND_DIRECT_LEFT;
    }

    /* renamed from: a */
    public long mo8955a(long j) {
        if (j == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        if (this.f10457c != -9223372036854775807L) {
            this.f10457c = j;
        } else {
            long j2 = this.f10455a;
            if (j2 != Long.MAX_VALUE) {
                this.f10456b = j2 - j;
            }
            synchronized (this) {
                this.f10457c = j;
                notifyAll();
            }
        }
        return j + this.f10456b;
    }

    /* renamed from: b */
    public long mo8956b(long j) {
        if (j == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        if (this.f10457c != -9223372036854775807L) {
            long m11862i = m11862i(this.f10457c);
            long j2 = (IjkMediaMeta.AV_CH_WIDE_RIGHT + m11862i) / IjkMediaMeta.AV_CH_SURROUND_DIRECT_LEFT;
            long j3 = ((j2 - 1) * IjkMediaMeta.AV_CH_SURROUND_DIRECT_LEFT) + j;
            j += j2 * IjkMediaMeta.AV_CH_SURROUND_DIRECT_LEFT;
            if (Math.abs(j3 - m11862i) < Math.abs(j - m11862i)) {
                j = j3;
            }
        }
        return mo8955a(m11861f(j));
    }

    /* renamed from: c */
    public long mo8957c() {
        return this.f10455a;
    }

    /* renamed from: d */
    public long mo8958d() {
        if (this.f10457c != -9223372036854775807L) {
            return this.f10456b + this.f10457c;
        }
        long j = this.f10455a;
        if (j == Long.MAX_VALUE) {
            return -9223372036854775807L;
        }
        return j;
    }

    /* renamed from: e */
    public long mo8959e() {
        if (this.f10455a == Long.MAX_VALUE) {
            return 0L;
        }
        if (this.f10457c != -9223372036854775807L) {
            return this.f10456b;
        }
        return -9223372036854775807L;
    }

    /* renamed from: g */
    public void mo8960g() {
        this.f10457c = -9223372036854775807L;
    }

    /* renamed from: h */
    public synchronized void mo8961h(long j) {
        C2427f.m11767f(this.f10457c == -9223372036854775807L);
        this.f10455a = j;
    }

    /* renamed from: k */
    public synchronized void mo8962k() {
        while (this.f10457c == -9223372036854775807L) {
            wait();
        }
    }
}
