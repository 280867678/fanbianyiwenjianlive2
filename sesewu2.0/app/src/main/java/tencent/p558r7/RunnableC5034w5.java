package tencent.p558r7;

/* compiled from: com.google.android.gms:play-services-measurement@@20.1.2 */
/* renamed from: tencent.r7.w5 */
/* loaded from: classes.dex */
public final class RunnableC5034w5 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ C4895ka f19509a;

    /* renamed from: b */
    public final /* synthetic */ C4991sa f19510b;

    /* renamed from: c */
    public final /* synthetic */ BinderC4783b6 f19511c;

    public RunnableC5034w5(BinderC4783b6 b6Var, C4895ka kaVar, C4991sa saVar) {
        this.f19511c = b6Var;
        this.f19509a = kaVar;
        this.f19510b = saVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f19511c.f18720a.m4211b();
        if (this.f19509a.m4117w() == null) {
            this.f19511c.f18720a.m4202o(this.f19509a, this.f19510b);
        } else {
            this.f19511c.f18720a.m4197t(this.f19509a, this.f19510b);
        }
    }
}
