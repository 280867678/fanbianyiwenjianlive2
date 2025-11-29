package io.reactivex.disposables;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class SerialDisposable implements Disposable {

    /* renamed from: a */
    public final AtomicReference<Disposable> f35558a = new AtomicReference<>();

    @Override // io.reactivex.disposables.Disposable
    /* renamed from: a */
    public void mo124a() {
        DisposableHelper.m5617a(this.f35558a);
    }

    @Override // io.reactivex.disposables.Disposable
    /* renamed from: d */
    public boolean mo123d() {
        return DisposableHelper.m5619a(this.f35558a.get());
    }
}
