package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.C;
import tv.danmaku.ijk.media.player.i;

/* compiled from: TimestampAdjuster.java */
/* loaded from: classes.dex */
public final class y {

    /* renamed from: d  reason: collision with root package name */
    public static final long f5698d = Long.MAX_VALUE;
    private static final long e = 8589934592L;

    /* renamed from: a  reason: collision with root package name */
    private long f5699a;

    /* renamed from: b  reason: collision with root package name */
    private long f5700b;

    /* renamed from: c  reason: collision with root package name */
    private volatile long f5701c = C.f4435b;

    public y(long j) {
        c(j);
    }

    public long a() {
        return this.f5699a;
    }

    public long b() {
        if (this.f5701c != C.f4435b) {
            return this.f5700b + this.f5701c;
        }
        long j = this.f5699a;
        return j != Long.MAX_VALUE ? j : C.f4435b;
    }

    public synchronized void c(long j) {
        a.b(this.f5701c == C.f4435b);
        this.f5699a = j;
    }

    public void d() {
        this.f5701c = C.f4435b;
    }

    public synchronized void e() throws InterruptedException {
        while (this.f5701c == C.f4435b) {
            wait();
        }
    }

    public static long d(long j) {
        return (j * 1000000) / 90000;
    }

    public long a(long j) {
        if (j == C.f4435b) {
            return C.f4435b;
        }
        if (this.f5701c != C.f4435b) {
            this.f5701c = j;
        } else {
            long j2 = this.f5699a;
            if (j2 != Long.MAX_VALUE) {
                this.f5700b = j2 - j;
            }
            synchronized (this) {
                this.f5701c = j;
                notifyAll();
            }
        }
        return j + this.f5700b;
    }

    public long b(long j) {
        if (j == C.f4435b) {
            return C.f4435b;
        }
        if (this.f5701c != C.f4435b) {
            long e2 = e(this.f5701c);
            long j2 = (i.h0 + e2) / 8589934592L;
            long j3 = ((j2 - 1) * 8589934592L) + j;
            j += j2 * 8589934592L;
            if (Math.abs(j3 - e2) < Math.abs(j - e2)) {
                j = j3;
            }
        }
        return a(d(j));
    }

    public static long e(long j) {
        return (j * 90000) / 1000000;
    }

    public long c() {
        if (this.f5699a == Long.MAX_VALUE) {
            return 0L;
        }
        return this.f5701c == C.f4435b ? C.f4435b : this.f5700b;
    }
}
