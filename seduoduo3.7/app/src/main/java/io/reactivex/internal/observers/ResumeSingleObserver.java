package io.reactivex.internal.observers;

import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class ResumeSingleObserver<T> implements SingleObserver<T> {

    /* renamed from: a */
    public final AtomicReference<Disposable> f35670a;

    /* renamed from: b */
    public final SingleObserver<? super T> f35671b;

    public ResumeSingleObserver(AtomicReference<Disposable> atomicReference, SingleObserver<? super T> singleObserver) {
        this.f35670a = atomicReference;
        this.f35671b = singleObserver;
    }

    @Override // io.reactivex.SingleObserver
    /* renamed from: a */
    public void mo4477a(Disposable disposable) {
        DisposableHelper.m5616a(this.f35670a, disposable);
    }

    @Override // io.reactivex.SingleObserver
    /* renamed from: c */
    public void mo4472c(T t) {
        this.f35671b.mo4472c(t);
    }

    @Override // io.reactivex.SingleObserver
    /* renamed from: a */
    public void mo4475a(Throwable th) {
        this.f35671b.mo4475a(th);
    }
}
