package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableOperator;
import io.reactivex.Observer;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.plugins.RxJavaPlugins;

/* loaded from: classes2.dex */
public final class ObservableLift<R, T> extends AbstractObservableWithUpstream<T, R> {

    /* renamed from: b */
    public final ObservableOperator<? extends R, ? super T> f38528b;

    @Override // io.reactivex.Observable
    /* renamed from: b */
    public void mo120b(Observer<? super R> observer) {
        try {
            Observer<? super Object> a = this.f38528b.m5673a(observer);
            ObjectHelper.m5573a(a, "Operator " + this.f38528b + " returned a null Observer");
            this.f37911a.mo4970a(a);
        } catch (NullPointerException e) {
            throw e;
        } catch (Throwable th) {
            Exceptions.m5628b(th);
            RxJavaPlugins.m4582b(th);
            NullPointerException nullPointerException = new NullPointerException("Actually not, but can't throw other exceptions due to RS");
            nullPointerException.initCause(th);
            throw nullPointerException;
        }
    }
}
