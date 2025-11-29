package okio;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;

/* compiled from: Timeout.java */
/* loaded from: classes2.dex */
public class y {

    /* renamed from: d  reason: collision with root package name */
    public static final y f10590d = new a();

    /* renamed from: a  reason: collision with root package name */
    private boolean f10591a;

    /* renamed from: b  reason: collision with root package name */
    private long f10592b;

    /* renamed from: c  reason: collision with root package name */
    private long f10593c;

    /* compiled from: Timeout.java */
    /* loaded from: classes2.dex */
    final class a extends y {
        a() {
        }

        @Override // okio.y
        public y a(long j) {
            return this;
        }

        @Override // okio.y
        public y b(long j, TimeUnit timeUnit) {
            return this;
        }

        @Override // okio.y
        public void e() throws IOException {
        }
    }

    public y a(long j) {
        this.f10591a = true;
        this.f10592b = j;
        return this;
    }

    public y b(long j, TimeUnit timeUnit) {
        if (j < 0) {
            throw new IllegalArgumentException("timeout < 0: " + j);
        } else if (timeUnit != null) {
            this.f10593c = timeUnit.toNanos(j);
            return this;
        } else {
            throw new IllegalArgumentException("unit == null");
        }
    }

    public long c() {
        if (this.f10591a) {
            return this.f10592b;
        }
        throw new IllegalStateException("No deadline");
    }

    public boolean d() {
        return this.f10591a;
    }

    public void e() throws IOException {
        if (Thread.interrupted()) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException("interrupted");
        } else if (this.f10591a && this.f10592b - System.nanoTime() <= 0) {
            throw new InterruptedIOException("deadline reached");
        }
    }

    public long f() {
        return this.f10593c;
    }

    public final y a(long j, TimeUnit timeUnit) {
        if (j <= 0) {
            throw new IllegalArgumentException("duration <= 0: " + j);
        } else if (timeUnit != null) {
            return a(System.nanoTime() + timeUnit.toNanos(j));
        } else {
            throw new IllegalArgumentException("unit == null");
        }
    }

    public y b() {
        this.f10593c = 0L;
        return this;
    }

    public y a() {
        this.f10591a = false;
        return this;
    }

    public final void a(Object obj) throws InterruptedIOException {
        try {
            boolean d2 = d();
            long f = f();
            long j = 0;
            if (d2 || f != 0) {
                long nanoTime = System.nanoTime();
                if (d2 && f != 0) {
                    f = Math.min(f, c() - nanoTime);
                } else if (d2) {
                    f = c() - nanoTime;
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
