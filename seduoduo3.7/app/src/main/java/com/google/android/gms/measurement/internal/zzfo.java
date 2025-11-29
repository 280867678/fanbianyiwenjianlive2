package com.google.android.gms.measurement.internal;

import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.stats.ConnectionTracker;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.common.wrappers.PackageManagerWrapper;
import com.google.android.gms.common.wrappers.Wrappers;
import com.google.android.gms.internal.measurement.zzd;
import java.util.List;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzfo {

    /* renamed from: a */
    public final zzgb f21474a;

    public zzfo(zzgb zzgbVar) {
        this.f21474a = zzgbVar;
    }

    @WorkerThread
    /* renamed from: a */
    public final void m22457a(String str) {
        if (str == null || str.isEmpty()) {
            this.f21474a.mo22086h().m22572w().m22567a("Install Referrer Reporter was called with invalid app package name");
            return;
        }
        this.f21474a.mo22087g().mo22342c();
        if (!m22458a()) {
            this.f21474a.mo22086h().m22570y().m22567a("Install Referrer Reporter is not available");
            return;
        }
        zzfr zzfrVar = new zzfr(this, str);
        this.f21474a.mo22087g().mo22342c();
        Intent intent = new Intent("com.google.android.finsky.BIND_GET_INSTALL_REFERRER_SERVICE");
        intent.setComponent(new ComponentName("com.android.vending", "com.google.android.finsky.externalreferrer.GetInstallReferrerService"));
        PackageManager packageManager = this.f21474a.mo22088f().getPackageManager();
        if (packageManager == null) {
            this.f21474a.mo22086h().m22572w().m22567a("Failed to obtain Package Manager to verify binding conditions for Install Referrer");
            return;
        }
        List<ResolveInfo> queryIntentServices = packageManager.queryIntentServices(intent, 0);
        if (queryIntentServices == null || queryIntentServices.isEmpty()) {
            this.f21474a.mo22086h().m22570y().m22567a("Play Service for fetching Install Referrer is unavailable on device");
            return;
        }
        ResolveInfo resolveInfo = queryIntentServices.get(0);
        ServiceInfo serviceInfo = resolveInfo.serviceInfo;
        if (serviceInfo != null) {
            String str2 = serviceInfo.packageName;
            if (resolveInfo.serviceInfo.name == null || !"com.android.vending".equals(str2) || !m22458a()) {
                this.f21474a.mo22086h().m22573v().m22567a("Play Store version 8.3.73 or higher required for Install Referrer");
                return;
            }
            try {
                this.f21474a.mo22086h().m22590A().m22566a("Install Referrer Service is", ConnectionTracker.m24775a().m24774a(this.f21474a.mo22088f(), new Intent(intent), zzfrVar, 1) ? "available" : "not available");
            } catch (Exception e) {
                this.f21474a.mo22086h().m22576s().m22566a("Exception occurred while binding to Install Referrer Service", e.getMessage());
            }
        }
    }

    @VisibleForTesting
    /* renamed from: a */
    public final boolean m22458a() {
        try {
            PackageManagerWrapper a = Wrappers.m24714a(this.f21474a.mo22088f());
            if (a != null) {
                return a.m24715b("com.android.vending", 128).versionCode >= 80837300;
            }
            this.f21474a.mo22086h().m22590A().m22567a("Failed to get PackageManager for Install Referrer Play Store compatibility check");
            return false;
        } catch (Exception e) {
            this.f21474a.mo22086h().m22590A().m22566a("Failed to retrieve Play Store version for Install Referrer", e);
            return false;
        }
    }

    @Nullable
    @VisibleForTesting
    @WorkerThread
    /* renamed from: a */
    public final Bundle m22456a(String str, zzd zzdVar) {
        this.f21474a.mo22087g().mo22342c();
        if (zzdVar == null) {
            this.f21474a.mo22086h().m22573v().m22567a("Attempting to use Install Referrer Service while it is not initialized");
            return null;
        }
        Bundle bundle = new Bundle();
        bundle.putString("package_name", str);
        try {
            Bundle a = zzdVar.mo23843a(bundle);
            if (a != null) {
                return a;
            }
            this.f21474a.mo22086h().m22576s().m22567a("Install Referrer Service returned a null response");
            return null;
        } catch (Exception e) {
            this.f21474a.mo22086h().m22576s().m22566a("Exception occurred while retrieving the Install Referrer", e.getMessage());
            return null;
        }
    }
}
