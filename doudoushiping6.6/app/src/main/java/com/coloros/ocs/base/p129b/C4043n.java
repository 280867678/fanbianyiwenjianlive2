package com.coloros.ocs.base.p129b;

import androidx.annotation.NonNull;
import java.util.concurrent.Executor;

/* renamed from: com.coloros.ocs.base.b.n */
/* loaded from: classes2.dex */
final class C4043n<TResult, TContinuationResult> implements AbstractC4042m<TResult> {

    /* renamed from: a */
    AbstractC4023a<TResult, TContinuationResult> f11762a;

    /* renamed from: b */
    C4036j<TContinuationResult> f11763b;

    /* renamed from: c */
    private Executor f11764c;

    public C4043n(@NonNull Executor executor, @NonNull AbstractC4023a<TResult, TContinuationResult> aVar, @NonNull C4036j<TContinuationResult> jVar) {
        this.f11764c = executor;
        this.f11762a = aVar;
        this.f11763b = jVar;
    }

    @Override // com.coloros.ocs.base.p129b.AbstractC4042m
    /* renamed from: a */
    public final void mo57055a(@NonNull AbstractC4032g<TResult> gVar) {
        this.f11764c.execute(new RunnableC4052w(this, gVar));
    }
}
