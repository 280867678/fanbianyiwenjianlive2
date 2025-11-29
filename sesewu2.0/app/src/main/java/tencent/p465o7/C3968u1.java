package tencent.p465o7;

import java.util.Objects;

/* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@20.1.2 */
/* renamed from: tencent.o7.u1 */
/* loaded from: classes.dex */
public final class C3968u1 extends AbstractRunnableC3714d2 {

    /* renamed from: e */
    public final /* synthetic */ BinderC3982v0 f16097e;

    /* renamed from: f */
    public final /* synthetic */ C3879o2 f16098f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3968u1(C3879o2 o2Var, BinderC3982v0 v0Var) {
        super(o2Var, true);
        this.f16098f = o2Var;
        this.f16097e = v0Var;
    }

    @Override // tencent.p465o7.AbstractRunnableC3714d2
    /* renamed from: a */
    public final void mo5550a() {
        AbstractC4040z0 z0Var = this.f16098f.f15977h;
        Objects.requireNonNull(z0Var, "null reference");
        z0Var.generateEventId(this.f16097e);
    }

    @Override // tencent.p465o7.AbstractRunnableC3714d2
    /* renamed from: b */
    public final void mo5584b() {
        this.f16097e.mo5653a(null);
    }
}
