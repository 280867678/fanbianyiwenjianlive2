package p462d;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;

/* renamed from: d.t */
/* loaded from: classes2.dex */
public class Timeout {

    /* renamed from: c */
    public static final Timeout f26269c = new Timeout() { // from class: d.t.1
        @Override // p462d.Timeout
        /* renamed from: a */
        public Timeout mo178a(long j) {
            return this;
        }

        @Override // p462d.Timeout
        /* renamed from: a */
        public Timeout mo177a(long j, TimeUnit timeUnit) {
            return this;
        }

        @Override // p462d.Timeout
        /* renamed from: g */
        public void mo176g() throws IOException {
        }
    };

    /* renamed from: a */
    private boolean f26270a;

    /* renamed from: b */
    private long f26271b;

    /* renamed from: d */
    private long f26272d;

    /* renamed from: a */
    public Timeout mo177a(long j, TimeUnit timeUnit) {
        if (j < 0) {
            throw new IllegalArgumentException("timeout < 0: " + j);
        } else if (timeUnit != null) {
            this.f26272d = timeUnit.toNanos(j);
            return this;
        } else {
            throw new IllegalArgumentException("unit == null");
        }
    }

    /* renamed from: s_ */
    public long mo181s_() {
        return this.f26272d;
    }

    /* renamed from: t_ */
    public boolean mo180t_() {
        return this.f26270a;
    }

    /* renamed from: d */
    public long mo183d() {
        if (this.f26270a) {
            return this.f26271b;
        }
        throw new IllegalStateException("No deadline");
    }

    /* renamed from: a */
    public Timeout mo178a(long j) {
        this.f26270a = true;
        this.f26271b = j;
        return this;
    }

    /* renamed from: u_ */
    public Timeout mo179u_() {
        this.f26272d = 0L;
        return this;
    }

    /* renamed from: f */
    public Timeout mo182f() {
        this.f26270a = false;
        return this;
    }

    /* renamed from: g */
    public void mo176g() throws IOException {
        if (Thread.interrupted()) {
            throw new InterruptedIOException("thread interrupted");
        } else if (this.f26270a && this.f26271b - System.nanoTime() <= 0) {
            throw new InterruptedIOException("deadline reached");
        }
    }
}
