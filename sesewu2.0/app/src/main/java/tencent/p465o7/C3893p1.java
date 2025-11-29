package tencent.p465o7;

import java.util.Objects;

/* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@20.1.2 */
/* renamed from: tencent.o7.p1 */
/* loaded from: classes.dex */
public final class C3893p1 extends AbstractRunnableC3714d2 {

    /* renamed from: e */
    public final /* synthetic */ String f16001e;

    /* renamed from: f */
    public final /* synthetic */ C3879o2 f16002f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3893p1(C3879o2 o2Var, String str) {
        super(o2Var, true);
        this.f16002f = o2Var;
        this.f16001e = str;
    }

    @Override // tencent.p465o7.AbstractRunnableC3714d2
    /* renamed from: a */
    public final void mo5550a() {
        AbstractC4040z0 z0Var = this.f16002f.f15977h;
        Objects.requireNonNull(z0Var, "null reference");
        z0Var.beginAdUnitExposure(this.f16001e, this.f15596b);
    }
}
