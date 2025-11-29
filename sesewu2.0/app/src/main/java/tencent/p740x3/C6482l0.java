package tencent.p740x3;

/* renamed from: tencent.x3.l0 */
/* loaded from: classes.dex */
public final class C6482l0 extends AbstractRunnableC6484l2 {

    /* renamed from: a */
    public final /* synthetic */ EnumC6524o0 f24383a;

    /* renamed from: b */
    public final /* synthetic */ boolean f24384b;

    /* renamed from: c */
    public final /* synthetic */ C6456j0 f24385c;

    public C6482l0(C6456j0 j0Var, EnumC6524o0 o0Var, boolean z) {
        this.f24385c = j0Var;
        this.f24383a = o0Var;
        this.f24384b = z;
    }

    @Override // tencent.p740x3.AbstractRunnableC6484l2
    /* renamed from: a */
    public final void mo1479a() {
        this.f24383a.name();
        C6456j0.m1586k(this.f24385c, this.f24383a, EnumC6504n0.SESSION_START, this.f24384b);
    }
}
