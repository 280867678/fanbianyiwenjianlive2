package okio;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;

/* compiled from: Timeout.java */
/* renamed from: okio.y */
/* loaded from: classes2.dex */
public class C6540y {

    /* renamed from: c */
    public static final C6540y f34007c = new C6540y() { // from class: okio.y.1
        @Override // okio.C6540y
        /* renamed from: a */
        public C6540y mo608a(long j) {
            return this;
        }

        @Override // okio.C6540y
        /* renamed from: a */
        public C6540y mo607a(long j, TimeUnit timeUnit) {
            return this;
        }

        @Override // okio.C6540y
        /* renamed from: g */
        public void mo606g() throws IOException {
        }
    };

    /* renamed from: a */
    private boolean f34008a;

    /* renamed from: b */
    private long f34009b;

    /* renamed from: d */
    private long f34010d;

    /* renamed from: a */
    public C6540y mo607a(long j, TimeUnit timeUnit) {
        if (j < 0) {
            throw new IllegalArgumentException("timeout < 0: " + j);
        } else if (timeUnit != null) {
            this.f34010d = timeUnit.toNanos(j);
            return this;
        } else {
            throw new IllegalArgumentException("unit == null");
        }
    }

    public long av_() {
        return this.f34010d;
    }

    public boolean at_() {
        return this.f34008a;
    }

    /* renamed from: d */
    public long mo610d() {
        if (this.f34008a) {
            return this.f34009b;
        }
        throw new IllegalStateException("No deadline");
    }

    /* renamed from: a */
    public C6540y mo608a(long j) {
        this.f34008a = true;
        this.f34009b = j;
        return this;
    }

    /* renamed from: b */
    public final C6540y m611b(long j, TimeUnit timeUnit) {
        if (j <= 0) {
            throw new IllegalArgumentException("duration <= 0: " + j);
        } else if (timeUnit != null) {
            return mo608a(System.nanoTime() + timeUnit.toNanos(j));
        } else {
            throw new IllegalArgumentException("unit == null");
        }
    }

    public C6540y au_() {
        this.f34010d = 0L;
        return this;
    }

    /* renamed from: f */
    public C6540y mo609f() {
        this.f34008a = false;
        return this;
    }

    /* renamed from: g */
    public void mo606g() throws IOException {
        if (Thread.interrupted()) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException("interrupted");
        } else if (this.f34008a && this.f34009b - System.nanoTime() <= 0) {
            throw new InterruptedIOException("deadline reached");
        }
    }

    /* renamed from: a */
    public final void m612a(Object obj) throws InterruptedIOException {
        try {
            boolean at_ = at_();
            long av_ = av_();
            long j = 0;
            if (at_ || av_ != 0) {
                long nanoTime = System.nanoTime();
                if (at_ && av_ != 0) {
                    av_ = Math.min(av_, mo610d() - nanoTime);
                } else if (at_) {
                    av_ = mo610d() - nanoTime;
                }
                if (av_ > 0) {
                    long j2 = av_ / 1000000;
                    Long.signum(j2);
                    obj.wait(j2, (int) (av_ - (1000000 * j2)));
                    j = System.nanoTime() - nanoTime;
                }
                if (j >= av_) {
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
