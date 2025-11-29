package com;

import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;

/* compiled from: ۖۖۖۖۖۖۖۢۢۖۢۢۖۢۖۢۖۢۢۖۢۖۖۢۖۖۖۢۖۢ */
/* renamed from: com.cl */
/* loaded from: classes6.dex */
public class C3991cl {

    /* renamed from: d */
    public static final C3991cl f11669d = new C8091mH();

    /* renamed from: a */
    public boolean f11670a;

    /* renamed from: b */
    public long f11671b;

    /* renamed from: c */
    public long f11672c;

    /* renamed from: a */
    public C3991cl mo55543a() {
        this.f11670a = false;
        return this;
    }

    /* renamed from: a */
    public C3991cl mo43466a(long j) {
        this.f11670a = true;
        this.f11671b = j;
        return this;
    }

    /* renamed from: a */
    public C3991cl mo43465a(long j, TimeUnit timeUnit) {
        if (j < 0) {
            throw new IllegalArgumentException("timeout < 0: " + j);
        } else if (timeUnit != null) {
            this.f11672c = timeUnit.toNanos(j);
            return this;
        } else {
            throw new IllegalArgumentException("unit == null");
        }
    }

    /* renamed from: b */
    public C3991cl mo55542b() {
        this.f11672c = 0L;
        return this;
    }

    /* renamed from: c */
    public long mo55541c() {
        if (this.f11670a) {
            return this.f11671b;
        }
        throw new IllegalStateException("No deadline");
    }

    /* renamed from: d */
    public boolean mo55540d() {
        return this.f11670a;
    }

    /* renamed from: e */
    public void mo43464e() {
        if (Thread.interrupted()) {
            throw new InterruptedIOException("thread interrupted");
        } else if (this.f11670a && this.f11671b - System.nanoTime() <= 0) {
            throw new InterruptedIOException("deadline reached");
        }
    }
}
