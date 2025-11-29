package tencent.p558r7;

/* compiled from: com.google.android.gms:play-services-measurement@@20.1.2 */
/* renamed from: tencent.r7.u5 */
/* loaded from: classes.dex */
public final class RunnableC5010u5 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ C5016v f19458a;

    /* renamed from: b */
    public final /* synthetic */ String f19459b;

    /* renamed from: c */
    public final /* synthetic */ BinderC4783b6 f19460c;

    public RunnableC5010u5(BinderC4783b6 b6Var, C5016v vVar, String str) {
        this.f19460c = b6Var;
        this.f19458a = vVar;
        this.f19459b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f19460c.f18720a.m4211b();
        this.f19460c.f18720a.m4207j(this.f19458a, this.f19459b);
    }
}
