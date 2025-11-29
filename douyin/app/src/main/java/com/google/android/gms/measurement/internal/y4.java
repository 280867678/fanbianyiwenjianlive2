package com.google.android.gms.measurement.internal;

import android.content.Context;
import com.google.android.gms.common.internal.a0;
import com.google.android.gms.common.util.g;
import java.lang.Thread;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* loaded from: classes.dex */
public final class y4 extends w5 {
    private static final AtomicLong l = new AtomicLong(Long.MIN_VALUE);

    /* renamed from: c  reason: collision with root package name */
    private c5 f6682c;

    /* renamed from: d  reason: collision with root package name */
    private c5 f6683d;
    private volatile boolean k;
    private final Object i = new Object();
    private final Semaphore j = new Semaphore(2);
    private final PriorityBlockingQueue<z4<?>> e = new PriorityBlockingQueue<>();
    private final BlockingQueue<z4<?>> f = new LinkedBlockingQueue();
    private final Thread.UncaughtExceptionHandler g = new a5(this, "Thread death: Uncaught exception on worker thread");
    private final Thread.UncaughtExceptionHandler h = new a5(this, "Thread death: Uncaught exception on network thread");

    /* JADX INFO: Access modifiers changed from: package-private */
    public y4(b5 b5Var) {
        super(b5Var);
    }

    public final <V> Future<V> a(Callable<V> callable) throws IllegalStateException {
        o();
        a0.a(callable);
        z4<?> z4Var = new z4<>(this, (Callable<?>) callable, false, "Task exception on worker thread");
        if (Thread.currentThread() == this.f6682c) {
            if (!this.e.isEmpty()) {
                b().x().a("Callable skipped the worker queue.");
            }
            z4Var.run();
        } else {
            a(z4Var);
        }
        return z4Var;
    }

    public final <V> Future<V> b(Callable<V> callable) throws IllegalStateException {
        o();
        a0.a(callable);
        z4<?> z4Var = new z4<>(this, (Callable<?>) callable, true, "Task exception on worker thread");
        if (Thread.currentThread() == this.f6682c) {
            z4Var.run();
        } else {
            a(z4Var);
        }
        return z4Var;
    }

    @Override // com.google.android.gms.measurement.internal.x5
    public final /* bridge */ /* synthetic */ void c() {
        super.c();
    }

    @Override // com.google.android.gms.measurement.internal.x5
    public final /* bridge */ /* synthetic */ void d() {
        super.d();
    }

    @Override // com.google.android.gms.measurement.internal.x5
    public final void e() {
        if (Thread.currentThread() != this.f6683d) {
            throw new IllegalStateException("Call expected from network thread");
        }
    }

    @Override // com.google.android.gms.measurement.internal.x5, com.google.android.gms.measurement.internal.z5
    public final /* bridge */ /* synthetic */ Context f() {
        return super.f();
    }

    @Override // com.google.android.gms.measurement.internal.x5
    public final void g() {
        if (Thread.currentThread() != this.f6682c) {
            throw new IllegalStateException("Call expected from worker thread");
        }
    }

    @Override // com.google.android.gms.measurement.internal.x5
    public final /* bridge */ /* synthetic */ i h() {
        return super.h();
    }

    @Override // com.google.android.gms.measurement.internal.x5
    public final /* bridge */ /* synthetic */ u3 i() {
        return super.i();
    }

    @Override // com.google.android.gms.measurement.internal.x5
    public final /* bridge */ /* synthetic */ s9 j() {
        return super.j();
    }

    @Override // com.google.android.gms.measurement.internal.x5
    public final /* bridge */ /* synthetic */ k4 k() {
        return super.k();
    }

    @Override // com.google.android.gms.measurement.internal.x5, com.google.android.gms.measurement.internal.z5
    public final /* bridge */ /* synthetic */ g l() {
        return super.l();
    }

    @Override // com.google.android.gms.measurement.internal.x5
    public final /* bridge */ /* synthetic */ ga m() {
        return super.m();
    }

    @Override // com.google.android.gms.measurement.internal.x5, com.google.android.gms.measurement.internal.z5
    public final /* bridge */ /* synthetic */ fa q() {
        return super.q();
    }

    @Override // com.google.android.gms.measurement.internal.w5
    protected final boolean s() {
        return false;
    }

    public final boolean u() {
        return Thread.currentThread() == this.f6682c;
    }

    public final void b(Runnable runnable) throws IllegalStateException {
        o();
        a0.a(runnable);
        z4<?> z4Var = new z4<>(this, runnable, false, "Task exception on network thread");
        synchronized (this.i) {
            this.f.add(z4Var);
            if (this.f6683d == null) {
                this.f6683d = new c5(this, "Measurement Network", this.f);
                this.f6683d.setUncaughtExceptionHandler(this.h);
                this.f6683d.start();
            } else {
                this.f6683d.a();
            }
        }
    }

    public final void a(Runnable runnable) throws IllegalStateException {
        o();
        a0.a(runnable);
        a(new z4<>(this, runnable, false, "Task exception on worker thread"));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final <T> T a(AtomicReference<T> atomicReference, long j, String str, Runnable runnable) {
        synchronized (atomicReference) {
            a().a(runnable);
            try {
                atomicReference.wait(15000L);
            } catch (InterruptedException unused) {
                y3 x = b().x();
                String valueOf = String.valueOf(str);
                x.a(valueOf.length() != 0 ? "Interrupted waiting for ".concat(valueOf) : new String("Interrupted waiting for "));
                return null;
            }
        }
        T t = atomicReference.get();
        if (t == null) {
            y3 x2 = b().x();
            String valueOf2 = String.valueOf(str);
            x2.a(valueOf2.length() != 0 ? "Timed out waiting for ".concat(valueOf2) : new String("Timed out waiting for "));
        }
        return t;
    }

    @Override // com.google.android.gms.measurement.internal.x5, com.google.android.gms.measurement.internal.z5
    public final /* bridge */ /* synthetic */ w3 b() {
        return super.b();
    }

    private final void a(z4<?> z4Var) {
        synchronized (this.i) {
            this.e.add(z4Var);
            if (this.f6682c == null) {
                this.f6682c = new c5(this, "Measurement Worker", this.e);
                this.f6682c.setUncaughtExceptionHandler(this.g);
                this.f6682c.start();
            } else {
                this.f6682c.a();
            }
        }
    }

    @Override // com.google.android.gms.measurement.internal.x5, com.google.android.gms.measurement.internal.z5
    public final /* bridge */ /* synthetic */ y4 a() {
        return super.a();
    }
}
