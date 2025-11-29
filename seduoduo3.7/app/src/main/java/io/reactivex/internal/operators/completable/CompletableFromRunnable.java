package io.reactivex.internal.operators.completable;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.disposables.Disposables;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.plugins.RxJavaPlugins;

/* loaded from: classes2.dex */
public final class CompletableFromRunnable extends Completable {

    /* renamed from: a */
    public final Runnable f35757a;

    public CompletableFromRunnable(Runnable runnable) {
        this.f35757a = runnable;
    }

    @Override // io.reactivex.Completable
    /* renamed from: b */
    public void mo4505b(CompletableObserver completableObserver) {
        Disposable b = Disposables.m5639b();
        completableObserver.mo4508a(b);
        try {
            this.f35757a.run();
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
