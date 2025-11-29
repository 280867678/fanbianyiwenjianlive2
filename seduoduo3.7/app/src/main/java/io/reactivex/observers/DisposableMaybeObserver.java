package io.reactivex.observers;

import io.reactivex.MaybeObserver;
import io.reactivex.annotations.NonNull;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.EndConsumerHelper;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public abstract class DisposableMaybeObserver<T> implements MaybeObserver<T>, Disposable {

    /* renamed from: a */
    public final AtomicReference<Disposable> f39857a = new AtomicReference<>();

    @Override // io.reactivex.MaybeObserver
    /* renamed from: a */
    public final void mo4502a(@NonNull Disposable disposable) {
        if (EndConsumerHelper.m4680a(this.f39857a, disposable, DisposableMaybeObserver.class)) {
            m4619b();
        }
    }

    /* renamed from: b */
    public void m4619b() {
    }

    @Override // io.reactivex.disposables.Disposable
    /* renamed from: d */
    public final boolean mo123d() {
        return this.f39857a.get() == DisposableHelper.DISPOSED;
    }

    @Override // io.reactivex.disposables.Disposable
    /* renamed from: a */
    public final void mo124a() {
        DisposableHelper.m5617a(this.f39857a);
    }
}
