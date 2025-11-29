package tencent.p558r7;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@20.1.2 */
/* renamed from: tencent.r7.j8 */
/* loaded from: classes.dex */
public final class C4881j8 extends AbstractC4932o {

    /* renamed from: e */
    public final /* synthetic */ C4773a9 f19003e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4881j8(C4773a9 a9Var, AbstractC4819e6 e6Var) {
        super(e6Var);
        this.f19003e = a9Var;
    }

    @Override // tencent.p558r7.AbstractC4932o
    /* renamed from: b */
    public final void mo3942b() {
        C4773a9 a9Var = this.f19003e;
        a9Var.mo4266h();
        if (a9Var.m4351n()) {
            a9Var.f18755a.mo4174d().f19586n.m3909a("Inactivity, disconnecting from the service");
            a9Var.m4340y();
        }
    }
}
