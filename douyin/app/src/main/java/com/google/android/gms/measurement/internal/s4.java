package com.google.android.gms.measurement.internal;

import android.content.ServiceConnection;
import android.net.Uri;
import android.os.Bundle;
import com.google.android.gms.common.stats.a;
import com.google.android.gms.internal.measurement.a2;
import com.google.firebase.analytics.FirebaseAnalytics;
import kotlinx.coroutines.s0;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* loaded from: classes.dex */
final class s4 implements Runnable {
    private final /* synthetic */ a2 o0;
    private final /* synthetic */ ServiceConnection p0;
    private final /* synthetic */ p4 q0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public s4(p4 p4Var, a2 a2Var, ServiceConnection serviceConnection) {
        this.q0 = p4Var;
        this.o0 = a2Var;
        this.p0 = serviceConnection;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        p4 p4Var = this.q0;
        q4 q4Var = p4Var.p0;
        str = p4Var.o0;
        a2 a2Var = this.o0;
        ServiceConnection serviceConnection = this.p0;
        Bundle a2 = q4Var.a(str, a2Var);
        q4Var.f6614a.a().g();
        if (a2 != null) {
            long j = a2.getLong("install_begin_timestamp_seconds", 0L) * 1000;
            if (j == 0) {
                q4Var.f6614a.b().u().a("Service response is missing Install Referrer install timestamp");
            } else {
                String string = a2.getString("install_referrer");
                if (string == null || string.isEmpty()) {
                    q4Var.f6614a.b().u().a("No referrer defined in install referrer response");
                } else {
                    q4Var.f6614a.b().C().a("InstallReferrer API result", string);
                    s9 v = q4Var.f6614a.v();
                    String valueOf = String.valueOf(string);
                    Bundle a3 = v.a(Uri.parse(valueOf.length() != 0 ? "?".concat(valueOf) : new String("?")));
                    if (a3 == null) {
                        q4Var.f6614a.b().u().a("No campaign params defined in install referrer result");
                    } else {
                        String string2 = a3.getString(FirebaseAnalytics.b.L);
                        if (string2 != null && !"(not set)".equalsIgnoreCase(string2) && !"organic".equalsIgnoreCase(string2)) {
                            long j2 = a2.getLong("referrer_click_timestamp_seconds", 0L) * 1000;
                            if (j2 == 0) {
                                q4Var.f6614a.b().u().a("Install Referrer is missing click timestamp for ad campaign");
                            } else {
                                a3.putLong("click_timestamp", j2);
                            }
                        }
                        if (j == q4Var.f6614a.o().k.a()) {
                            q4Var.f6614a.q();
                            q4Var.f6614a.b().C().a("Campaign has already been logged");
                        } else {
                            q4Var.f6614a.o().k.a(j);
                            q4Var.f6614a.q();
                            q4Var.f6614a.b().C().a("Logging Install Referrer campaign from sdk with ", "referrer API");
                            a3.putString("_cis", "referrer API");
                            q4Var.f6614a.u().a(s0.f10237c, "_cmp", a3);
                        }
                    }
                }
            }
        }
        if (serviceConnection != null) {
            a.a().a(q4Var.f6614a.f(), serviceConnection);
        }
    }
}
