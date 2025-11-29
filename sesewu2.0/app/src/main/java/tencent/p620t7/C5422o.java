package tencent.p620t7;

import java.util.concurrent.Executor;

/* compiled from: com.google.android.gms:play-services-tasks@@18.0.1 */
/* renamed from: tencent.t7.o */
/* loaded from: classes.dex */
public final class C5422o<TResult, TContinuationResult> implements AbstractC5433z<TResult> {

    /* renamed from: a */
    public final Executor f20547a;

    /* renamed from: b */
    public final AbstractC5403a<TResult, TContinuationResult> f20548b;

    /* renamed from: c */
    public final C5410d0<TContinuationResult> f20549c;

    public C5422o(Executor executor, AbstractC5403a<TResult, TContinuationResult> aVar, C5410d0<TContinuationResult> d0Var) {
        this.f20547a = executor;
        this.f20548b = aVar;
        this.f20549c = d0Var;
    }

    @Override // tencent.p620t7.AbstractC5433z
    /* renamed from: b */
    public final void mo3362b(AbstractC5415h<TResult> hVar) {
        this.f20547a.execute(new RunnableC5421n(this, hVar));
    }
}
