package tencent.p465o7;

import java.util.Objects;

/* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@20.1.2 */
/* renamed from: tencent.o7.a2 */
/* loaded from: classes.dex */
public final class C3669a2 extends AbstractRunnableC3714d2 {

    /* renamed from: e */
    public final /* synthetic */ String f15509e;

    /* renamed from: f */
    public final /* synthetic */ BinderC3982v0 f15510f;

    /* renamed from: g */
    public final /* synthetic */ C3879o2 f15511g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3669a2(C3879o2 o2Var, String str, BinderC3982v0 v0Var) {
        super(o2Var, true);
        this.f15511g = o2Var;
        this.f15509e = str;
        this.f15510f = v0Var;
    }

    @Override // tencent.p465o7.AbstractRunnableC3714d2
    /* renamed from: a */
    public final void mo5550a() {
        AbstractC4040z0 z0Var = this.f15511g.f15977h;
        Objects.requireNonNull(z0Var, "null reference");
        z0Var.getMaxUserProperties(this.f15509e, this.f15510f);
    }

    @Override // tencent.p465o7.AbstractRunnableC3714d2
    /* renamed from: b */
    public final void mo5584b() {
        this.f15510f.mo5653a(null);
    }
}
