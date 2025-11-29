package com.google.android.exoplayer2.util;

import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* loaded from: classes.dex */
public final class TimestampAdjuster {

    /* renamed from: a */
    public boolean f19573a;

    /* renamed from: b */
    public long f19574b;

    /* renamed from: c */
    public long f19575c;

    /* renamed from: d */
    public long f19576d = -9223372036854775807L;

    public TimestampAdjuster(long j) {
        this.f19574b = j;
    }

    /* renamed from: e */
    public static long m25375e(long j) {
        return (j * 90000) / 1000000;
    }

    /* renamed from: f */
    public static long m25374f(long j) {
        return m25375e(j) % IjkMediaMeta.AV_CH_SURROUND_DIRECT_LEFT;
    }

    /* renamed from: a */
    public synchronized void m25381a(boolean z, long j) throws InterruptedException {
        if (z) {
            try {
                if (!this.f19573a) {
                    this.f19574b = j;
                    this.f19573a = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (!z || j != this.f19574b) {
            while (this.f19576d == -9223372036854775807L) {
                wait();
            }
        }
    }

    /* renamed from: b */
    public synchronized long m25380b() {
        long j;
        j = -9223372036854775807L;
        if (this.f19576d != -9223372036854775807L) {
            j = this.f19575c + this.f19576d;
        } else if (this.f19574b != Long.MAX_VALUE) {
            j = this.f19574b;
        }
        return j;
    }

    /* renamed from: c */
    public synchronized long m25378c() {
        long j;
        j = -9223372036854775807L;
        if (this.f19574b == Long.MAX_VALUE) {
            j = 0;
        } else if (this.f19576d != -9223372036854775807L) {
            j = this.f19575c;
        }
        return j;
    }

    /* renamed from: d */
    public synchronized void m25376d(long j) {
        this.f19574b = j;
        this.f19576d = -9223372036854775807L;
        this.f19573a = false;
    }

    /* renamed from: c */
    public static long m25377c(long j) {
        return (j * 1000000) / 90000;
    }

    /* renamed from: b */
    public synchronized long m25379b(long j) {
        if (j == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        if (this.f19576d != -9223372036854775807L) {
            long e = m25375e(this.f19576d);
            long j2 = (IjkMediaMeta.AV_CH_WIDE_RIGHT + e) / IjkMediaMeta.AV_CH_SURROUND_DIRECT_LEFT;
            long j3 = ((j2 - 1) * IjkMediaMeta.AV_CH_SURROUND_DIRECT_LEFT) + j;
            j += j2 * IjkMediaMeta.AV_CH_SURROUND_DIRECT_LEFT;
            if (Math.abs(j3 - e) < Math.abs(j - e)) {
                j = j3;
            }
        }
        return m25382a(m25377c(j));
    }

    /* renamed from: a */
    public synchronized long m25383a() {
        return this.f19574b;
    }

    /* renamed from: a */
    public synchronized long m25382a(long j) {
        if (j == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        if (this.f19576d != -9223372036854775807L) {
            this.f19576d = j;
        } else {
            if (this.f19574b != Long.MAX_VALUE) {
                this.f19575c = this.f19574b - j;
            }
            this.f19576d = j;
            notifyAll();
        }
        return j + this.f19575c;
    }
}
