package tencent.p558r7;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@20.1.2 */
/* renamed from: tencent.r7.n */
/* loaded from: classes.dex */
public final class RunnableC4920n implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ AbstractC4819e6 f19115a;

    /* renamed from: b */
    public final /* synthetic */ AbstractC4932o f19116b;

    public RunnableC4920n(AbstractC4932o oVar, AbstractC4819e6 e6Var) {
        this.f19116b = oVar;
        this.f19115a = e6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f19115a.mo4175c();
        if (C4776b.m4335a()) {
            this.f19115a.mo4177a().m4262r(this);
            return;
        }
        boolean z = this.f19116b.f19250c != 0;
        this.f19116b.f19250c = 0L;
        if (z) {
            this.f19116b.mo3942b();
        }
    }
}
