package io.reactivex.internal.operators.maybe;

import io.reactivex.MaybeObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.observers.LambdaConsumerIntrospection;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class MaybeCallbackObserver<T> extends AtomicReference<Disposable> implements MaybeObserver<T>, Disposable, LambdaConsumerIntrospection {

    /* renamed from: a */
    public final Consumer<? super T> f37389a;

    /* renamed from: b */
    public final Consumer<? super Throwable> f37390b;

    /* renamed from: c */
    public final Action f37391c;

    @Override // io.reactivex.disposables.Disposable
    /* renamed from: a */
    public void mo124a() {
        DisposableHelper.m5617a((AtomicReference<Disposable>) this);
    }

    @Override // io.reactivex.MaybeObserver
    /* renamed from: c */
    public void mo4496c(T t) {
        lazySet(DisposableHelper.DISPOSED);
        try {
            this.f37389a.accept(t);
        } catch (Throwable th) {
            Exceptions.m5628b(th);
            RxJavaPlugins.m4582b(th);
        }
    }

    @Override // io.reactivex.disposables.Disposable
    /* renamed from: d */
    public boolean mo123d() {
        return DisposableHelper.m5619a(get());
    }

    @Override // io.reactivex.MaybeObserver
    /* renamed from: a */
    public void mo4502a(Disposable disposable) {
        DisposableHelper.m5613c(this, disposable);
    }

    @Override // io.reactivex.MaybeObserver
    /* renamed from: a */
    public void mo4500a(Throwable th) {
        lazySet(DisposableHelper.DISPOSED);
        try {
            this.f37390b.accept(th);
        } catch (Throwable th2) {
            Exceptions.m5628b(th2);
            RxJavaPlugins.m4582b(new CompositeException(th, th2));
        }
    }

    @Override // io.reactivex.MaybeObserver
    /* renamed from: c */
    public void mo4497c() {
        lazySet(DisposableHelper.DISPOSED);
        try {
            this.f37391c.run();
        } catch (Throwable th) {
            Exceptions.m5628b(th);
            RxJavaPlugins.m4582b(th);
        }
    }
}
