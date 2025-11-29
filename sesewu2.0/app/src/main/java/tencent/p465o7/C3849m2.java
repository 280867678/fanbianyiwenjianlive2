package tencent.p465o7;

import android.app.Activity;
import java.util.Objects;
import tencent.p341k7.BinderC2848b;

/* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@20.1.2 */
/* renamed from: tencent.o7.m2 */
/* loaded from: classes.dex */
public final class C3849m2 extends AbstractRunnableC3714d2 {

    /* renamed from: e */
    public final /* synthetic */ Activity f15881e;

    /* renamed from: f */
    public final /* synthetic */ C3864n2 f15882f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3849m2(C3864n2 n2Var, Activity activity) {
        super(n2Var.f15946a, true);
        this.f15882f = n2Var;
        this.f15881e = activity;
    }

    @Override // tencent.p465o7.AbstractRunnableC3714d2
    /* renamed from: a */
    public final void mo5550a() {
        AbstractC4040z0 z0Var = this.f15882f.f15946a.f15977h;
        Objects.requireNonNull(z0Var, "null reference");
        z0Var.onActivityDestroyed(new BinderC2848b(this.f15881e), this.f15596b);
    }
}
