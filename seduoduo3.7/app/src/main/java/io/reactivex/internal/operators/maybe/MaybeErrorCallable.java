package io.reactivex.internal.operators.maybe;

import io.reactivex.Maybe;
import io.reactivex.MaybeObserver;
import io.reactivex.disposables.Disposables;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.functions.ObjectHelper;
import java.util.concurrent.Callable;

/* loaded from: classes2.dex */
public final class MaybeErrorCallable<T> extends Maybe<T> {

    /* renamed from: a */
    public final Callable<? extends Throwable> f37482a;

    @Override // io.reactivex.Maybe
    /* renamed from: b */
    public void mo4499b(MaybeObserver<? super T> maybeObserver) {
        Throwable th;
        maybeObserver.mo4502a(Disposables.m5642a());
        try {
            Throwable call = this.f37482a.call();
            ObjectHelper.m5573a(call, "Callable returned null throwable. Null values are generally not allowed in 2.x operators and sources.");
            th = call;
        } catch (Throwable th2) {
            th = th2;
            Exceptions.m5628b(th);
        }
        maybeObserver.mo4500a(th);
    }
}
