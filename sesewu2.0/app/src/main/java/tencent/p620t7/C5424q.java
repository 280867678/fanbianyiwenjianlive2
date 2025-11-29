package tencent.p620t7;

import java.util.concurrent.Executor;

/* compiled from: com.google.android.gms:play-services-tasks@@18.0.1 */
/* renamed from: tencent.t7.q */
/* loaded from: classes.dex */
public final class C5424q<TResult, TContinuationResult> implements AbstractC5411e<TContinuationResult>, AbstractC5409d, AbstractC5407c, AbstractC5433z {

    /* renamed from: a */
    public final Executor f20552a;

    /* renamed from: b */
    public final AbstractC5403a<TResult, AbstractC5415h<TContinuationResult>> f20553b;

    /* renamed from: c */
    public final C5410d0<TContinuationResult> f20554c;

    public C5424q(Executor executor, AbstractC5403a<TResult, AbstractC5415h<TContinuationResult>> aVar, C5410d0<TContinuationResult> d0Var) {
        this.f20552a = executor;
        this.f20553b = aVar;
        this.f20554c = d0Var;
    }

    @Override // tencent.p620t7.AbstractC5407c
    /* renamed from: a */
    public final void mo3365a() {
        this.f20554c.m3383o();
    }

    @Override // tencent.p620t7.AbstractC5433z
    /* renamed from: b */
    public final void mo3362b(AbstractC5415h<TResult> hVar) {
        this.f20552a.execute(new RunnableC5423p(this, hVar));
    }

    @Override // tencent.p620t7.AbstractC5409d
    /* renamed from: c */
    public final void mo3364c(Exception exc) {
        this.f20554c.m3385m(exc);
    }

    @Override // tencent.p620t7.AbstractC5411e
    /* renamed from: d */
    public final void mo3363d(TContinuationResult tcontinuationresult) {
        this.f20554c.m3384n(tcontinuationresult);
    }
}
