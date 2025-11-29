package tencent.p465o7;

import java.util.Objects;

/* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@20.1.2 */
/* renamed from: tencent.o7.m1 */
/* loaded from: classes.dex */
public final class C3848m1 extends AbstractRunnableC3714d2 {

    /* renamed from: e */
    public final /* synthetic */ String f15877e;

    /* renamed from: f */
    public final /* synthetic */ String f15878f;

    /* renamed from: g */
    public final /* synthetic */ BinderC3982v0 f15879g;

    /* renamed from: h */
    public final /* synthetic */ C3879o2 f15880h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3848m1(C3879o2 o2Var, String str, String str2, BinderC3982v0 v0Var) {
        super(o2Var, true);
        this.f15880h = o2Var;
        this.f15877e = str;
        this.f15878f = str2;
        this.f15879g = v0Var;
    }

    @Override // tencent.p465o7.AbstractRunnableC3714d2
    /* renamed from: a */
    public final void mo5550a() {
        AbstractC4040z0 z0Var = this.f15880h.f15977h;
        Objects.requireNonNull(z0Var, "null reference");
        z0Var.getConditionalUserProperties(this.f15877e, this.f15878f, this.f15879g);
    }

    @Override // tencent.p465o7.AbstractRunnableC3714d2
    /* renamed from: b */
    public final void mo5584b() {
        this.f15879g.mo5653a(null);
    }
}
