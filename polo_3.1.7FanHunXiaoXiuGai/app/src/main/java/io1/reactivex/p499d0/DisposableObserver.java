package io1.reactivex.p499d0;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import io1.reactivex.Observer;
import io1.reactivex.p484b0.p497i.EndConsumerHelper;
import io1.reactivex.disposables.Disposable;

/* renamed from: f.a.d0.b */
/* loaded from: classes2.dex */
public abstract class DisposableObserver<T> implements Observer<T>, Disposable {
    public final AtomicReference<Disposable> upstream = new AtomicReference<>();

    @Override // p481f.p482a.p507y.Disposable
    public final void dispose() {
        DisposableHelper.dispose(this.upstream);
    }

    @Override // p481f.p482a.p507y.Disposable
    public final boolean isDisposed() {
        return this.upstream.get() == DisposableHelper.DISPOSED;
    }

    public void onStart() {
    }

    @Override // p481f.p482a.Observer
    public final void onSubscribe(Disposable bVar) {
        if (EndConsumerHelper.m622a(this.upstream, bVar, getClass())) {
            onStart();
        }
    }
}
