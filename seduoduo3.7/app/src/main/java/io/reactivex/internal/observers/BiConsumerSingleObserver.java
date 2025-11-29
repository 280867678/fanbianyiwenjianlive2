package io.reactivex.internal.observers;

import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BiConsumer;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class BiConsumerSingleObserver<T> extends AtomicReference<Disposable> implements SingleObserver<T>, Disposable {

    /* renamed from: a */
    public final BiConsumer<? super T, ? super Throwable> f35623a;

    @Override // io.reactivex.SingleObserver
    /* renamed from: a */
    public void mo4475a(Throwable th) {
        try {
            lazySet(DisposableHelper.DISPOSED);
            this.f35623a.accept(null, th);
        } catch (Throwable th2) {
            Exceptions.m5628b(th2);
            RxJavaPlugins.m4582b(new CompositeException(th, th2));
        }
    }

    @Override // io.reactivex.SingleObserver
    /* renamed from: c */
    public void mo4472c(T t) {
        try {
            lazySet(DisposableHelper.DISPOSED);
            this.f35623a.accept(t, null);
        } catch (Throwable th) {
            Exceptions.m5628b(th);
            RxJavaPlugins.m4582b(th);
        }
    }

    @Override // io.reactivex.disposables.Disposable
    /* renamed from: d */
    public boolean mo123d() {
        return get() == DisposableHelper.DISPOSED;
    }

    @Override // io.reactivex.SingleObserver
    /* renamed from: a */
    public void mo4477a(Disposable disposable) {
        DisposableHelper.m5613c(this, disposable);
    }

    @Override // io.reactivex.disposables.Disposable
    /* renamed from: a */
    public void mo124a() {
        DisposableHelper.m5617a((AtomicReference<Disposable>) this);
    }
}
