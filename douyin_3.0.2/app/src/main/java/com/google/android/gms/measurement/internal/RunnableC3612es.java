package com.google.android.gms.measurement.internal;

import android.content.ServiceConnection;
import android.net.Uri;
import android.os.Bundle;
import com.google.android.gms.common.stats.C2933a;
import com.google.android.gms.internal.measurement.AbstractC3128ca;
import com.google.firebase.analytics.FirebaseAnalytics;
import kotlinx.coroutines.Debug;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.es */
/* loaded from: classes.dex */
final class RunnableC3612es implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ AbstractC3128ca f20877a;

    /* renamed from: b */
    private final /* synthetic */ ServiceConnection f20878b;

    /* renamed from: c */
    private final /* synthetic */ ServiceConnectionC3609ep f20879c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC3612es(ServiceConnectionC3609ep epVar, AbstractC3128ca caVar, ServiceConnection serviceConnection) {
        this.f20879c = epVar;
        this.f20877a = caVar;
        this.f20878b = serviceConnection;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        C3610eq eqVar = this.f20879c.f20873a;
        str = this.f20879c.f20874b;
        AbstractC3128ca caVar = this.f20877a;
        ServiceConnection serviceConnection = this.f20878b;
        Bundle a = eqVar.m16385a(str, caVar);
        eqVar.f20875a.mo15689E_().mo15665j();
        if (a != null) {
            long j = a.getLong("install_begin_timestamp_seconds", 0L) * 1000;
            if (j == 0) {
                eqVar.f20875a.mo15690D_().m16450J_().m16429a("Service response is missing Install Referrer install timestamp");
            } else {
                String string = a.getString("install_referrer");
                if (string == null || string.isEmpty()) {
                    eqVar.f20875a.mo15690D_().m16450J_().m16429a("No referrer defined in install referrer response");
                } else {
                    eqVar.f20875a.mo15690D_().m16431x().m16428a("InstallReferrer API result", string);
                    C3748js i = eqVar.f20875a.m16320i();
                    String valueOf = String.valueOf(string);
                    Bundle a2 = i.m15916a(Uri.parse(valueOf.length() != 0 ? "?".concat(valueOf) : new String("?")));
                    if (a2 == null) {
                        eqVar.f20875a.mo15690D_().m16450J_().m16429a("No campaign params defined in install referrer result");
                    } else {
                        String string2 = a2.getString(FirebaseAnalytics.C4012b.f22898L);
                        if (string2 != null && !"(not set)".equalsIgnoreCase(string2) && !"organic".equalsIgnoreCase(string2)) {
                            long j2 = a.getLong("referrer_click_timestamp_seconds", 0L) * 1000;
                            if (j2 == 0) {
                                eqVar.f20875a.mo15690D_().m16450J_().m16429a("Install Referrer is missing click timestamp for ad campaign");
                            } else {
                                a2.putLong("click_timestamp", j2);
                            }
                        }
                        if (j == eqVar.f20875a.m16326c().f20836i.m16398a()) {
                            eqVar.f20875a.mo15693A_();
                            eqVar.f20875a.mo15690D_().m16431x().m16429a("Campaign has already been logged");
                        } else {
                            eqVar.f20875a.m16326c().f20836i.m16397a(j);
                            eqVar.f20875a.mo15693A_();
                            eqVar.f20875a.mo15690D_().m16431x().m16428a("Logging Install Referrer campaign from sdk with ", "referrer API");
                            a2.putString("_cis", "referrer API");
                            eqVar.f20875a.m16321h().m16178a(Debug.f31904c, "_cmp", a2);
                        }
                    }
                }
            }
        }
        if (serviceConnection != null) {
            C2933a.m18536a().m18534a(eqVar.f20875a.mo15686H_(), serviceConnection);
        }
    }
}
