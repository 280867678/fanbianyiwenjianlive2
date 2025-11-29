package io.reactivex.observers;

import io.reactivex.SingleObserver;
import io.reactivex.annotations.NonNull;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.ListCompositeDisposable;
import io.reactivex.internal.util.EndConsumerHelper;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public abstract class ResourceSingleObserver<T> implements SingleObserver<T>, Disposable {

    /* renamed from: a */
    public final AtomicReference<Disposable> f39866a = new AtomicReference<>();

    /* renamed from: b */
    public final ListCompositeDisposable f39867b = new ListCompositeDisposable();

    @Override // io.reactivex.SingleObserver
    /* renamed from: a */
    public final void mo4477a(@NonNull Disposable disposable) {
        if (EndConsumerHelper.m4680a(this.f39866a, disposable, ResourceSingleObserver.class)) {
            m4613b();
        }
    }

    /* renamed from: b */
    public void m4613b() {
    }

    @Override // io.reactivex.disposables.Disposable
    /* renamed from: d */
    public final boolean mo123d() {
        return DisposableHelper.m5619a(this.f39866a.get());
    }

    @Override // io.reactivex.disposables.Disposable
    /* renamed from: a */
    public final void mo124a() {
        if (DisposableHelper.m5617a(this.f39866a)) {
            this.f39867b.mo124a();
        }
    }
}
