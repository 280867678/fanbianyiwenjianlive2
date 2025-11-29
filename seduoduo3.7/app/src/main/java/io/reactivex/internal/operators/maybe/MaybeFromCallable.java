package io.reactivex.internal.operators.maybe;

import io.reactivex.Maybe;
import io.reactivex.MaybeObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.disposables.Disposables;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.Callable;

/* loaded from: classes2.dex */
public final class MaybeFromCallable<T> extends Maybe<T> implements Callable<T> {

    /* renamed from: a */
    public final Callable<? extends T> f37545a;

    @Override // io.reactivex.Maybe
    /* renamed from: b */
    public void mo4499b(MaybeObserver<? super T> maybeObserver) {
        Disposable b = Disposables.m5639b();
        maybeObserver.mo4502a(b);
        if (!b.mo123d()) {
            try {
                Object obj = (T) this.f37545a.call();
                if (b.mo123d()) {
                    return;
                }
                if (obj == null) {
                    maybeObserver.mo4497c();
                } else {
                    maybeObserver.mo4496c(obj);
                }
            } catch (Throwable th) {
                Exceptions.m5628b(th);
                if (!b.mo123d()) {
                    maybeObserver.mo4500a(th);
                } else {
                    RxJavaPlugins.m4582b(th);
                }
            }
        }
    }

    @Override // java.util.concurrent.Callable
    public T call() throws Exception {
        return this.f37545a.call();
    }
}
