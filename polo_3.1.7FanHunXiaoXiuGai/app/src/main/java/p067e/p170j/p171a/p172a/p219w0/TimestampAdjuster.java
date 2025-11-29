package p067e.p170j.p171a.p172a.p219w0;

import android.support.p004v7.widget.RecyclerView;

/* renamed from: e.j.a.a.w0.f0 */
/* loaded from: classes.dex */
public final class TimestampAdjuster {

    /* renamed from: a */
    public long f16412a;

    /* renamed from: b */
    public long f16413b;

    /* renamed from: c */
    public volatile long f16414c = -9223372036854775807L;

    public TimestampAdjuster(long j) {
        m6320c(j);
    }

    /* renamed from: a */
    public long m6325a() {
        return this.f16412a;
    }

    /* renamed from: b */
    public long m6323b() {
        if (this.f16414c != -9223372036854775807L) {
            return this.f16413b + this.f16414c;
        }
        long j = this.f16412a;
        if (j != RecyclerView.FOREVER_NS) {
            return j;
        }
        return -9223372036854775807L;
    }

    /* renamed from: c */
    public synchronized void m6320c(long j) {
        Assertions.m6341b(this.f16414c == -9223372036854775807L);
        this.f16412a = j;
    }

    /* renamed from: d */
    public void m6319d() {
        this.f16414c = -9223372036854775807L;
    }

    /* renamed from: e */
    public synchronized void m6317e() throws InterruptedException {
        while (this.f16414c == -9223372036854775807L) {
            wait();
        }
    }

    /* renamed from: d */
    public static long m6318d(long j) {
        return (j * 1000000) / 90000;
    }

    /* renamed from: a */
    public long m6324a(long j) {
        if (j == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        if (this.f16414c != -9223372036854775807L) {
            this.f16414c = j;
        } else {
            long j2 = this.f16412a;
            if (j2 != RecyclerView.FOREVER_NS) {
                this.f16413b = j2 - j;
            }
            synchronized (this) {
                this.f16414c = j;
                notifyAll();
            }
        }
        return j + this.f16413b;
    }

    /* renamed from: b */
    public long m6322b(long j) {
        if (j == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        if (this.f16414c != -9223372036854775807L) {
            long e = m6316e(this.f16414c);
            long j2 = (4294967296L + e) / 8589934592L;
            long j3 = ((j2 - 1) * 8589934592L) + j;
            j += j2 * 8589934592L;
            if (Math.abs(j3 - e) < Math.abs(j - e)) {
                j = j3;
            }
        }
        return m6324a(m6318d(j));
    }

    /* renamed from: e */
    public static long m6316e(long j) {
        return (j * 90000) / 1000000;
    }

    /* renamed from: c */
    public long m6321c() {
        if (this.f16412a == RecyclerView.FOREVER_NS) {
            return 0L;
        }
        if (this.f16414c == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        return this.f16413b;
    }
}
