package io.reactivex.internal.observers;

import io.reactivex.Observer;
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
public final class LambdaObserver<T> extends AtomicReference<Disposable> implements Observer<T>, Disposable, LambdaConsumerIntrospection {

    /* renamed from: a */
    public final Consumer<? super T> f35660a;

    /* renamed from: b */
    public final Consumer<? super Throwable> f35661b;

    /* renamed from: c */
    public final Action f35662c;

    /* renamed from: d */
    public final Consumer<? super Disposable> f35663d;

    public LambdaObserver(Consumer<? super T> consumer, Consumer<? super Throwable> consumer2, Action action, Consumer<? super Disposable> consumer3) {
        this.f35660a = consumer;
        this.f35661b = consumer2;
        this.f35662c = action;
        this.f35663d = consumer3;
    }

    @Override // io.reactivex.Observer
    /* renamed from: a */
    public void mo119a(Disposable disposable) {
        if (DisposableHelper.m5613c(this, disposable)) {
            try {
                this.f35663d.accept(this);
            } catch (Throwable th) {
                Exceptions.m5628b(th);
                disposable.mo124a();
                mo117a(th);
            }
        }
    }

    @Override // io.reactivex.Observer
    /* renamed from: c */
    public void mo115c() {
        if (!mo123d()) {
            lazySet(DisposableHelper.DISPOSED);
            try {
                this.f35662c.run();
            } catch (Throwable th) {
                Exceptions.m5628b(th);
                RxJavaPlugins.m4582b(th);
            }
        }
    }

    @Override // io.reactivex.disposables.Disposable
    /* renamed from: d */
    public boolean mo123d() {
        return get() == DisposableHelper.DISPOSED;
    }

    @Override // io.reactivex.Observer
    /* renamed from: a */
    public void mo118a(T t) {
        if (!mo123d()) {
            try {
                this.f35660a.accept(t);
            } catch (Throwable th) {
                Exceptions.m5628b(th);
                get().mo124a();
                mo117a(th);
            }
        }
    }

    @Override // io.reactivex.Observer
    /* renamed from: a */
    public void mo117a(Throwable th) {
        if (!mo123d()) {
            lazySet(DisposableHelper.DISPOSED);
            try {
                this.f35661b.accept(th);
            } catch (Throwable th2) {
                Exceptions.m5628b(th2);
                RxJavaPlugins.m4582b(new CompositeException(th, th2));
            }
        } else {
            RxJavaPlugins.m4582b(th);
        }
    }

    @Override // io.reactivex.disposables.Disposable
    /* renamed from: a */
    public void mo124a() {
        DisposableHelper.m5617a((AtomicReference<Disposable>) this);
    }
}
