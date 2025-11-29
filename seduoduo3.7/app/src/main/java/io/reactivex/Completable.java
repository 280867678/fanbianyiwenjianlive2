package io.reactivex;

import io.reactivex.annotations.CheckReturnValue;
import io.reactivex.annotations.NonNull;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.observers.EmptyCompletableObserver;
import io.reactivex.internal.operators.completable.CompletableFromCallable;
import io.reactivex.internal.operators.completable.CompletableFromRunnable;
import io.reactivex.internal.operators.completable.CompletableObserveOn;
import io.reactivex.internal.operators.completable.CompletableSubscribeOn;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.Callable;

/* loaded from: classes2.dex */
public abstract class Completable implements CompletableSource {
    @CheckReturnValue
    @NonNull
    /* renamed from: a */
    public static Completable m5755a(Callable<?> callable) {
        ObjectHelper.m5573a(callable, "callable is null");
        return RxJavaPlugins.m4604a(new CompletableFromCallable(callable));
    }

    /* renamed from: b */
    public static NullPointerException m5753b(Throwable th) {
        NullPointerException nullPointerException = new NullPointerException("Actually not, but can't pass out an exception otherwise...");
        nullPointerException.initCause(th);
        return nullPointerException;
    }

    /* renamed from: b */
    public abstract void mo4505b(CompletableObserver completableObserver);

    @CheckReturnValue
    @NonNull
    /* renamed from: a */
    public static Completable m5756a(Runnable runnable) {
        ObjectHelper.m5573a(runnable, "run is null");
        return RxJavaPlugins.m4604a(new CompletableFromRunnable(runnable));
    }

    @CheckReturnValue
    @NonNull
    /* renamed from: b */
    public final Completable m5754b(Scheduler scheduler) {
        ObjectHelper.m5573a(scheduler, "scheduler is null");
        return RxJavaPlugins.m4604a(new CompletableSubscribeOn(this, scheduler));
    }

    @CheckReturnValue
    @NonNull
    /* renamed from: a */
    public final Completable m5757a(Scheduler scheduler) {
        ObjectHelper.m5573a(scheduler, "scheduler is null");
        return RxJavaPlugins.m4604a(new CompletableObserveOn(this, scheduler));
    }

    /* renamed from: a */
    public final Disposable m5758a() {
        EmptyCompletableObserver emptyCompletableObserver = new EmptyCompletableObserver();
        mo5750a(emptyCompletableObserver);
        return emptyCompletableObserver;
    }

    @Override // io.reactivex.CompletableSource
    /* renamed from: a */
    public final void mo5750a(CompletableObserver completableObserver) {
        ObjectHelper.m5573a(completableObserver, "observer is null");
        try {
            CompletableObserver a = RxJavaPlugins.m4603a(this, completableObserver);
            ObjectHelper.m5573a(a, "The RxJavaPlugins.onSubscribe hook returned a null CompletableObserver. Please check the handler provided to RxJavaPlugins.setOnCompletableSubscribe for invalid null returns. Further reading: https://github.com/ReactiveX/RxJava/wiki/Plugins");
            mo4505b(a);
        } catch (NullPointerException e) {
            throw e;
        } catch (Throwable th) {
            Exceptions.m5628b(th);
            RxJavaPlugins.m4582b(th);
            throw m5753b(th);
        }
    }
}
