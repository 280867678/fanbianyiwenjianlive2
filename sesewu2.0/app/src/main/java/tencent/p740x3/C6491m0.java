package tencent.p740x3;

/* renamed from: tencent.x3.m0 */
/* loaded from: classes.dex */
public final class C6491m0 extends AbstractRunnableC6484l2 {

    /* renamed from: a */
    public final /* synthetic */ EnumC6524o0 f24404a;

    /* renamed from: b */
    public final /* synthetic */ boolean f24405b;

    /* renamed from: c */
    public final /* synthetic */ C6456j0 f24406c;

    public C6491m0(C6456j0 j0Var, EnumC6524o0 o0Var, boolean z) {
        this.f24406c = j0Var;
        this.f24404a = o0Var;
        this.f24405b = z;
    }

    @Override // tencent.p740x3.AbstractRunnableC6484l2
    /* renamed from: a */
    public final void mo1479a() {
        this.f24404a.name();
        C6456j0.m1586k(this.f24406c, this.f24404a, EnumC6504n0.SESSION_END, this.f24405b);
    }
}
