package io.reactivex.internal.schedulers;

import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableContainer;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* loaded from: classes2.dex */
public final class ScheduledRunnable extends AtomicReferenceArray<Object> implements Runnable, Callable<Object>, Disposable {

    /* renamed from: a */
    public static final Object f39678a = new Object();

    /* renamed from: b */
    public static final Object f39679b = new Object();

    /* renamed from: c */
    public static final Object f39680c = new Object();

    /* renamed from: d */
    public static final Object f39681d = new Object();

    /* renamed from: e */
    public final Runnable f39682e;

    public ScheduledRunnable(Runnable runnable, DisposableContainer disposableContainer) {
        super(3);
        this.f39682e = runnable;
        lazySet(0, disposableContainer);
    }

    /* renamed from: a */
    public void m4764a(Future<?> future) {
        Object obj;
        do {
            obj = get(1);
            if (obj != f39681d) {
                if (obj == f39679b) {
                    future.cancel(false);
                    return;
                } else if (obj == f39680c) {
                    future.cancel(true);
                    return;
                }
            } else {
                return;
            }
        } while (!compareAndSet(1, obj, future));
    }

    @Override // java.util.concurrent.Callable
    public Object call() {
        run();
        return null;
    }

    @Override // io.reactivex.disposables.Disposable
    /* renamed from: d */
    public boolean mo123d() {
        Object obj = get(0);
        return obj == f39678a || obj == f39681d;
    }

    @Override // java.lang.Runnable
    public void run() {
        Object obj;
        Object obj2;
        lazySet(2, Thread.currentThread());
        try {
            this.f39682e.run();
        } catch (Throwable th) {
            try {
                RxJavaPlugins.m4582b(th);
            } catch (Throwable th2) {
                lazySet(2, null);
                Object obj3 = get(0);
                if (!(obj3 == f39678a || !compareAndSet(0, obj3, f39681d) || obj3 == null)) {
                    ((DisposableContainer) obj3).mo5601c(this);
                }
                do {
                    obj2 = get(1);
                    if (obj2 == f39679b || obj2 == f39680c) {
                        break;
                    }
                } while (!compareAndSet(1, obj2, f39681d));
                throw th2;
            }
        }
        lazySet(2, null);
        Object obj4 = get(0);
        if (!(obj4 == f39678a || !compareAndSet(0, obj4, f39681d) || obj4 == null)) {
            ((DisposableContainer) obj4).mo5601c(this);
        }
        do {
            obj = get(1);
            if (obj == f39679b || obj == f39680c) {
                return;
            }
        } while (!compareAndSet(1, obj, f39681d));
    }

    @Override // io.reactivex.disposables.Disposable
    /* renamed from: a */
    public void mo124a() {
        Object obj;
        Object obj2;
        while (true) {
            Object obj3 = get(1);
            if (obj3 == f39681d || obj3 == f39679b || obj3 == f39680c) {
                break;
            }
            boolean z = get(2) != Thread.currentThread();
            if (compareAndSet(1, obj3, z ? f39680c : f39679b)) {
                if (obj3 != null) {
                    ((Future) obj3).cancel(z);
                }
            }
        }
        do {
            obj = get(0);
            if (obj == f39681d || obj == (obj2 = f39678a) || obj == null) {
                return;
            }
        } while (!compareAndSet(0, obj, obj2));
        ((DisposableContainer) obj).mo5601c(this);
    }
}
