package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.C6011c;

/* renamed from: com.google.android.exoplayer2.util.aa */
/* loaded from: classes4.dex */
public final class C6809aa {

    /* renamed from: a */
    public static final long f22469a = Long.MAX_VALUE;

    /* renamed from: b */
    private static final long f22470b = 8589934592L;

    /* renamed from: c */
    private long f22471c;

    /* renamed from: d */
    private long f22472d;

    /* renamed from: e */
    private volatile long f22473e = C6011c.f17743b;

    public C6809aa(long j) {
        m47819a(j);
    }

    /* renamed from: a */
    public synchronized void m47819a(long j) {
        C6808a.m47822b(this.f22473e == C6011c.f17743b);
        this.f22471c = j;
    }

    /* renamed from: a */
    public long m47820a() {
        return this.f22471c;
    }

    /* renamed from: b */
    public long m47818b() {
        if (this.f22473e != C6011c.f17743b) {
            return this.f22472d + this.f22473e;
        }
        long j = this.f22471c;
        return j != Long.MAX_VALUE ? j : C6011c.f17743b;
    }

    /* renamed from: c */
    public long m47816c() {
        if (this.f22471c == Long.MAX_VALUE) {
            return 0L;
        }
        return this.f22473e == C6011c.f17743b ? C6011c.f17743b : this.f22472d;
    }

    /* renamed from: d */
    public void m47814d() {
        this.f22473e = C6011c.f17743b;
    }

    /* renamed from: b */
    public long m47817b(long j) {
        if (j == C6011c.f17743b) {
            return C6011c.f17743b;
        }
        if (this.f22473e != C6011c.f17743b) {
            long e = m47811e(this.f22473e);
            long j2 = (4294967296L + e) / 8589934592L;
            long j3 = ((j2 - 1) * 8589934592L) + j;
            j += j2 * 8589934592L;
            if (Math.abs(j3 - e) < Math.abs(j - e)) {
                j = j3;
            }
        }
        return m47815c(m47813d(j));
    }

    /* renamed from: c */
    public long m47815c(long j) {
        if (j == C6011c.f17743b) {
            return C6011c.f17743b;
        }
        if (this.f22473e != C6011c.f17743b) {
            this.f22473e = j;
        } else {
            long j2 = this.f22471c;
            if (j2 != Long.MAX_VALUE) {
                this.f22472d = j2 - j;
            }
            synchronized (this) {
                this.f22473e = j;
                notifyAll();
            }
        }
        return j + this.f22472d;
    }

    /* renamed from: e */
    public synchronized void m47812e() throws InterruptedException {
        while (this.f22473e == C6011c.f17743b) {
            wait();
        }
    }

    /* renamed from: d */
    public static long m47813d(long j) {
        return (j * 1000000) / 90000;
    }

    /* renamed from: e */
    public static long m47811e(long j) {
        return (j * 90000) / 1000000;
    }
}
