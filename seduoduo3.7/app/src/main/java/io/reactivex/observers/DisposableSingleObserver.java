package io.reactivex.observers;

import io.reactivex.SingleObserver;
import io.reactivex.annotations.NonNull;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.EndConsumerHelper;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public abstract class DisposableSingleObserver<T> implements SingleObserver<T>, Disposable {

    /* renamed from: a */
    public final AtomicReference<Disposable> f39859a = new AtomicReference<>();

    @Override // io.reactivex.SingleObserver
    /* renamed from: a */
    public final void mo4477a(@NonNull Disposable disposable) {
        if (EndConsumerHelper.m4680a(this.f39859a, disposable, DisposableSingleObserver.class)) {
            m4617b();
        }
    }

    /* renamed from: b */
    public void m4617b() {
    }

    @Override // io.reactivex.disposables.Disposable
    /* renamed from: d */
    public final boolean mo123d() {
        return this.f39859a.get() == DisposableHelper.DISPOSED;
    }

    @Override // io.reactivex.disposables.Disposable
    /* renamed from: a */
    public final void mo124a() {
        DisposableHelper.m5617a(this.f39859a);
    }
}
