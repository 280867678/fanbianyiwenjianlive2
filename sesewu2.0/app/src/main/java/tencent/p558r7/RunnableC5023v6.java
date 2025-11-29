package tencent.p558r7;

import android.os.Bundle;
import java.util.Objects;
import tencent.p681v6.C5817h0;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@20.1.2 */
/* renamed from: tencent.r7.v6 */
/* loaded from: classes.dex */
public final class RunnableC5023v6 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ Bundle f19484a;

    /* renamed from: b */
    public final /* synthetic */ C4904l7 f19485b;

    public RunnableC5023v6(C4904l7 l7Var, Bundle bundle) {
        this.f19485b = l7Var;
        this.f19484a = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C4904l7 l7Var = this.f19485b;
        Bundle bundle = this.f19484a;
        l7Var.mo4266h();
        l7Var.m4334i();
        Objects.requireNonNull(bundle, "null reference");
        String string = bundle.getString("name");
        C5817h0.m2436n(string);
        if (!l7Var.f18755a.m4171g()) {
            l7Var.f18755a.mo4174d().f19586n.m3909a("Conditional property not cleared since app measurement is disabled");
            return;
        }
        try {
            l7Var.f18755a.m4153y().m4352m(new C4788c(bundle.getString("app_id"), "", new C4895ka(string, 0L, null, ""), bundle.getLong("creation_timestamp"), bundle.getBoolean("active"), bundle.getString("trigger_event_name"), null, bundle.getLong("trigger_timeout"), null, bundle.getLong("time_to_live"), l7Var.f18755a.m4178A().m3986t0(bundle.getString("app_id"), bundle.getString("expired_event_name"), bundle.getBundle("expired_event_params"), "", bundle.getLong("creation_timestamp"), true, true)));
        } catch (IllegalArgumentException unused) {
        }
    }
}
