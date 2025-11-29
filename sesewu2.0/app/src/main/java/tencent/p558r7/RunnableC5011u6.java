package tencent.p558r7;

import android.os.Bundle;
import java.util.Objects;
import tencent.p681v6.C5817h0;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@20.1.2 */
/* renamed from: tencent.r7.u6 */
/* loaded from: classes.dex */
public final class RunnableC5011u6 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ Bundle f19461a;

    /* renamed from: b */
    public final /* synthetic */ C4904l7 f19462b;

    public RunnableC5011u6(C4904l7 l7Var, Bundle bundle) {
        this.f19462b = l7Var;
        this.f19461a = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C4904l7 l7Var = this.f19462b;
        Bundle bundle = this.f19461a;
        l7Var.mo4266h();
        l7Var.m4334i();
        Objects.requireNonNull(bundle, "null reference");
        String string = bundle.getString("name");
        String string2 = bundle.getString("origin");
        C5817h0.m2436n(string);
        C5817h0.m2436n(string2);
        Objects.requireNonNull(bundle.get("value"), "null reference");
        if (!l7Var.f18755a.m4171g()) {
            l7Var.f18755a.mo4174d().f19586n.m3909a("Conditional property not set since app measurement is disabled");
            return;
        }
        C4895ka kaVar = new C4895ka(string, bundle.getLong("triggered_timestamp"), bundle.get("value"), string2);
        try {
            C5016v t0 = l7Var.f18755a.m4178A().m3986t0(bundle.getString("app_id"), bundle.getString("triggered_event_name"), bundle.getBundle("triggered_event_params"), string2, 0L, true, true);
            l7Var.f18755a.m4153y().m4352m(new C4788c(bundle.getString("app_id"), string2, kaVar, bundle.getLong("creation_timestamp"), false, bundle.getString("trigger_event_name"), l7Var.f18755a.m4178A().m3986t0(bundle.getString("app_id"), bundle.getString("timed_out_event_name"), bundle.getBundle("timed_out_event_params"), string2, 0L, true, true), bundle.getLong("trigger_timeout"), t0, bundle.getLong("time_to_live"), l7Var.f18755a.m4178A().m3986t0(bundle.getString("app_id"), bundle.getString("expired_event_name"), bundle.getBundle("expired_event_params"), string2, 0L, true, true)));
        } catch (IllegalArgumentException unused) {
        }
    }
}
