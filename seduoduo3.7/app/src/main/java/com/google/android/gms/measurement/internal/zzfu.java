package com.google.android.gms.measurement.internal;

import com.google.android.gms.common.internal.Preconditions;
import java.lang.Thread;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzfu extends zzgx {

    /* renamed from: c */
    public static final AtomicLong f21486c = new AtomicLong(Long.MIN_VALUE);

    /* renamed from: d */
    public zzfy f21487d;

    /* renamed from: e */
    public zzfy f21488e;

    /* renamed from: l */
    public volatile boolean f21495l;

    /* renamed from: j */
    public final Object f21493j = new Object();

    /* renamed from: k */
    public final Semaphore f21494k = new Semaphore(2);

    /* renamed from: f */
    public final PriorityBlockingQueue<zzfz<?>> f21489f = new PriorityBlockingQueue<>();

    /* renamed from: g */
    public final BlockingQueue<zzfz<?>> f21490g = new LinkedBlockingQueue();

    /* renamed from: h */
    public final Thread.UncaughtExceptionHandler f21491h = new zzfw(this, "Thread death: Uncaught exception on worker thread");

    /* renamed from: i */
    public final Thread.UncaughtExceptionHandler f21492i = new zzfw(this, "Thread death: Uncaught exception on network thread");

    public zzfu(zzgb zzgbVar) {
        super(zzgbVar);
    }

    /* renamed from: a */
    public final <V> Future<V> m22445a(Callable<V> callable) throws IllegalStateException {
        m22336n();
        Preconditions.m24858a(callable);
        zzfz<?> zzfzVar = new zzfz<>(this, (Callable<?>) callable, false, "Task exception on worker thread");
        if (Thread.currentThread() == this.f21487d) {
            if (!this.f21489f.isEmpty()) {
                mo22086h().m22573v().m22567a("Callable skipped the worker queue.");
            }
            zzfzVar.run();
        } else {
            m22447a(zzfzVar);
        }
        return zzfzVar;
    }

    @Override // com.google.android.gms.measurement.internal.zzgu
    /* renamed from: b */
    public final void mo22343b() {
        if (Thread.currentThread() != this.f21488e) {
            throw new IllegalStateException("Call expected from network thread");
        }
    }

    @Override // com.google.android.gms.measurement.internal.zzgu
    /* renamed from: c */
    public final void mo22342c() {
        if (Thread.currentThread() != this.f21487d) {
            throw new IllegalStateException("Call expected from worker thread");
        }
    }

    @Override // com.google.android.gms.measurement.internal.zzgx
    /* renamed from: q */
    public final boolean mo21963q() {
        return false;
    }

    /* renamed from: s */
    public final boolean m22435s() {
        return Thread.currentThread() == this.f21487d;
    }

    /* renamed from: b */
    public final <V> Future<V> m22440b(Callable<V> callable) throws IllegalStateException {
        m22336n();
        Preconditions.m24858a(callable);
        zzfz<?> zzfzVar = new zzfz<>(this, (Callable<?>) callable, true, "Task exception on worker thread");
        if (Thread.currentThread() == this.f21487d) {
            zzfzVar.run();
        } else {
            m22447a(zzfzVar);
        }
        return zzfzVar;
    }

    /* renamed from: c */
    public final void m22438c(Runnable runnable) throws IllegalStateException {
        m22336n();
        Preconditions.m24858a(runnable);
        zzfz<?> zzfzVar = new zzfz<>(this, runnable, false, "Task exception on network thread");
        synchronized (this.f21493j) {
            this.f21490g.add(zzfzVar);
            if (this.f21488e == null) {
                this.f21488e = new zzfy(this, "Measurement Network", this.f21490g);
                this.f21488e.setUncaughtExceptionHandler(this.f21492i);
                this.f21488e.start();
            } else {
                this.f21488e.m22416a();
            }
        }
    }

    /* renamed from: a */
    public final void m22446a(Runnable runnable) throws IllegalStateException {
        m22336n();
        Preconditions.m24858a(runnable);
        m22447a(new zzfz<>(this, runnable, false, "Task exception on worker thread"));
    }

    /* renamed from: b */
    public final void m22441b(Runnable runnable) throws IllegalStateException {
        m22336n();
        Preconditions.m24858a(runnable);
        m22447a(new zzfz<>(this, runnable, true, "Task exception on worker thread"));
    }

    /* renamed from: a */
    public final <T> T m22444a(AtomicReference<T> atomicReference, long j, String str, Runnable runnable) {
        synchronized (atomicReference) {
            mo22087g().m22446a(runnable);
            try {
                atomicReference.wait(j);
            } catch (InterruptedException unused) {
                zzez v = mo22086h().m22573v();
                String valueOf = String.valueOf(str);
                v.m22567a(valueOf.length() != 0 ? "Interrupted waiting for ".concat(valueOf) : new String("Interrupted waiting for "));
                return null;
            }
        }
        T t = atomicReference.get();
        if (t == null) {
            zzez v2 = mo22086h().m22573v();
            String valueOf2 = String.valueOf(str);
            v2.m22567a(valueOf2.length() != 0 ? "Timed out waiting for ".concat(valueOf2) : new String("Timed out waiting for "));
        }
        return t;
    }

    /* renamed from: a */
    public final void m22447a(zzfz<?> zzfzVar) {
        synchronized (this.f21493j) {
            this.f21489f.add(zzfzVar);
            if (this.f21487d == null) {
                this.f21487d = new zzfy(this, "Measurement Worker", this.f21489f);
                this.f21487d.setUncaughtExceptionHandler(this.f21491h);
                this.f21487d.start();
            } else {
                this.f21487d.m22416a();
            }
        }
    }
}
