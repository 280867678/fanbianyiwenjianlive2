package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.C2061C;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: com.google.android.exoplayer2.util.y */
/* loaded from: classes.dex */
public final class TimestampAdjuster {

    /* renamed from: a */
    public static final long f18512a = Long.MAX_VALUE;

    /* renamed from: b */
    private static final long f18513b = 8589934592L;

    /* renamed from: c */
    private long f18514c;

    /* renamed from: d */
    private long f18515d;

    /* renamed from: e */
    private volatile long f18516e = C2061C.f13111b;

    public TimestampAdjuster(long j) {
        m20121a(j);
    }

    /* renamed from: a */
    public synchronized void m20121a(long j) {
        Assertions.m20400b(this.f18516e == C2061C.f13111b);
        this.f18514c = j;
    }

    /* renamed from: a */
    public long m20122a() {
        return this.f18514c;
    }

    /* renamed from: b */
    public long m20120b() {
        if (this.f18516e != C2061C.f13111b) {
            return this.f18515d + this.f18516e;
        }
        long j = this.f18514c;
        return j != Long.MAX_VALUE ? j : C2061C.f13111b;
    }

    /* renamed from: c */
    public long m20118c() {
        if (this.f18514c == Long.MAX_VALUE) {
            return 0L;
        }
        return this.f18516e == C2061C.f13111b ? C2061C.f13111b : this.f18515d;
    }

    /* renamed from: d */
    public void m20116d() {
        this.f18516e = C2061C.f13111b;
    }

    /* renamed from: b */
    public long m20119b(long j) {
        if (j == C2061C.f13111b) {
            return C2061C.f13111b;
        }
        if (this.f18516e != C2061C.f13111b) {
            long e = m20113e(this.f18516e);
            long j2 = (IjkMediaMeta.f34421Z + e) / 8589934592L;
            long j3 = ((j2 - 1) * 8589934592L) + j;
            j += j2 * 8589934592L;
            if (Math.abs(j3 - e) < Math.abs(j - e)) {
                j = j3;
            }
        }
        return m20117c(m20115d(j));
    }

    /* renamed from: c */
    public long m20117c(long j) {
        if (j == C2061C.f13111b) {
            return C2061C.f13111b;
        }
        if (this.f18516e != C2061C.f13111b) {
            this.f18516e = j;
        } else {
            long j2 = this.f18514c;
            if (j2 != Long.MAX_VALUE) {
                this.f18515d = j2 - j;
            }
            synchronized (this) {
                this.f18516e = j;
                notifyAll();
            }
        }
        return j + this.f18515d;
    }

    /* renamed from: e */
    public synchronized void m20114e() throws InterruptedException {
        while (this.f18516e == C2061C.f13111b) {
            wait();
        }
    }

    /* renamed from: d */
    public static long m20115d(long j) {
        return (j * 1000000) / 90000;
    }

    /* renamed from: e */
    public static long m20113e(long j) {
        return (j * 90000) / 1000000;
    }
}
