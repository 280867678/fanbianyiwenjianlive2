package tencent.p704vt;

import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;
import tencent.p583s1.outline;

/* renamed from: tencent.vt.z */
/* loaded from: classes.dex */
public class Timeout {

    /* renamed from: d */
    public static final Timeout f22834d = new C5978a();

    /* renamed from: a */
    public boolean f22835a;

    /* renamed from: b */
    public long f22836b;

    /* renamed from: c */
    public long f22837c;

    /* compiled from: Timeout.java */
    /* renamed from: tencent.vt.z$a */
    /* loaded from: classes.dex */
    public class C5978a extends Timeout {
        @Override // tencent.p704vt.Timeout
        /* renamed from: d */
        public Timeout mo2035d(long j) {
            return this;
        }

        @Override // tencent.p704vt.Timeout
        /* renamed from: f */
        public void mo2034f() {
        }

        @Override // tencent.p704vt.Timeout
        /* renamed from: g */
        public Timeout mo2033g(long j, TimeUnit timeUnit) {
            return this;
        }
    }

    /* renamed from: a */
    public Timeout mo2039a() {
        this.f22835a = false;
        return this;
    }

    /* renamed from: b */
    public Timeout mo2038b() {
        this.f22837c = 0L;
        return this;
    }

    /* renamed from: c */
    public long mo2037c() {
        if (this.f22835a) {
            return this.f22836b;
        }
        throw new IllegalStateException("No deadline");
    }

    /* renamed from: d */
    public Timeout mo2035d(long j) {
        this.f22835a = true;
        this.f22836b = j;
        return this;
    }

    /* renamed from: e */
    public boolean mo2036e() {
        return this.f22835a;
    }

    /* renamed from: f */
    public void mo2034f() {
        if (Thread.interrupted()) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException("interrupted");
        } else if (this.f22835a && this.f22836b - System.nanoTime() <= 0) {
            throw new InterruptedIOException("deadline reached");
        }
    }

    /* renamed from: g */
    public Timeout mo2033g(long j, TimeUnit timeUnit) {
        if (j < 0) {
            throw new IllegalArgumentException(outline.m3665A("timeout < 0: ", j));
        } else if (timeUnit != null) {
            this.f22837c = timeUnit.toNanos(j);
            return this;
        } else {
            throw new IllegalArgumentException("unit == null");
        }
    }
}
