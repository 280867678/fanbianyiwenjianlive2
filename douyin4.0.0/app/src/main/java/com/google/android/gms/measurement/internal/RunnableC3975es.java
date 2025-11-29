package com.google.android.gms.measurement.internal;

import android.content.ServiceConnection;
import android.net.Uri;
import android.os.Bundle;
import com.google.android.gms.common.stats.C3296a;
import com.google.android.gms.internal.measurement.AbstractC3491ca;
import com.google.firebase.analytics.FirebaseAnalytics;
import kotlinx.coroutines.C7025as;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.es */
/* loaded from: classes.dex */
final class RunnableC3975es implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ AbstractC3491ca f22903a;

    /* renamed from: b */
    private final /* synthetic */ ServiceConnection f22904b;

    /* renamed from: c */
    private final /* synthetic */ ServiceConnectionC3972ep f22905c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC3975es(ServiceConnectionC3972ep epVar, AbstractC3491ca caVar, ServiceConnection serviceConnection) {
        this.f22905c = epVar;
        this.f22903a = caVar;
        this.f22904b = serviceConnection;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        C3973eq eqVar = this.f22905c.f22899a;
        str = this.f22905c.f22900b;
        AbstractC3491ca caVar = this.f22903a;
        ServiceConnection serviceConnection = this.f22904b;
        Bundle a = eqVar.m18970a(str, caVar);
        eqVar.f22901a.mo18275D_().mo18251j();
        if (a != null) {
            long j = a.getLong("install_begin_timestamp_seconds", 0L) * 1000;
            if (j == 0) {
                eqVar.f22901a.mo18276C_().m19035I_().m19014a("Service response is missing Install Referrer install timestamp");
            } else {
                String string = a.getString("install_referrer");
                if (string == null || string.isEmpty()) {
                    eqVar.f22901a.mo18276C_().m19035I_().m19014a("No referrer defined in install referrer response");
                } else {
                    eqVar.f22901a.mo18276C_().m19016x().m19013a("InstallReferrer API result", string);
                    C4111js i = eqVar.f22901a.m18905i();
                    String valueOf = String.valueOf(string);
                    Bundle a2 = i.m18501a(Uri.parse(valueOf.length() != 0 ? "?".concat(valueOf) : new String("?")));
                    if (a2 == null) {
                        eqVar.f22901a.mo18276C_().m19035I_().m19014a("No campaign params defined in install referrer result");
                    } else {
                        String string2 = a2.getString(FirebaseAnalytics.C4375b.f24924L);
                        if (string2 != null && !"(not set)".equalsIgnoreCase(string2) && !"organic".equalsIgnoreCase(string2)) {
                            long j2 = a.getLong("referrer_click_timestamp_seconds", 0L) * 1000;
                            if (j2 == 0) {
                                eqVar.f22901a.mo18276C_().m19035I_().m19014a("Install Referrer is missing click timestamp for ad campaign");
                            } else {
                                a2.putLong("click_timestamp", j2);
                            }
                        }
                        if (j == eqVar.f22901a.m18911c().f22862i.m18983a()) {
                            eqVar.f22901a.mo18247z_();
                            eqVar.f22901a.mo18276C_().m19016x().m19014a("Campaign has already been logged");
                        } else {
                            eqVar.f22901a.m18911c().f22862i.m18982a(j);
                            eqVar.f22901a.mo18247z_();
                            eqVar.f22901a.mo18276C_().m19016x().m19013a("Logging Install Referrer campaign from sdk with ", "referrer API");
                            a2.putString("_cis", "referrer API");
                            eqVar.f22901a.m18906h().m18763a(C7025as.f35422c, "_cmp", a2);
                        }
                    }
                }
            }
        }
        if (serviceConnection != null) {
            C3296a.m21121a().m21119a(eqVar.f22901a.mo18272G_(), serviceConnection);
        }
    }
}
