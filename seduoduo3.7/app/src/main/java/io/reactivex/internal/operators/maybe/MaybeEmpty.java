package io.reactivex.internal.operators.maybe;

import io.reactivex.Maybe;
import io.reactivex.MaybeObserver;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.fuseable.ScalarCallable;

/* loaded from: classes2.dex */
public final class MaybeEmpty extends Maybe<Object> implements ScalarCallable<Object> {

    /* renamed from: a */
    public static final MaybeEmpty f37471a = new MaybeEmpty();

    @Override // io.reactivex.Maybe
    /* renamed from: b */
    public void mo4499b(MaybeObserver<? super Object> maybeObserver) {
        EmptyDisposable.m5610a(maybeObserver);
    }

    @Override // io.reactivex.internal.fuseable.ScalarCallable, java.util.concurrent.Callable
    public Object call() {
        return null;
    }
}
