package io.reactivex.internal.observers;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;

/* loaded from: classes2.dex */
public abstract class DeferredScalarObserver<T, R> extends DeferredScalarDisposable<R> implements Observer<T> {

    /* renamed from: c */
    public Disposable f35640c;

    @Override // io.reactivex.Observer
    /* renamed from: a */
    public void mo119a(Disposable disposable) {
        if (DisposableHelper.m5618a(this.f35640c, disposable)) {
            this.f35640c = disposable;
            this.f35638a.mo119a((Disposable) this);
        }
    }

    @Override // io.reactivex.Observer
    /* renamed from: c */
    public void mo115c() {
        T t = this.f35639b;
        if (t != null) {
            this.f35639b = null;
            m5563b((DeferredScalarObserver<T, R>) t);
            return;
        }
        m5564b();
    }

    @Override // io.reactivex.Observer
    /* renamed from: a */
    public void mo117a(Throwable th) {
        this.f35639b = null;
        m5562b(th);
    }

    @Override // io.reactivex.internal.observers.DeferredScalarDisposable, io.reactivex.disposables.Disposable
    /* renamed from: a */
    public void mo124a() {
        super.mo124a();
        this.f35640c.mo124a();
    }
}
