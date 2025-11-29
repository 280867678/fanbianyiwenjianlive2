package io.reactivex.observers;

import io.reactivex.CompletableObserver;
import io.reactivex.annotations.NonNull;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.EndConsumerHelper;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public abstract class DisposableCompletableObserver implements CompletableObserver, Disposable {

    /* renamed from: a */
    public final AtomicReference<Disposable> f39856a = new AtomicReference<>();

    @Override // io.reactivex.CompletableObserver
    /* renamed from: a */
    public final void mo4508a(@NonNull Disposable disposable) {
        if (EndConsumerHelper.m4680a(this.f39856a, disposable, DisposableCompletableObserver.class)) {
            m4620b();
        }
    }

    /* renamed from: b */
    public void m4620b() {
    }

    @Override // io.reactivex.disposables.Disposable
    /* renamed from: d */
    public final boolean mo123d() {
        return this.f39856a.get() == DisposableHelper.DISPOSED;
    }

    @Override // io.reactivex.disposables.Disposable
    /* renamed from: a */
    public final void mo124a() {
        DisposableHelper.m5617a(this.f39856a);
    }
}
