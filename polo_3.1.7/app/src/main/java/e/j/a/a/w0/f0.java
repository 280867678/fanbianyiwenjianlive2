package e.j.a.a.w0;

import android.support.v7.widget.RecyclerView;

/* compiled from: TimestampAdjuster.java */
/* loaded from: classes.dex */
public final class f0 {

    /* renamed from: a  reason: collision with root package name */
    public long f10849a;

    /* renamed from: b  reason: collision with root package name */
    public long f10850b;

    /* renamed from: c  reason: collision with root package name */
    public volatile long f10851c = -9223372036854775807L;

    public f0(long j) {
        c(j);
    }

    public long a() {
        return this.f10849a;
    }

    public long b() {
        if (this.f10851c != -9223372036854775807L) {
            return this.f10850b + this.f10851c;
        }
        long j = this.f10849a;
        if (j != RecyclerView.FOREVER_NS) {
            return j;
        }
        return -9223372036854775807L;
    }

    public synchronized void c(long j) {
        e.b(this.f10851c == -9223372036854775807L);
        this.f10849a = j;
    }

    public void d() {
        this.f10851c = -9223372036854775807L;
    }

    public synchronized void e() throws InterruptedException {
        while (this.f10851c == -9223372036854775807L) {
            wait();
        }
    }

    public static long d(long j) {
        return (j * 1000000) / 90000;
    }

    public long a(long j) {
        if (j == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        if (this.f10851c != -9223372036854775807L) {
            this.f10851c = j;
        } else {
            long j2 = this.f10849a;
            if (j2 != RecyclerView.FOREVER_NS) {
                this.f10850b = j2 - j;
            }
            synchronized (this) {
                this.f10851c = j;
                notifyAll();
            }
        }
        return j + this.f10850b;
    }

    public long b(long j) {
        if (j == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        if (this.f10851c != -9223372036854775807L) {
            long e2 = e(this.f10851c);
            long j2 = (4294967296L + e2) / 8589934592L;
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
        if (this.f10849a == RecyclerView.FOREVER_NS) {
            return 0L;
        }
        if (this.f10851c == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        return this.f10850b;
    }
}
