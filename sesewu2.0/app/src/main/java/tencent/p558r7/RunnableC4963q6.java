package tencent.p558r7;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@20.1.2 */
/* renamed from: tencent.r7.q6 */
/* loaded from: classes.dex */
public final class RunnableC4963q6 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ long f19315a;

    /* renamed from: b */
    public final /* synthetic */ C4904l7 f19316b;

    public RunnableC4963q6(C4904l7 l7Var, long j) {
        this.f19316b = l7Var;
        this.f19315a = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f19316b.f18755a.m4158t().f19219k.m4118b(this.f19315a);
        this.f19316b.f18755a.mo4174d().f19585m.m3908b("Session timeout duration set", Long.valueOf(this.f19315a));
    }
}
