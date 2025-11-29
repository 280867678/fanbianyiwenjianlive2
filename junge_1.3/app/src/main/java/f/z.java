package f;

import d.j.b.d;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public class z {

    /* renamed from: d  reason: collision with root package name */
    public static final z f3480d = new a();

    /* renamed from: a  reason: collision with root package name */
    public boolean f3481a;

    /* renamed from: b  reason: collision with root package name */
    public long f3482b;

    /* renamed from: c  reason: collision with root package name */
    public long f3483c;

    /* loaded from: classes.dex */
    public static final class a extends z {
        @Override // f.z
        public z d(long j) {
            return this;
        }

        @Override // f.z
        public void f() {
        }

        @Override // f.z
        public z g(long j, TimeUnit timeUnit) {
            d.d(timeUnit, "unit");
            return this;
        }
    }

    public z a() {
        this.f3481a = false;
        return this;
    }

    public z b() {
        this.f3483c = 0L;
        return this;
    }

    public long c() {
        if (this.f3481a) {
            return this.f3482b;
        }
        throw new IllegalStateException("No deadline".toString());
    }

    public z d(long j) {
        this.f3481a = true;
        this.f3482b = j;
        return this;
    }

    public boolean e() {
        return this.f3481a;
    }

    public void f() {
        if (Thread.interrupted()) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException("interrupted");
        } else if (this.f3481a && this.f3482b - System.nanoTime() <= 0) {
            throw new InterruptedIOException("deadline reached");
        }
    }

    public z g(long j, TimeUnit timeUnit) {
        d.d(timeUnit, "unit");
        if (j >= 0) {
            this.f3483c = timeUnit.toNanos(j);
            return this;
        }
        throw new IllegalArgumentException(("timeout < 0: " + j).toString());
    }
}
