package tencent.p558r7;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@20.1.2 */
/* renamed from: tencent.r7.x7 */
/* loaded from: classes.dex */
public final class RunnableC5048x7 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ C4988s7 f19536a;

    /* renamed from: b */
    public final /* synthetic */ long f19537b;

    /* renamed from: c */
    public final /* synthetic */ C4772a8 f19538c;

    public RunnableC5048x7(C4772a8 a8Var, C4988s7 s7Var, long j) {
        this.f19538c = a8Var;
        this.f19536a = s7Var;
        this.f19537b = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f19538c.m4359n(this.f19536a, false, this.f19537b);
        C4772a8 a8Var = this.f19538c;
        a8Var.f18660e = null;
        C4773a9 y = a8Var.f18755a.m4153y();
        y.mo4266h();
        y.m4334i();
        y.m4345t(new RunnableC4857h8(y, null));
    }
}
