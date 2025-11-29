package io.reactivex.observers;

import io.reactivex.Observer;
import io.reactivex.annotations.NonNull;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.EndConsumerHelper;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public abstract class DisposableObserver<T> implements Observer<T>, Disposable {

    /* renamed from: a */
    public final AtomicReference<Disposable> f39858a = new AtomicReference<>();

    @Override // io.reactivex.Observer
    /* renamed from: a */
    public final void mo119a(@NonNull Disposable disposable) {
        if (EndConsumerHelper.m4680a(this.f39858a, disposable, getClass())) {
            m4618f();
        }
    }

    @Override // io.reactivex.disposables.Disposable
    /* renamed from: d */
    public final boolean mo123d() {
        return this.f39858a.get() == DisposableHelper.DISPOSED;
    }

    /* renamed from: f */
    public void m4618f() {
    }

    @Override // io.reactivex.disposables.Disposable
    /* renamed from: a */
    public final void mo124a() {
        DisposableHelper.m5617a(this.f39858a);
    }
}
