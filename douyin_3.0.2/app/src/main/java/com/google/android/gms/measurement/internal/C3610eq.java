package com.google.android.gms.measurement.internal;

import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.p190e.C2774b;
import com.google.android.gms.common.p190e.C2775c;
import com.google.android.gms.common.stats.C2933a;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.measurement.AbstractC3128ca;
import java.util.List;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.eq */
/* loaded from: classes.dex */
public final class C3610eq {

    /* renamed from: a */
    final C3622fb f20875a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3610eq(C3622fb fbVar) {
        this.f20875a = fbVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @WorkerThread
    /* renamed from: a */
    public final void m16386a(String str) {
        if (str == null || str.isEmpty()) {
            this.f20875a.mo15690D_().m16433v().m16429a("Install Referrer Reporter was called with invalid app package name");
            return;
        }
        this.f20875a.mo15689E_().mo15665j();
        if (!m16387a()) {
            this.f20875a.mo15690D_().m16433v().m16429a("Install Referrer Reporter is not available");
            return;
        }
        this.f20875a.mo15690D_().m16433v().m16429a("Install Referrer Reporter is initializing");
        ServiceConnectionC3609ep epVar = new ServiceConnectionC3609ep(this, str);
        this.f20875a.mo15689E_().mo15665j();
        Intent intent = new Intent("com.google.android.finsky.BIND_GET_INSTALL_REFERRER_SERVICE");
        intent.setComponent(new ComponentName("com.android.vending", "com.google.android.finsky.externalreferrer.GetInstallReferrerService"));
        PackageManager packageManager = this.f20875a.mo15686H_().getPackageManager();
        if (packageManager == null) {
            this.f20875a.mo15690D_().m16436e().m16429a("Failed to obtain Package Manager to verify binding conditions");
            return;
        }
        List<ResolveInfo> queryIntentServices = packageManager.queryIntentServices(intent, 0);
        if (queryIntentServices == null || queryIntentServices.isEmpty()) {
            this.f20875a.mo15690D_().m16433v().m16429a("Play Service for fetching Install Referrer is unavailable on device");
            return;
        }
        ResolveInfo resolveInfo = queryIntentServices.get(0);
        if (resolveInfo.serviceInfo != null) {
            String str2 = resolveInfo.serviceInfo.packageName;
            if (resolveInfo.serviceInfo.name == null || !"com.android.vending".equals(str2) || !m16387a()) {
                this.f20875a.mo15690D_().m16433v().m16429a("Play Store missing or incompatible. Version 8.3.73 or later required");
                return;
            }
            try {
                this.f20875a.mo15690D_().m16433v().m16428a("Install Referrer Service is", C2933a.m18536a().m18535a(this.f20875a.mo15686H_(), new Intent(intent), epVar, 1) ? "available" : "not available");
            } catch (Exception e) {
                this.f20875a.mo15690D_().m16450J_().m16428a("Exception occurred while binding to Install Referrer Service", e.getMessage());
            }
        }
    }

    @VisibleForTesting
    /* renamed from: a */
    private final boolean m16387a() {
        try {
            C2774b a = C2775c.m19172a(this.f20875a.mo15686H_());
            if (a != null) {
                return a.m19173b("com.android.vending", 128).versionCode >= 80837300;
            }
            this.f20875a.mo15690D_().m16433v().m16429a("Failed to retrieve Package Manager to check Play Store compatibility");
            return false;
        } catch (Exception e) {
            this.f20875a.mo15690D_().m16433v().m16428a("Failed to retrieve Play Store version", e);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Nullable
    @VisibleForTesting
    @WorkerThread
    /* renamed from: a */
    public final Bundle m16385a(String str, AbstractC3128ca caVar) {
        this.f20875a.mo15689E_().mo15665j();
        if (caVar == null) {
            this.f20875a.mo15690D_().m16436e().m16429a("Attempting to use Install Referrer Service while it is not initialized");
            return null;
        }
        Bundle bundle = new Bundle();
        bundle.putString("package_name", str);
        try {
            Bundle a = caVar.mo18003a(bundle);
            if (a != null) {
                return a;
            }
            this.f20875a.mo15690D_().m16450J_().m16429a("Install Referrer Service returned a null response");
            return null;
        } catch (Exception e) {
            this.f20875a.mo15690D_().m16450J_().m16428a("Exception occurred while retrieving the Install Referrer", e.getMessage());
            return null;
        }
    }
}
