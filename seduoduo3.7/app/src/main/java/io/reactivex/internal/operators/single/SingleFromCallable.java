package io.reactivex.internal.operators.single;

import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.disposables.Disposables;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.Callable;

/* loaded from: classes2.dex */
public final class SingleFromCallable<T> extends Single<T> {

    /* renamed from: a */
    public final Callable<? extends T> f39492a;

    public SingleFromCallable(Callable<? extends T> callable) {
        this.f39492a = callable;
    }

    @Override // io.reactivex.Single
    /* renamed from: b */
    public void mo4474b(SingleObserver<? super T> singleObserver) {
        Disposable b = Disposables.m5639b();
        singleObserver.mo4477a(b);
        if (!b.mo123d()) {
            try {
                Object obj = (T) this.f39492a.call();
                ObjectHelper.m5573a(obj, "The callable returned a null value");
                if (!b.mo123d()) {
                    singleObserver.mo4472c(obj);
                }
            } catch (Throwable th) {
                Exceptions.m5628b(th);
                if (!b.mo123d()) {
                    singleObserver.mo4475a(th);
                } else {
                    RxJavaPlugins.m4582b(th);
                }
            }
        }
    }
}
