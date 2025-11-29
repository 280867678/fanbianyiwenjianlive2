package tencent.p558r7;

/* compiled from: com.google.android.gms:play-services-measurement@@20.1.2 */
/* renamed from: tencent.r7.k5 */
/* loaded from: classes.dex */
public final class RunnableC4890k5 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ C4788c f19020a;

    /* renamed from: b */
    public final /* synthetic */ C4991sa f19021b;

    /* renamed from: c */
    public final /* synthetic */ BinderC4783b6 f19022c;

    public RunnableC4890k5(BinderC4783b6 b6Var, C4788c cVar, C4991sa saVar) {
        this.f19022c = b6Var;
        this.f19020a = cVar;
        this.f19021b = saVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f19022c.f18720a.m4211b();
        if (this.f19020a.f18738c.m4117w() == null) {
            this.f19022c.f18720a.m4203n(this.f19020a, this.f19021b);
        } else {
            this.f19022c.f18720a.m4199r(this.f19020a, this.f19021b);
        }
    }
}
