package io.reactivex.internal.observers;

import io.reactivex.CompletableObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.exceptions.OnErrorNotImplementedException;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.observers.LambdaConsumerIntrospection;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class CallbackCompletableObserver extends AtomicReference<Disposable> implements CompletableObserver, Disposable, Consumer<Throwable>, LambdaConsumerIntrospection {

    /* renamed from: a */
    public final Consumer<? super Throwable> f35634a;

    /* renamed from: b */
    public final Action f35635b;

    @Override // io.reactivex.CompletableObserver
    /* renamed from: a */
    public void mo4506a(Throwable th) {
        try {
            this.f35634a.accept(th);
        } catch (Throwable th2) {
            Exceptions.m5628b(th2);
            RxJavaPlugins.m4582b(th2);
        }
        lazySet(DisposableHelper.DISPOSED);
    }

    /* renamed from: b */
    public void accept(Throwable th) {
        RxJavaPlugins.m4582b(new OnErrorNotImplementedException(th));
    }

    @Override // io.reactivex.CompletableObserver
    /* renamed from: c */
    public void mo4503c() {
        try {
            this.f35635b.run();
        } catch (Throwable th) {
            Exceptions.m5628b(th);
            RxJavaPlugins.m4582b(th);
        }
        lazySet(DisposableHelper.DISPOSED);
    }

    @Override // io.reactivex.disposables.Disposable
    /* renamed from: d */
    public boolean mo123d() {
        return get() == DisposableHelper.DISPOSED;
    }

    @Override // io.reactivex.CompletableObserver
    /* renamed from: a */
    public void mo4508a(Disposable disposable) {
        DisposableHelper.m5613c(this, disposable);
    }

    @Override // io.reactivex.disposables.Disposable
    /* renamed from: a */
    public void mo124a() {
        DisposableHelper.m5617a((AtomicReference<Disposable>) this);
    }
}
