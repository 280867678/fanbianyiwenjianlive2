package io.reactivex.observers;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.ListCompositeDisposable;
import io.reactivex.internal.util.EndConsumerHelper;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public abstract class ResourceObserver<T> implements Observer<T>, Disposable {

    /* renamed from: a */
    public final AtomicReference<Disposable> f39864a = new AtomicReference<>();

    /* renamed from: b */
    public final ListCompositeDisposable f39865b = new ListCompositeDisposable();

    @Override // io.reactivex.Observer
    /* renamed from: a */
    public final void mo119a(Disposable disposable) {
        if (EndConsumerHelper.m4680a(this.f39864a, disposable, ResourceObserver.class)) {
            m4614b();
        }
    }

    /* renamed from: b */
    public void m4614b() {
    }

    @Override // io.reactivex.disposables.Disposable
    /* renamed from: d */
    public final boolean mo123d() {
        return DisposableHelper.m5619a(this.f39864a.get());
    }

    @Override // io.reactivex.disposables.Disposable
    /* renamed from: a */
    public final void mo124a() {
        if (DisposableHelper.m5617a(this.f39864a)) {
            this.f39865b.mo124a();
        }
    }
}
