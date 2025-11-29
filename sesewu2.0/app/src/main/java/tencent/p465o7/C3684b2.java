package tencent.p465o7;

import java.util.Objects;

/* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@20.1.2 */
/* renamed from: tencent.o7.b2 */
/* loaded from: classes.dex */
public final class C3684b2 extends AbstractRunnableC3714d2 {

    /* renamed from: e */
    public final /* synthetic */ BinderC3729e2 f15521e;

    /* renamed from: f */
    public final /* synthetic */ C3879o2 f15522f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3684b2(C3879o2 o2Var, BinderC3729e2 e2Var) {
        super(o2Var, true);
        this.f15522f = o2Var;
        this.f15521e = e2Var;
    }

    @Override // tencent.p465o7.AbstractRunnableC3714d2
    /* renamed from: a */
    public final void mo5550a() {
        AbstractC4040z0 z0Var = this.f15522f.f15977h;
        Objects.requireNonNull(z0Var, "null reference");
        z0Var.registerOnMeasurementEventListener(this.f15521e);
    }
}
