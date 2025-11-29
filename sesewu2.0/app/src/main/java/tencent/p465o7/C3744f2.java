package tencent.p465o7;

import android.app.Activity;
import android.os.Bundle;
import java.util.Objects;
import tencent.p341k7.BinderC2848b;

/* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@20.1.2 */
/* renamed from: tencent.o7.f2 */
/* loaded from: classes.dex */
public final class C3744f2 extends AbstractRunnableC3714d2 {

    /* renamed from: e */
    public final /* synthetic */ Bundle f15645e;

    /* renamed from: f */
    public final /* synthetic */ Activity f15646f;

    /* renamed from: g */
    public final /* synthetic */ C3864n2 f15647g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3744f2(C3864n2 n2Var, Bundle bundle, Activity activity) {
        super(n2Var.f15946a, true);
        this.f15647g = n2Var;
        this.f15645e = bundle;
        this.f15646f = activity;
    }

    @Override // tencent.p465o7.AbstractRunnableC3714d2
    /* renamed from: a */
    public final void mo5550a() {
        Bundle bundle;
        if (this.f15645e != null) {
            bundle = new Bundle();
            if (this.f15645e.containsKey("com.google.app_measurement.screen_service")) {
                Object obj = this.f15645e.get("com.google.app_measurement.screen_service");
                if (obj instanceof Bundle) {
                    bundle.putBundle("com.google.app_measurement.screen_service", (Bundle) obj);
                }
            }
        } else {
            bundle = null;
        }
        AbstractC4040z0 z0Var = this.f15647g.f15946a.f15977h;
        Objects.requireNonNull(z0Var, "null reference");
        z0Var.onActivityCreated(new BinderC2848b(this.f15646f), bundle, this.f15596b);
    }
}
