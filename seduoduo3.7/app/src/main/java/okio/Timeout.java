package okio;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;

/* loaded from: classes3.dex */
public class Timeout {

    /* renamed from: a */
    public static final Timeout f42254a = new Timeout() { // from class: okio.Timeout.1
        @Override // okio.Timeout
        /* renamed from: a */
        public Timeout mo2420a(long j) {
            return this;
        }

        @Override // okio.Timeout
        /* renamed from: a */
        public Timeout mo2419a(long j, TimeUnit timeUnit) {
            return this;
        }

        @Override // okio.Timeout
        /* renamed from: e */
        public void mo2418e() throws IOException {
        }
    };

    /* renamed from: b */
    public boolean f42255b;

    /* renamed from: c */
    public long f42256c;

    /* renamed from: d */
    public long f42257d;

    /* renamed from: a */
    public static long m2426a(long j, long j2) {
        return j == 0 ? j2 : (j2 != 0 && j >= j2) ? j2 : j;
    }

    /* renamed from: a */
    public Timeout mo2419a(long j, TimeUnit timeUnit) {
        if (j < 0) {
            throw new IllegalArgumentException("timeout < 0: " + j);
        } else if (timeUnit != null) {
            this.f42257d = timeUnit.toNanos(j);
            return this;
        } else {
            throw new IllegalArgumentException("unit == null");
        }
    }

    /* renamed from: b */
    public Timeout mo2424b() {
        this.f42257d = 0L;
        return this;
    }

    /* renamed from: c */
    public long mo2423c() {
        if (this.f42255b) {
            return this.f42256c;
        }
        throw new IllegalStateException("No deadline");
    }

    /* renamed from: d */
    public boolean mo2422d() {
        return this.f42255b;
    }

    /* renamed from: e */
    public void mo2418e() throws IOException {
        if (Thread.interrupted()) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException("interrupted");
        } else if (this.f42255b && this.f42256c - System.nanoTime() <= 0) {
            throw new InterruptedIOException("deadline reached");
        }
    }

    /* renamed from: f */
    public long mo2421f() {
        return this.f42257d;
    }

    /* renamed from: a */
    public Timeout mo2420a(long j) {
        this.f42255b = true;
        this.f42256c = j;
        return this;
    }

    /* renamed from: a */
    public Timeout mo2427a() {
        this.f42255b = false;
        return this;
    }

    /* renamed from: a */
    public final void m2425a(Object obj) throws InterruptedIOException {
        try {
            boolean d = mo2422d();
            long f = mo2421f();
            long j = 0;
            if (d || f != 0) {
                long nanoTime = System.nanoTime();
                if (d && f != 0) {
                    f = Math.min(f, mo2423c() - nanoTime);
                } else if (d) {
                    f = mo2423c() - nanoTime;
                }
                if (f > 0) {
                    long j2 = f / 1000000;
                    Long.signum(j2);
                    obj.wait(j2, (int) (f - (1000000 * j2)));
                    j = System.nanoTime() - nanoTime;
                }
                if (j >= f) {
                    throw new InterruptedIOException("timeout");
                }
                return;
            }
            obj.wait();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException("interrupted");
        }
    }
}
