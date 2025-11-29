package tencent.p620t7;

import java.util.concurrent.Executor;

/* compiled from: com.google.android.gms:play-services-tasks@@18.0.1 */
/* renamed from: tencent.t7.y */
/* loaded from: classes.dex */
public final class C5432y<TResult, TContinuationResult> implements AbstractC5411e<TContinuationResult>, AbstractC5409d, AbstractC5407c, AbstractC5433z {

    /* renamed from: a */
    public final Executor f20571a;

    /* renamed from: b */
    public final AbstractC5414g<TResult, TContinuationResult> f20572b;

    /* renamed from: c */
    public final C5410d0<TContinuationResult> f20573c;

    public C5432y(Executor executor, AbstractC5414g<TResult, TContinuationResult> gVar, C5410d0<TContinuationResult> d0Var) {
        this.f20571a = executor;
        this.f20572b = gVar;
        this.f20573c = d0Var;
    }

    @Override // tencent.p620t7.AbstractC5407c
    /* renamed from: a */
    public final void mo3365a() {
        this.f20573c.m3383o();
    }

    @Override // tencent.p620t7.AbstractC5433z
    /* renamed from: b */
    public final void mo3362b(AbstractC5415h<TResult> hVar) {
        this.f20571a.execute(new RunnableC5431x(this, hVar));
    }

    @Override // tencent.p620t7.AbstractC5409d
    /* renamed from: c */
    public final void mo3364c(Exception exc) {
        this.f20573c.m3385m(exc);
    }

    @Override // tencent.p620t7.AbstractC5411e
    /* renamed from: d */
    public final void mo3363d(TContinuationResult tcontinuationresult) {
        this.f20573c.m3384n(tcontinuationresult);
    }
}
