package h;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;

/* compiled from: Timeout.java */
/* loaded from: classes.dex */
public class z {
    public static final z NONE = new a();

    /* renamed from: a  reason: collision with root package name */
    private boolean f12553a;

    /* renamed from: b  reason: collision with root package name */
    private long f12554b;

    /* renamed from: c  reason: collision with root package name */
    private long f12555c;

    /* compiled from: Timeout.java */
    /* loaded from: classes.dex */
    final class a extends z {
        a() {
        }

        @Override // h.z
        public z a(long j2) {
            return this;
        }

        @Override // h.z
        public z b(long j2, TimeUnit timeUnit) {
            return this;
        }

        @Override // h.z
        public void e() throws IOException {
        }
    }

    public z a(long j2) {
        this.f12553a = true;
        this.f12554b = j2;
        return this;
    }

    public z b(long j2, TimeUnit timeUnit) {
        if (j2 < 0) {
            throw new IllegalArgumentException("timeout < 0: " + j2);
        } else if (timeUnit != null) {
            this.f12555c = timeUnit.toNanos(j2);
            return this;
        } else {
            throw new IllegalArgumentException("unit == null");
        }
    }

    public long c() {
        if (this.f12553a) {
            return this.f12554b;
        }
        throw new IllegalStateException("No deadline");
    }

    public boolean d() {
        return this.f12553a;
    }

    public void e() throws IOException {
        if (Thread.interrupted()) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException("interrupted");
        } else if (this.f12553a && this.f12554b - System.nanoTime() <= 0) {
            throw new InterruptedIOException("deadline reached");
        }
    }

    public long f() {
        return this.f12555c;
    }

    public final z a(long j2, TimeUnit timeUnit) {
        if (j2 <= 0) {
            throw new IllegalArgumentException("duration <= 0: " + j2);
        } else if (timeUnit != null) {
            return a(System.nanoTime() + timeUnit.toNanos(j2));
        } else {
            throw new IllegalArgumentException("unit == null");
        }
    }

    public z b() {
        this.f12555c = 0L;
        return this;
    }

    public z a() {
        this.f12553a = false;
        return this;
    }

    public final void a(Object obj) throws InterruptedIOException {
        try {
            boolean d2 = d();
            long f2 = f();
            long j2 = 0;
            if (d2 || f2 != 0) {
                long nanoTime = System.nanoTime();
                if (d2 && f2 != 0) {
                    f2 = Math.min(f2, c() - nanoTime);
                } else if (d2) {
                    f2 = c() - nanoTime;
                }
                if (f2 > 0) {
                    long j3 = f2 / 1000000;
                    Long.signum(j3);
                    obj.wait(j3, (int) (f2 - (1000000 * j3)));
                    j2 = System.nanoTime() - nanoTime;
                }
                if (j2 >= f2) {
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
