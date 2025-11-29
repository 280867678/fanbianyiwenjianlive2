package tencent.p465o7;

import android.os.Bundle;
import java.util.Objects;

/* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@20.1.2 */
/* renamed from: tencent.o7.k1 */
/* loaded from: classes.dex */
public final class C3818k1 extends AbstractRunnableC3714d2 {

    /* renamed from: e */
    public final /* synthetic */ Bundle f15743e;

    /* renamed from: f */
    public final /* synthetic */ C3879o2 f15744f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3818k1(C3879o2 o2Var, Bundle bundle) {
        super(o2Var, true);
        this.f15744f = o2Var;
        this.f15743e = bundle;
    }

    @Override // tencent.p465o7.AbstractRunnableC3714d2
    /* renamed from: a */
    public final void mo5550a() {
        AbstractC4040z0 z0Var = this.f15744f.f15977h;
        Objects.requireNonNull(z0Var, "null reference");
        z0Var.setConditionalUserProperty(this.f15743e, this.f15595a);
    }
}
