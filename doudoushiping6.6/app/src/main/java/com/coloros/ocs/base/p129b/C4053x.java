package com.coloros.ocs.base.p129b;

import androidx.annotation.NonNull;
import java.util.concurrent.Executor;

/* renamed from: com.coloros.ocs.base.b.x */
/* loaded from: classes2.dex */
final class C4053x<TResult, TContinuationResult> implements AbstractC4027b, AbstractC4029d, AbstractC4030e<TContinuationResult>, AbstractC4042m<TResult> {

    /* renamed from: a */
    AbstractC4031f<TResult, TContinuationResult> f11786a;

    /* renamed from: b */
    private Executor f11787b;

    /* renamed from: c */
    private C4036j<TContinuationResult> f11788c;

    public C4053x(@NonNull Executor executor, @NonNull AbstractC4031f<TResult, TContinuationResult> fVar, @NonNull C4036j<TContinuationResult> jVar) {
        this.f11787b = executor;
        this.f11786a = fVar;
        this.f11788c = jVar;
    }

    @Override // com.coloros.ocs.base.p129b.AbstractC4042m
    /* renamed from: a */
    public final void mo57055a(@NonNull AbstractC4032g<TResult> gVar) {
        this.f11787b.execute(new RunnableC4054y(this, gVar));
    }

    @Override // com.coloros.ocs.base.p129b.AbstractC4030e
    /* renamed from: a */
    public final void mo57053a(TContinuationResult tcontinuationresult) {
        this.f11788c.m57096a((C4036j<TContinuationResult>) tcontinuationresult);
    }

    @Override // com.coloros.ocs.base.p129b.AbstractC4029d
    /* renamed from: a */
    public final void mo57054a(@NonNull Exception exc) {
        this.f11788c.m57097a(exc);
    }

    @Override // com.coloros.ocs.base.p129b.AbstractC4027b
    /* renamed from: a */
    public final void mo57056a() {
        this.f11788c.m57081f();
    }
}
