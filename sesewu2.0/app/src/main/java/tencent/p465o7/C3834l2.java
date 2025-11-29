package tencent.p465o7;

import android.app.Activity;
import java.util.Objects;
import tencent.p341k7.BinderC2848b;

/* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@20.1.2 */
/* renamed from: tencent.o7.l2 */
/* loaded from: classes.dex */
public final class C3834l2 extends AbstractRunnableC3714d2 {

    /* renamed from: e */
    public final /* synthetic */ Activity f15846e;

    /* renamed from: f */
    public final /* synthetic */ BinderC3982v0 f15847f;

    /* renamed from: g */
    public final /* synthetic */ C3864n2 f15848g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3834l2(C3864n2 n2Var, Activity activity, BinderC3982v0 v0Var) {
        super(n2Var.f15946a, true);
        this.f15848g = n2Var;
        this.f15846e = activity;
        this.f15847f = v0Var;
    }

    @Override // tencent.p465o7.AbstractRunnableC3714d2
    /* renamed from: a */
    public final void mo5550a() {
        AbstractC4040z0 z0Var = this.f15848g.f15946a.f15977h;
        Objects.requireNonNull(z0Var, "null reference");
        z0Var.onActivitySaveInstanceState(new BinderC2848b(this.f15846e), this.f15847f, this.f15596b);
    }
}
