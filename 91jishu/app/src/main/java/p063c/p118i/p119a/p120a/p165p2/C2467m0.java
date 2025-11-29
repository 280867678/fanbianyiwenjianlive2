package p063c.p118i.p119a.p120a.p165p2;

import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: c.i.a.a.p2.m0 */
/* loaded from: classes.dex */
public final class C2467m0 {

    /* renamed from: a */
    private long f10461a;

    /* renamed from: b */
    private long f10462b;

    /* renamed from: c */
    private volatile long f10463c = -9223372036854775807L;

    public C2467m0(long j) {
        m17481h(j);
    }

    /* renamed from: f */
    public static long m17483f(long j) {
        return (j * 1000000) / 90000;
    }

    /* renamed from: i */
    public static long m17480i(long j) {
        return (j * 90000) / 1000000;
    }

    /* renamed from: j */
    public static long m17479j(long j) {
        return m17480i(j) % IjkMediaMeta.AV_CH_SURROUND_DIRECT_LEFT;
    }

    /* renamed from: a */
    public long m17488a(long j) {
        if (j == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        if (this.f10463c != -9223372036854775807L) {
            this.f10463c = j;
        } else {
            long j2 = this.f10461a;
            if (j2 != Long.MAX_VALUE) {
                this.f10462b = j2 - j;
            }
            synchronized (this) {
                this.f10463c = j;
                notifyAll();
            }
        }
        return j + this.f10462b;
    }

    /* renamed from: b */
    public long m17487b(long j) {
        if (j == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        if (this.f10463c != -9223372036854775807L) {
            long m17480i = m17480i(this.f10463c);
            long j2 = (IjkMediaMeta.AV_CH_WIDE_RIGHT + m17480i) / IjkMediaMeta.AV_CH_SURROUND_DIRECT_LEFT;
            long j3 = ((j2 - 1) * IjkMediaMeta.AV_CH_SURROUND_DIRECT_LEFT) + j;
            j += j2 * IjkMediaMeta.AV_CH_SURROUND_DIRECT_LEFT;
            if (Math.abs(j3 - m17480i) < Math.abs(j - m17480i)) {
                j = j3;
            }
        }
        return m17488a(m17483f(j));
    }

    /* renamed from: c */
    public long m17486c() {
        return this.f10461a;
    }

    /* renamed from: d */
    public long m17485d() {
        if (this.f10463c != -9223372036854775807L) {
            return this.f10462b + this.f10463c;
        }
        long j = this.f10461a;
        if (j == Long.MAX_VALUE) {
            return -9223372036854775807L;
        }
        return j;
    }

    /* renamed from: e */
    public long m17484e() {
        if (this.f10461a == Long.MAX_VALUE) {
            return 0L;
        }
        if (this.f10463c != -9223372036854775807L) {
            return this.f10462b;
        }
        return -9223372036854775807L;
    }

    /* renamed from: g */
    public void m17482g() {
        this.f10463c = -9223372036854775807L;
    }

    /* renamed from: h */
    public synchronized void m17481h(long j) {
        C2445f.m17559f(this.f10463c == -9223372036854775807L);
        this.f10461a = j;
    }

    /* renamed from: k */
    public synchronized void m17478k() {
        while (this.f10463c == -9223372036854775807L) {
            wait();
        }
    }
}
