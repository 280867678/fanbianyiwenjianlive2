package tencent.p558r7;

import tencent.p681v6.C5817h0;

/* compiled from: com.google.android.gms:play-services-measurement@@20.1.2 */
/* renamed from: tencent.r7.s5 */
/* loaded from: classes.dex */
public final class RunnableC4986s5 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ C4991sa f19383a;

    /* renamed from: b */
    public final /* synthetic */ BinderC4783b6 f19384b;

    public RunnableC4986s5(BinderC4783b6 b6Var, C4991sa saVar) {
        this.f19384b = b6Var;
        this.f19383a = saVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f19384b.f18720a.m4211b();
        C4859ha haVar = this.f19384b.f18720a;
        C4991sa saVar = this.f19383a;
        haVar.mo4177a().mo4266h();
        haVar.m4210g();
        C5817h0.m2436n(saVar.f19403a);
        C4860i b = C4860i.m4189b(saVar.f19424v);
        C4860i L = haVar.m4218L(saVar.f19403a);
        haVar.mo4174d().f19586n.m3907c("Setting consent, package, consent", saVar.f19403a, b);
        haVar.m4198s(saVar.f19403a, b);
        if (b.m4184g(L)) {
            haVar.m4201p(saVar);
        }
    }
}
