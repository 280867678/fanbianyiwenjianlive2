package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.C2423C;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: com.google.android.exoplayer2.util.y */
/* loaded from: classes.dex */
public final class TimestampAdjuster {

    /* renamed from: a */
    public static final long f20538a = Long.MAX_VALUE;

    /* renamed from: b */
    private static final long f20539b = 8589934592L;

    /* renamed from: c */
    private long f20540c;

    /* renamed from: d */
    private long f20541d;

    /* renamed from: e */
    private volatile long f20542e = C2423C.f15137b;

    public TimestampAdjuster(long j) {
        m22706a(j);
    }

    /* renamed from: a */
    public synchronized void m22706a(long j) {
        Assertions.m22985b(this.f20542e == C2423C.f15137b);
        this.f20540c = j;
    }

    /* renamed from: a */
    public long m22707a() {
        return this.f20540c;
    }

    /* renamed from: b */
    public long m22705b() {
        if (this.f20542e != C2423C.f15137b) {
            return this.f20541d + this.f20542e;
        }
        long j = this.f20540c;
        return j != Long.MAX_VALUE ? j : C2423C.f15137b;
    }

    /* renamed from: c */
    public long m22703c() {
        if (this.f20540c == Long.MAX_VALUE) {
            return 0L;
        }
        return this.f20542e == C2423C.f15137b ? C2423C.f15137b : this.f20541d;
    }

    /* renamed from: d */
    public void m22701d() {
        this.f20542e = C2423C.f15137b;
    }

    /* renamed from: b */
    public long m22704b(long j) {
        if (j == C2423C.f15137b) {
            return C2423C.f15137b;
        }
        if (this.f20542e != C2423C.f15137b) {
            long e = m22698e(this.f20542e);
            long j2 = (IjkMediaMeta.f37939Z + e) / 8589934592L;
            long j3 = ((j2 - 1) * 8589934592L) + j;
            j += j2 * 8589934592L;
            if (Math.abs(j3 - e) < Math.abs(j - e)) {
                j = j3;
            }
        }
        return m22702c(m22700d(j));
    }

    /* renamed from: c */
    public long m22702c(long j) {
        if (j == C2423C.f15137b) {
            return C2423C.f15137b;
        }
        if (this.f20542e != C2423C.f15137b) {
            this.f20542e = j;
        } else {
            long j2 = this.f20540c;
            if (j2 != Long.MAX_VALUE) {
                this.f20541d = j2 - j;
            }
            synchronized (this) {
                this.f20542e = j;
                notifyAll();
            }
        }
        return j + this.f20541d;
    }

    /* renamed from: e */
    public synchronized void m22699e() throws InterruptedException {
        while (this.f20542e == C2423C.f15137b) {
            wait();
        }
    }

    /* renamed from: d */
    public static long m22700d(long j) {
        return (j * 1000000) / 90000;
    }

    /* renamed from: e */
    public static long m22698e(long j) {
        return (j * 90000) / 1000000;
    }
}
