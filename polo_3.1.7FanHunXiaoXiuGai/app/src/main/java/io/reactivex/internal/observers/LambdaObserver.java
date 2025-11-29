package io.reactivex.internal.observers;

import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import io1.reactivex.Observer;
import io1.reactivex.functions.Action;
import io1.reactivex.functions.Consumer;
import io1.reactivex.p484b0.p486b.Functions;
import io1.reactivex.p499d0.LambdaConsumerIntrospection;
import io1.reactivex.plugins.RxJavaPlugins;
import io1.reactivex.disposables.Disposable;
import io1.reactivex.p508z.Exceptions;

/* loaded from: classes2.dex */
public final class LambdaObserver<T> extends AtomicReference<Disposable> implements Observer<T>, Disposable, LambdaConsumerIntrospection {
    public static final long serialVersionUID = -7251123623727029452L;
    public final Action onComplete;
    public final Consumer<? super Throwable> onError;
    public final Consumer<? super T> onNext;
    public final Consumer<? super Disposable> onSubscribe;

    public LambdaObserver(Consumer<? super T> eVar, Consumer<? super Throwable> eVar2, Action aVar, Consumer<? super Disposable> eVar3) {
        this.onNext = eVar;
        this.onError = eVar2;
        this.onComplete = aVar;
        this.onSubscribe = eVar3;
    }

    @Override // p481f.p482a.p507y.Disposable
    public void dispose() {
        DisposableHelper.dispose(this);
    }

    public boolean hasCustomOnError() {
        return this.onError != Functions.f20530e;
    }

    @Override // p481f.p482a.p507y.Disposable
    public boolean isDisposed() {
        return get() == DisposableHelper.DISPOSED;
    }

    @Override // p481f.p482a.Observer
    public void onComplete() {
        if (!isDisposed()) {
            lazySet(DisposableHelper.DISPOSED);
            try {
                this.onComplete.run();
            } catch (Throwable th) {
                Exceptions.m440b(th);
                RxJavaPlugins.m586b(th);
            }
        }
    }

    @Override // p481f.p482a.Observer
    public void onError(Throwable th) {
        if (!isDisposed()) {
            lazySet(DisposableHelper.DISPOSED);
            try {
                this.onError.accept(th);
            } catch (Throwable th2) {
                Exceptions.m440b(th2);
                RxJavaPlugins.m586b(new CompositeException(th, th2));
            }
        } else {
            RxJavaPlugins.m586b(th);
        }
    }

    @Override // p481f.p482a.Observer
    public void onNext(T t) {
        if (!isDisposed()) {
            try {
                this.onNext.accept(t);
            } catch (Throwable th) {
                Exceptions.m440b(th);
                get().dispose();
                onError(th);
            }
        }
    }

    @Override // p481f.p482a.Observer
    public void onSubscribe(Disposable bVar) {
        if (DisposableHelper.setOnce(this, bVar)) {
            try {
                this.onSubscribe.accept(this);
            } catch (Throwable th) {
                Exceptions.m440b(th);
                bVar.dispose();
                onError(th);
            }
        }
    }
}
