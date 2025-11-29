package io.reactivex.internal.operators.maybe;

import io.reactivex.Maybe;
import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import java.util.concurrent.Callable;

/* loaded from: classes2.dex */
public final class MaybeDefer<T> extends Maybe<T> {

    /* renamed from: a */
    public final Callable<? extends MaybeSource<? extends T>> f37426a;

    @Override // io.reactivex.Maybe
    /* renamed from: b */
    public void mo4499b(MaybeObserver<? super T> maybeObserver) {
        try {
            MaybeSource<? extends T> call = this.f37426a.call();
            ObjectHelper.m5573a(call, "The maybeSupplier returned a null MaybeSource");
            call.mo5723a(maybeObserver);
        } catch (Throwable th) {
            Exceptions.m5628b(th);
            EmptyDisposable.m5607a(th, maybeObserver);
        }
    }
}
