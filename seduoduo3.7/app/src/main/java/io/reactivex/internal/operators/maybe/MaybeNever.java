package io.reactivex.internal.operators.maybe;

import io.reactivex.Maybe;
import io.reactivex.MaybeObserver;
import io.reactivex.internal.disposables.EmptyDisposable;

/* loaded from: classes2.dex */
public final class MaybeNever extends Maybe<Object> {

    /* renamed from: a */
    public static final MaybeNever f37589a = new MaybeNever();

    @Override // io.reactivex.Maybe
    /* renamed from: b */
    public void mo4499b(MaybeObserver<? super Object> maybeObserver) {
        maybeObserver.mo4502a(EmptyDisposable.NEVER);
    }
}
