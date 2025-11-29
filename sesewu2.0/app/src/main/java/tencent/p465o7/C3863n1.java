package tencent.p465o7;

import android.app.Activity;
import java.util.Objects;
import tencent.p341k7.BinderC2848b;

/* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@20.1.2 */
/* renamed from: tencent.o7.n1 */
/* loaded from: classes.dex */
public final class C3863n1 extends AbstractRunnableC3714d2 {

    /* renamed from: e */
    public final /* synthetic */ Activity f15942e;

    /* renamed from: f */
    public final /* synthetic */ String f15943f;

    /* renamed from: g */
    public final /* synthetic */ String f15944g;

    /* renamed from: h */
    public final /* synthetic */ C3879o2 f15945h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3863n1(C3879o2 o2Var, Activity activity, String str, String str2) {
        super(o2Var, true);
        this.f15945h = o2Var;
        this.f15942e = activity;
        this.f15943f = str;
        this.f15944g = str2;
    }

    @Override // tencent.p465o7.AbstractRunnableC3714d2
    /* renamed from: a */
    public final void mo5550a() {
        AbstractC4040z0 z0Var = this.f15945h.f15977h;
        Objects.requireNonNull(z0Var, "null reference");
        z0Var.setCurrentScreen(new BinderC2848b(this.f15942e), this.f15943f, this.f15944g, this.f15595a);
    }
}
