package io.reactivex.internal.operators.observable;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class ObserverResourceWrapper<T> extends AtomicReference<Disposable> implements Observer<T>, Disposable {

    /* renamed from: a */
    public final Observer<? super T> f39182a;

    /* renamed from: b */
    public final AtomicReference<Disposable> f39183b = new AtomicReference<>();

    public ObserverResourceWrapper(Observer<? super T> observer) {
        this.f39182a = observer;
    }

    @Override // io.reactivex.Observer
    /* renamed from: a */
    public void mo119a(Disposable disposable) {
        if (DisposableHelper.m5613c(this.f39183b, disposable)) {
            this.f39182a.mo119a((Disposable) this);
        }
    }

    /* renamed from: b */
    public void m4877b(Disposable disposable) {
        DisposableHelper.m5615b(this, disposable);
    }

    @Override // io.reactivex.Observer
    /* renamed from: c */
    public void mo115c() {
        mo124a();
        this.f39182a.mo115c();
    }

    @Override // io.reactivex.disposables.Disposable
    /* renamed from: d */
    public boolean mo123d() {
        return this.f39183b.get() == DisposableHelper.DISPOSED;
    }

    @Override // io.reactivex.Observer
    /* renamed from: a */
    public void mo118a(T t) {
        this.f39182a.mo118a((Observer<? super T>) t);
    }

    @Override // io.reactivex.Observer
    /* renamed from: a */
    public void mo117a(Throwable th) {
        mo124a();
        this.f39182a.mo117a(th);
    }

    @Override // io.reactivex.disposables.Disposable
    /* renamed from: a */
    public void mo124a() {
        DisposableHelper.m5617a(this.f39183b);
        DisposableHelper.m5617a((AtomicReference<Disposable>) this);
    }
}
