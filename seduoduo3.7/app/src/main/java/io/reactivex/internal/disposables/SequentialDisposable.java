package io.reactivex.internal.disposables;

import io.reactivex.disposables.Disposable;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class SequentialDisposable extends AtomicReference<Disposable> implements Disposable {
    public SequentialDisposable() {
    }

    /* renamed from: a */
    public boolean m5600a(Disposable disposable) {
        return DisposableHelper.m5616a((AtomicReference<Disposable>) this, disposable);
    }

    /* renamed from: b */
    public boolean m5599b(Disposable disposable) {
        return DisposableHelper.m5615b(this, disposable);
    }

    @Override // io.reactivex.disposables.Disposable
    /* renamed from: d */
    public boolean mo123d() {
        return DisposableHelper.m5619a(get());
    }

    public SequentialDisposable(Disposable disposable) {
        lazySet(disposable);
    }

    @Override // io.reactivex.disposables.Disposable
    /* renamed from: a */
    public void mo124a() {
        DisposableHelper.m5617a((AtomicReference<Disposable>) this);
    }
}
