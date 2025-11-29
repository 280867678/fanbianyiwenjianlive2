package io.reactivex.observers;

import io.reactivex.MaybeObserver;
import io.reactivex.annotations.NonNull;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.ListCompositeDisposable;
import io.reactivex.internal.util.EndConsumerHelper;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public abstract class ResourceMaybeObserver<T> implements MaybeObserver<T>, Disposable {

    /* renamed from: a */
    public final AtomicReference<Disposable> f39862a = new AtomicReference<>();

    /* renamed from: b */
    public final ListCompositeDisposable f39863b = new ListCompositeDisposable();

    @Override // io.reactivex.MaybeObserver
    /* renamed from: a */
    public final void mo4502a(@NonNull Disposable disposable) {
        if (EndConsumerHelper.m4680a(this.f39862a, disposable, ResourceMaybeObserver.class)) {
            m4615b();
        }
    }

    /* renamed from: b */
    public void m4615b() {
    }

    @Override // io.reactivex.disposables.Disposable
    /* renamed from: d */
    public final boolean mo123d() {
        return DisposableHelper.m5619a(this.f39862a.get());
    }

    @Override // io.reactivex.disposables.Disposable
    /* renamed from: a */
    public final void mo124a() {
        if (DisposableHelper.m5617a(this.f39862a)) {
            this.f39863b.mo124a();
        }
    }
}
