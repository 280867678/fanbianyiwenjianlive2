package tencent.p465o7;

import android.os.Bundle;
import java.util.Objects;

/* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@20.1.2 */
/* renamed from: tencent.o7.l1 */
/* loaded from: classes.dex */
public final class C3833l1 extends AbstractRunnableC3714d2 {

    /* renamed from: e */
    public final /* synthetic */ String f15842e;

    /* renamed from: f */
    public final /* synthetic */ String f15843f;

    /* renamed from: g */
    public final /* synthetic */ Bundle f15844g;

    /* renamed from: h */
    public final /* synthetic */ C3879o2 f15845h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3833l1(C3879o2 o2Var, String str, String str2, Bundle bundle) {
        super(o2Var, true);
        this.f15845h = o2Var;
        this.f15842e = str;
        this.f15843f = str2;
        this.f15844g = bundle;
    }

    @Override // tencent.p465o7.AbstractRunnableC3714d2
    /* renamed from: a */
    public final void mo5550a() {
        AbstractC4040z0 z0Var = this.f15845h.f15977h;
        Objects.requireNonNull(z0Var, "null reference");
        z0Var.clearConditionalUserProperty(this.f15842e, this.f15843f, this.f15844g);
    }
}
