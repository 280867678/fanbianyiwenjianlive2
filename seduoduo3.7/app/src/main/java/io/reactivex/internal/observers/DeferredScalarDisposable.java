package io.reactivex.internal.observers;

import io.reactivex.Observer;
import io.reactivex.annotations.Nullable;
import io.reactivex.plugins.RxJavaPlugins;

/* loaded from: classes2.dex */
public class DeferredScalarDisposable<T> extends BasicIntQueueDisposable<T> {

    /* renamed from: a */
    public final Observer<? super T> f35638a;

    /* renamed from: b */
    public T f35639b;

    public DeferredScalarDisposable(Observer<? super T> observer) {
        this.f35638a = observer;
    }

    @Override // io.reactivex.internal.fuseable.QueueFuseable
    /* renamed from: a */
    public final int mo4461a(int i) {
        if ((i & 2) == 0) {
            return 0;
        }
        lazySet(8);
        return 2;
    }

    /* renamed from: b */
    public final void m5563b(T t) {
        int i = get();
        if ((i & 54) == 0) {
            Observer<? super T> observer = this.f35638a;
            if (i == 8) {
                this.f35639b = t;
                lazySet(16);
                observer.mo118a((Observer<? super T>) null);
            } else {
                lazySet(2);
                observer.mo118a((Observer<? super T>) t);
            }
            if (get() != 4) {
                observer.mo115c();
            }
        }
    }

    @Override // io.reactivex.internal.fuseable.SimpleQueue
    public final void clear() {
        lazySet(32);
        this.f35639b = null;
    }

    @Override // io.reactivex.disposables.Disposable
    /* renamed from: d */
    public final boolean mo123d() {
        return get() == 4;
    }

    /* renamed from: e */
    public final boolean m5561e() {
        return getAndSet(4) != 4;
    }

    @Override // io.reactivex.internal.fuseable.SimpleQueue
    public final boolean isEmpty() {
        return get() != 16;
    }

    @Override // io.reactivex.internal.fuseable.SimpleQueue
    @Nullable
    public final T poll() throws Exception {
        if (get() != 16) {
            return null;
        }
        T t = this.f35639b;
        this.f35639b = null;
        lazySet(32);
        return t;
    }

    @Override // io.reactivex.disposables.Disposable
    /* renamed from: a */
    public void mo124a() {
        set(4);
        this.f35639b = null;
    }

    /* renamed from: b */
    public final void m5562b(Throwable th) {
        if ((get() & 54) != 0) {
            RxJavaPlugins.m4582b(th);
            return;
        }
        lazySet(2);
        this.f35638a.mo117a(th);
    }

    /* renamed from: b */
    public final void m5564b() {
        if ((get() & 54) == 0) {
            lazySet(2);
            this.f35638a.mo115c();
        }
    }
}
