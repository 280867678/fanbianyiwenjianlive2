package okio;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;

/* compiled from: Timeout.java */
/* renamed from: okio.y */
/* loaded from: classes2.dex */
public class C7608y {

    /* renamed from: c */
    public static final C7608y f37525c = new C7608y() { // from class: okio.y.1
        @Override // okio.C7608y
        /* renamed from: a */
        public C7608y mo608a(long j) {
            return this;
        }

        @Override // okio.C7608y
        /* renamed from: a */
        public C7608y mo607a(long j, TimeUnit timeUnit) {
            return this;
        }

        @Override // okio.C7608y
        /* renamed from: g */
        public void mo606g() throws IOException {
        }
    };

    /* renamed from: a */
    private boolean f37526a;

    /* renamed from: b */
    private long f37527b;

    /* renamed from: d */
    private long f37528d;

    /* renamed from: a */
    public C7608y mo607a(long j, TimeUnit timeUnit) {
        if (j < 0) {
            throw new IllegalArgumentException("timeout < 0: " + j);
        } else if (timeUnit != null) {
            this.f37528d = timeUnit.toNanos(j);
            return this;
        } else {
            throw new IllegalArgumentException("unit == null");
        }
    }

    public long ax_() {
        return this.f37528d;
    }

    public boolean av_() {
        return this.f37526a;
    }

    /* renamed from: d */
    public long mo610d() {
        if (this.f37526a) {
            return this.f37527b;
        }
        throw new IllegalStateException("No deadline");
    }

    /* renamed from: a */
    public C7608y mo608a(long j) {
        this.f37526a = true;
        this.f37527b = j;
        return this;
    }

    /* renamed from: b */
    public final C7608y m611b(long j, TimeUnit timeUnit) {
        if (j <= 0) {
            throw new IllegalArgumentException("duration <= 0: " + j);
        } else if (timeUnit != null) {
            return mo608a(System.nanoTime() + timeUnit.toNanos(j));
        } else {
            throw new IllegalArgumentException("unit == null");
        }
    }

    public C7608y aw_() {
        this.f37528d = 0L;
        return this;
    }

    /* renamed from: f */
    public C7608y mo609f() {
        this.f37526a = false;
        return this;
    }

    /* renamed from: g */
    public void mo606g() throws IOException {
        if (Thread.interrupted()) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException("interrupted");
        } else if (this.f37526a && this.f37527b - System.nanoTime() <= 0) {
            throw new InterruptedIOException("deadline reached");
        }
    }

    /* renamed from: a */
    public final void m612a(Object obj) throws InterruptedIOException {
        try {
            boolean av_ = av_();
            long ax_ = ax_();
            long j = 0;
            if (av_ || ax_ != 0) {
                long nanoTime = System.nanoTime();
                if (av_ && ax_ != 0) {
                    ax_ = Math.min(ax_, mo610d() - nanoTime);
                } else if (av_) {
                    ax_ = mo610d() - nanoTime;
                }
                if (ax_ > 0) {
                    long j2 = ax_ / 1000000;
                    Long.signum(j2);
                    obj.wait(j2, (int) (ax_ - (1000000 * j2)));
                    j = System.nanoTime() - nanoTime;
                }
                if (j >= ax_) {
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
