package io.reactivex.internal.operators.maybe;

import io.reactivex.Maybe;
import io.reactivex.MaybeObserver;
import io.reactivex.disposables.Disposables;

/* loaded from: classes2.dex */
public final class MaybeError<T> extends Maybe<T> {

    /* renamed from: a */
    public final Throwable f37481a;

    @Override // io.reactivex.Maybe
    /* renamed from: b */
    public void mo4499b(MaybeObserver<? super T> maybeObserver) {
        maybeObserver.mo4502a(Disposables.m5642a());
        maybeObserver.mo4500a(this.f37481a);
    }
}
