package okio;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;

/* renamed from: okio.x */
/* loaded from: classes3.dex */
public class C20205x {

    /* renamed from: c */
    public static final C20205x f62472c = new C20205x() { // from class: okio.x.1
        @Override // okio.C20205x
        /* renamed from: a */
        public C20205x mo7307a(long j) {
            return this;
        }

        @Override // okio.C20205x
        /* renamed from: a */
        public C20205x mo7306a(long j, TimeUnit timeUnit) {
            return this;
        }

        @Override // okio.C20205x
        /* renamed from: g */
        public void mo7305g() throws IOException {
        }
    };

    /* renamed from: a */
    private boolean f62473a;

    /* renamed from: b */
    private long f62474b;

    /* renamed from: d */
    private long f62475d;

    /* renamed from: a */
    public C20205x mo7306a(long j, TimeUnit timeUnit) {
        if (j < 0) {
            throw new IllegalArgumentException("timeout < 0: " + j);
        } else if (timeUnit != null) {
            this.f62475d = timeUnit.toNanos(j);
            return this;
        } else {
            throw new IllegalArgumentException("unit == null");
        }
    }

    /* renamed from: D_ */
    public long mo7314D_() {
        return this.f62475d;
    }

    /* renamed from: E_ */
    public boolean mo7313E_() {
        return this.f62473a;
    }

    /* renamed from: d */
    public long mo7309d() {
        if (this.f62473a) {
            return this.f62474b;
        }
        throw new IllegalStateException("No deadline");
    }

    /* renamed from: a */
    public C20205x mo7307a(long j) {
        this.f62473a = true;
        this.f62474b = j;
        return this;
    }

    /* renamed from: b */
    public final C20205x m7310b(long j, TimeUnit timeUnit) {
        if (j <= 0) {
            throw new IllegalArgumentException("duration <= 0: " + j);
        } else if (timeUnit != null) {
            return mo7307a(System.nanoTime() + timeUnit.toNanos(j));
        } else {
            throw new IllegalArgumentException("unit == null");
        }
    }

    /* renamed from: F_ */
    public C20205x mo7312F_() {
        this.f62475d = 0L;
        return this;
    }

    /* renamed from: f */
    public C20205x mo7308f() {
        this.f62473a = false;
        return this;
    }

    /* renamed from: g */
    public void mo7305g() throws IOException {
        if (Thread.interrupted()) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException("interrupted");
        } else if (this.f62473a && this.f62474b - System.nanoTime() <= 0) {
            throw new InterruptedIOException("deadline reached");
        }
    }

    /* renamed from: a */
    public final void m7311a(Object obj) throws InterruptedIOException {
        try {
            boolean E_ = mo7313E_();
            long D_ = mo7314D_();
            long j = 0;
            if (E_ || D_ != 0) {
                long nanoTime = System.nanoTime();
                if (E_ && D_ != 0) {
                    D_ = Math.min(D_, mo7309d() - nanoTime);
                } else if (E_) {
                    D_ = mo7309d() - nanoTime;
                }
                if (D_ > 0) {
                    long j2 = D_ / 1000000;
                    Long.signum(j2);
                    obj.wait(j2, (int) (D_ - (1000000 * j2)));
                    j = System.nanoTime() - nanoTime;
                }
                if (j >= D_) {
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
