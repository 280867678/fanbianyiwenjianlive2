package tencent.p465o7;

import java.util.Objects;
import tencent.p341k7.BinderC2848b;

/* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@20.1.2 */
/* renamed from: tencent.o7.y1 */
/* loaded from: classes.dex */
public final class C4027y1 extends AbstractRunnableC3714d2 {

    /* renamed from: e */
    public final /* synthetic */ String f16146e;

    /* renamed from: f */
    public final /* synthetic */ Object f16147f;

    /* renamed from: g */
    public final /* synthetic */ C3879o2 f16148g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4027y1(C3879o2 o2Var, String str, Object obj) {
        super(o2Var, false);
        this.f16148g = o2Var;
        this.f16146e = str;
        this.f16147f = obj;
    }

    @Override // tencent.p465o7.AbstractRunnableC3714d2
    /* renamed from: a */
    public final void mo5550a() {
        AbstractC4040z0 z0Var = this.f16148g.f15977h;
        Objects.requireNonNull(z0Var, "null reference");
        z0Var.logHealthData(5, this.f16146e, new BinderC2848b(this.f16147f), new BinderC2848b(null), new BinderC2848b(null));
    }
}
