package p063c.p120j.p121a.p122a.p167p2;

import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: c.j.a.a.p2.m0 */
/* loaded from: classes.dex */
public final class C2491m0 {

    /* renamed from: a */
    private long f10489a;

    /* renamed from: b */
    private long f10490b;

    /* renamed from: c */
    private volatile long f10491c = -9223372036854775807L;

    public C2491m0(long j) {
        m18488h(j);
    }

    /* renamed from: f */
    public static long m18490f(long j) {
        return (j * 1000000) / 90000;
    }

    /* renamed from: i */
    public static long m18487i(long j) {
        return (j * 90000) / 1000000;
    }

    /* renamed from: j */
    public static long m18486j(long j) {
        return m18487i(j) % IjkMediaMeta.AV_CH_SURROUND_DIRECT_LEFT;
    }

    /* renamed from: a */
    public long m18495a(long j) {
        if (j == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        if (this.f10491c != -9223372036854775807L) {
            this.f10491c = j;
        } else {
            long j2 = this.f10489a;
            if (j2 != Long.MAX_VALUE) {
                this.f10490b = j2 - j;
            }
            synchronized (this) {
                this.f10491c = j;
                notifyAll();
            }
        }
        return j + this.f10490b;
    }

    /* renamed from: b */
    public long m18494b(long j) {
        if (j == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        if (this.f10491c != -9223372036854775807L) {
            long m18487i = m18487i(this.f10491c);
            long j2 = (IjkMediaMeta.AV_CH_WIDE_RIGHT + m18487i) / IjkMediaMeta.AV_CH_SURROUND_DIRECT_LEFT;
            long j3 = ((j2 - 1) * IjkMediaMeta.AV_CH_SURROUND_DIRECT_LEFT) + j;
            j += j2 * IjkMediaMeta.AV_CH_SURROUND_DIRECT_LEFT;
            if (Math.abs(j3 - m18487i) < Math.abs(j - m18487i)) {
                j = j3;
            }
        }
        return m18495a(m18490f(j));
    }

    /* renamed from: c */
    public long m18493c() {
        return this.f10489a;
    }

    /* renamed from: d */
    public long m18492d() {
        if (this.f10491c != -9223372036854775807L) {
            return this.f10490b + this.f10491c;
        }
        long j = this.f10489a;
        if (j == Long.MAX_VALUE) {
            return -9223372036854775807L;
        }
        return j;
    }

    /* renamed from: e */
    public long m18491e() {
        if (this.f10489a == Long.MAX_VALUE) {
            return 0L;
        }
        if (this.f10491c != -9223372036854775807L) {
            return this.f10490b;
        }
        return -9223372036854775807L;
    }

    /* renamed from: g */
    public void m18489g() {
        this.f10491c = -9223372036854775807L;
    }

    /* renamed from: h */
    public synchronized void m18488h(long j) {
        C2469f.m18566f(this.f10491c == -9223372036854775807L);
        this.f10489a = j;
    }

    /* renamed from: k */
    public synchronized void m18485k() {
        while (this.f10491c == -9223372036854775807L) {
            wait();
        }
    }
}
