package io.reactivex.internal.operators.maybe;

import io.reactivex.MaybeObserver;
import io.reactivex.MaybeOperator;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;

/* loaded from: classes2.dex */
public final class MaybeLift<T, R> extends AbstractMaybeWithUpstream<T, R> {

    /* renamed from: b */
    public final MaybeOperator<? extends R, ? super T> f37569b;

    @Override // io.reactivex.Maybe
    /* renamed from: b */
    public void mo4499b(MaybeObserver<? super R> maybeObserver) {
        try {
            MaybeObserver<? super Object> a = this.f37569b.m5724a(maybeObserver);
            ObjectHelper.m5573a(a, "The operator returned a null MaybeObserver");
            this.f37375a.mo5723a(a);
        } catch (Throwable th) {
            Exceptions.m5628b(th);
            EmptyDisposable.m5607a(th, maybeObserver);
        }
    }
}
