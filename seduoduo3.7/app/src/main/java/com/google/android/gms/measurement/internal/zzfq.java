package com.google.android.gms.measurement.internal;

import android.content.ServiceConnection;
import android.net.Uri;
import android.os.Bundle;
import com.google.android.gms.common.stats.ConnectionTracker;
import com.google.android.gms.internal.measurement.zzd;
import com.google.android.gms.internal.measurement.zzmt;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzfq implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ zzd f21480a;

    /* renamed from: b */
    public final /* synthetic */ ServiceConnection f21481b;

    /* renamed from: c */
    public final /* synthetic */ zzfr f21482c;

    public zzfq(zzfr zzfrVar, zzd zzdVar, ServiceConnection serviceConnection) {
        this.f21482c = zzfrVar;
        this.f21480a = zzdVar;
        this.f21481b = serviceConnection;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        zzfr zzfrVar = this.f21482c;
        zzfo zzfoVar = zzfrVar.f21484b;
        str = zzfrVar.f21483a;
        zzd zzdVar = this.f21480a;
        ServiceConnection serviceConnection = this.f21481b;
        Bundle a = zzfoVar.m22456a(str, zzdVar);
        zzfoVar.f21474a.mo22087g().mo22342c();
        if (a != null) {
            long j = a.getLong("install_begin_timestamp_seconds", 0L) * 1000;
            if (j == 0) {
                zzfoVar.f21474a.mo22086h().m22573v().m22567a("Service response is missing Install Referrer install timestamp");
            } else {
                String string = a.getString("install_referrer");
                if (string == null || string.isEmpty()) {
                    zzfoVar.f21474a.mo22086h().m22576s().m22567a("No referrer defined in Install Referrer response");
                } else {
                    zzfoVar.f21474a.mo22086h().m22590A().m22566a("InstallReferrer API result", string);
                    zzkx u = zzfoVar.f21474a.m22373u();
                    String valueOf = String.valueOf(string);
                    Bundle a2 = u.m22024a(Uri.parse(valueOf.length() != 0 ? "?".concat(valueOf) : new String("?")));
                    if (a2 == null) {
                        zzfoVar.f21474a.mo22086h().m22576s().m22567a("No campaign params defined in Install Referrer result");
                    } else {
                        String string2 = a2.getString("medium");
                        if (string2 != null && !"(not set)".equalsIgnoreCase(string2) && !"organic".equalsIgnoreCase(string2)) {
                            long j2 = a.getLong("referrer_click_timestamp_seconds", 0L) * 1000;
                            if (j2 == 0) {
                                zzfoVar.f21474a.mo22086h().m22576s().m22567a("Install Referrer is missing click timestamp for ad campaign");
                            } else {
                                a2.putLong("click_timestamp", j2);
                            }
                        }
                        if (j == zzfoVar.f21474a.m22379o().f21439l.m22460a()) {
                            zzfoVar.f21474a.mo22086h().m22590A().m22567a("Install Referrer campaign has already been logged");
                        } else if (!zzmt.m22973a() || !zzfoVar.f21474a.m22391b().m21929a(zzat.f21212wa) || zzfoVar.f21474a.m22387c()) {
                            zzfoVar.f21474a.m22379o().f21439l.m22459a(j);
                            zzfoVar.f21474a.mo22086h().m22590A().m22566a("Logging Install Referrer campaign from sdk with ", "referrer API");
                            a2.putString("_cis", "referrer API");
                            zzfoVar.f21474a.m22374t().m22294a("auto", "_cmp", a2);
                        }
                    }
                }
            }
        }
        if (serviceConnection != null) {
            ConnectionTracker.m24775a().m24773a(zzfoVar.f21474a.mo22088f(), serviceConnection);
        }
    }
}
