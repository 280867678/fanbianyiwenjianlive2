package io.reactivex.observers;

import io.reactivex.CompletableObserver;
import io.reactivex.annotations.NonNull;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.ListCompositeDisposable;
import io.reactivex.internal.util.EndConsumerHelper;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public abstract class ResourceCompletableObserver implements CompletableObserver, Disposable {

    /* renamed from: a */
    public final AtomicReference<Disposable> f39860a = new AtomicReference<>();

    /* renamed from: b */
    public final ListCompositeDisposable f39861b = new ListCompositeDisposable();

    @Override // io.reactivex.CompletableObserver
    /* renamed from: a */
    public final void mo4508a(@NonNull Disposable disposable) {
        if (EndConsumerHelper.m4680a(this.f39860a, disposable, ResourceCompletableObserver.class)) {
            m4616b();
        }
    }

    /* renamed from: b */
    public void m4616b() {
    }

    @Override // io.reactivex.disposables.Disposable
    /* renamed from: d */
    public final boolean mo123d() {
        return DisposableHelper.m5619a(this.f39860a.get());
    }

    @Override // io.reactivex.disposables.Disposable
    /* renamed from: a */
    public final void mo124a() {
        if (DisposableHelper.m5617a(this.f39860a)) {
            this.f39861b.mo124a();
        }
    }
}
