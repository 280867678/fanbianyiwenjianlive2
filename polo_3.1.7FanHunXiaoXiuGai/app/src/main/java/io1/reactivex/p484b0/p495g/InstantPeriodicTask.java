package io1.reactivex.p484b0.p495g;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicReference;
import io1.reactivex.p484b0.p486b.Functions;
import io1.reactivex.plugins.RxJavaPlugins;
import io1.reactivex.disposables.Disposable;

/* renamed from: f.a.b0.g.b */
/* loaded from: classes2.dex */
public final class InstantPeriodicTask implements Callable<Void>, Disposable {

    /* renamed from: g */
    public static final FutureTask<Void> f20697g = new FutureTask<>(Functions.f20527b, null);

    /* renamed from: b */
    public final Runnable f20698b;

    /* renamed from: e */
    public final ExecutorService f20701e;

    /* renamed from: f */
    public Thread f20702f;

    /* renamed from: d */
    public final AtomicReference<Future<?>> f20700d = new AtomicReference<>();

    /* renamed from: c */
    public final AtomicReference<Future<?>> f20699c = new AtomicReference<>();

    public InstantPeriodicTask(Runnable runnable, ExecutorService executorService) {
        this.f20698b = runnable;
        this.f20701e = executorService;
    }

    /* renamed from: a */
    public void m666a(Future<?> future) {
        Future<?> future2;
        do {
            future2 = this.f20700d.get();
            if (future2 == f20697g) {
                future.cancel(this.f20702f != Thread.currentThread());
                return;
            }
        } while (!this.f20700d.compareAndSet(future2, future));
    }

    /* renamed from: b */
    public void m665b(Future<?> future) {
        Future<?> future2;
        do {
            future2 = this.f20699c.get();
            if (future2 == f20697g) {
                future.cancel(this.f20702f != Thread.currentThread());
                return;
            }
        } while (!this.f20699c.compareAndSet(future2, future));
    }

    @Override // p481f.p482a.p507y.Disposable
    public void dispose() {
        Future<?> andSet = this.f20700d.getAndSet(f20697g);
        boolean z = true;
        if (!(andSet == null || andSet == f20697g)) {
            andSet.cancel(this.f20702f != Thread.currentThread());
        }
        Future<?> andSet2 = this.f20699c.getAndSet(f20697g);
        if (andSet2 != null && andSet2 != f20697g) {
            if (this.f20702f == Thread.currentThread()) {
                z = false;
            }
            andSet2.cancel(z);
        }
    }

    @Override // p481f.p482a.p507y.Disposable
    public boolean isDisposed() {
        return this.f20700d.get() == f20697g;
    }

    @Override // java.util.concurrent.Callable
    public Void call() throws Exception {
        this.f20702f = Thread.currentThread();
        try {
            this.f20698b.run();
            m665b(this.f20701e.submit(this));
            this.f20702f = null;
        } catch (Throwable th) {
            this.f20702f = null;
            RxJavaPlugins.m586b(th);
        }
        return null;
    }
}
