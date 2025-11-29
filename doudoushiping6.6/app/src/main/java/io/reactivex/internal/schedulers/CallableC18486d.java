package io.reactivex.internal.schedulers;

import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.functions.Functions;
import io.reactivex.p470e.C17793a;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: io.reactivex.internal.schedulers.d */
/* loaded from: classes3.dex */
public final class CallableC18486d implements AbstractC17789b, Callable<Void> {

    /* renamed from: f */
    static final FutureTask<Void> f58842f = new FutureTask<>(Functions.f56465b, null);

    /* renamed from: a */
    final Runnable f58843a;

    /* renamed from: d */
    final ExecutorService f58846d;

    /* renamed from: e */
    Thread f58847e;

    /* renamed from: c */
    final AtomicReference<Future<?>> f58845c = new AtomicReference<>();

    /* renamed from: b */
    final AtomicReference<Future<?>> f58844b = new AtomicReference<>();

    /* JADX INFO: Access modifiers changed from: package-private */
    public CallableC18486d(Runnable runnable, ExecutorService executorService) {
        this.f58843a = runnable;
        this.f58846d = executorService;
    }

    /* renamed from: a */
    public Void call() throws Exception {
        this.f58847e = Thread.currentThread();
        try {
            this.f58843a.run();
            m16635b(this.f58846d.submit(this));
            this.f58847e = null;
        } catch (Throwable th) {
            this.f58847e = null;
            C17793a.m17090a(th);
        }
        return null;
    }

    @Override // io.reactivex.disposables.AbstractC17789b
    public void dispose() {
        Future<?> andSet = this.f58845c.getAndSet(f58842f);
        boolean z = true;
        if (!(andSet == null || andSet == f58842f)) {
            andSet.cancel(this.f58847e != Thread.currentThread());
        }
        Future<?> andSet2 = this.f58844b.getAndSet(f58842f);
        if (andSet2 != null && andSet2 != f58842f) {
            if (this.f58847e == Thread.currentThread()) {
                z = false;
            }
            andSet2.cancel(z);
        }
    }

    @Override // io.reactivex.disposables.AbstractC17789b
    public boolean isDisposed() {
        return this.f58845c.get() == f58842f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m16636a(Future<?> future) {
        Future<?> future2;
        do {
            future2 = this.f58845c.get();
            if (future2 == f58842f) {
                future.cancel(this.f58847e != Thread.currentThread());
                return;
            }
        } while (!this.f58845c.compareAndSet(future2, future));
    }

    /* renamed from: b */
    void m16635b(Future<?> future) {
        Future<?> future2;
        do {
            future2 = this.f58844b.get();
            if (future2 == f58842f) {
                future.cancel(this.f58847e != Thread.currentThread());
                return;
            }
        } while (!this.f58844b.compareAndSet(future2, future));
    }
}
