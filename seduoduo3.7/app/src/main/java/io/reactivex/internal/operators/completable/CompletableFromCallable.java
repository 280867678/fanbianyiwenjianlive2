package io.reactivex.internal.operators.completable;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.disposables.Disposables;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.Callable;

/* loaded from: classes2.dex */
public final class CompletableFromCallable extends Completable {

    /* renamed from: a */
    public final Callable<?> f35751a;

    public CompletableFromCallable(Callable<?> callable) {
        this.f35751a = callable;
    }

    @Override // io.reactivex.Completable
    /* renamed from: b */
    public void mo4505b(CompletableObserver completableObserver) {
        Disposable b = Disposables.m5639b();
        completableObserver.mo4508a(b);
        try {
            this.f35751a.call();
            if (!b.mo123d()) {
                completableObserver.mo4503c();
            }
        } catch (Throwable th) {
            Exceptions.m5628b(th);
            if (!b.mo123d()) {
                completableObserver.mo4506a(th);
            } else {
                RxJavaPlugins.m4582b(th);
            }
        }
    }
}
