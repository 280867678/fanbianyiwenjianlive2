package tencent.p465o7;

import java.util.Objects;

/* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@20.1.2 */
/* renamed from: tencent.o7.x1 */
/* loaded from: classes.dex */
public final class C4013x1 extends AbstractRunnableC3714d2 {

    /* renamed from: e */
    public final /* synthetic */ String f16134e;

    /* renamed from: f */
    public final /* synthetic */ String f16135f;

    /* renamed from: g */
    public final /* synthetic */ boolean f16136g;

    /* renamed from: h */
    public final /* synthetic */ BinderC3982v0 f16137h;

    /* renamed from: i */
    public final /* synthetic */ C3879o2 f16138i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4013x1(C3879o2 o2Var, String str, String str2, boolean z, BinderC3982v0 v0Var) {
        super(o2Var, true);
        this.f16138i = o2Var;
        this.f16134e = str;
        this.f16135f = str2;
        this.f16136g = z;
        this.f16137h = v0Var;
    }

    @Override // tencent.p465o7.AbstractRunnableC3714d2
    /* renamed from: a */
    public final void mo5550a() {
        AbstractC4040z0 z0Var = this.f16138i.f15977h;
        Objects.requireNonNull(z0Var, "null reference");
        z0Var.getUserProperties(this.f16134e, this.f16135f, this.f16136g, this.f16137h);
    }

    @Override // tencent.p465o7.AbstractRunnableC3714d2
    /* renamed from: b */
    public final void mo5584b() {
        this.f16137h.mo5653a(null);
    }
}
