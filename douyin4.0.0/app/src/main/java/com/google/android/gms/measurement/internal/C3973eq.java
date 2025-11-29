package com.google.android.gms.measurement.internal;

import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.p210e.C3137b;
import com.google.android.gms.common.p210e.C3138c;
import com.google.android.gms.common.stats.C3296a;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.measurement.AbstractC3491ca;
import java.util.List;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.eq */
/* loaded from: classes.dex */
public final class C3973eq {

    /* renamed from: a */
    final C3985fb f22901a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3973eq(C3985fb fbVar) {
        this.f22901a = fbVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @WorkerThread
    /* renamed from: a */
    public final void m18971a(String str) {
        if (str == null || str.isEmpty()) {
            this.f22901a.mo18276C_().m19018v().m19014a("Install Referrer Reporter was called with invalid app package name");
            return;
        }
        this.f22901a.mo18275D_().mo18251j();
        if (!m18972a()) {
            this.f22901a.mo18276C_().m19018v().m19014a("Install Referrer Reporter is not available");
            return;
        }
        this.f22901a.mo18276C_().m19018v().m19014a("Install Referrer Reporter is initializing");
        ServiceConnectionC3972ep epVar = new ServiceConnectionC3972ep(this, str);
        this.f22901a.mo18275D_().mo18251j();
        Intent intent = new Intent("com.google.android.finsky.BIND_GET_INSTALL_REFERRER_SERVICE");
        intent.setComponent(new ComponentName("com.android.vending", "com.google.android.finsky.externalreferrer.GetInstallReferrerService"));
        PackageManager packageManager = this.f22901a.mo18272G_().getPackageManager();
        if (packageManager == null) {
            this.f22901a.mo18276C_().m19021e().m19014a("Failed to obtain Package Manager to verify binding conditions");
            return;
        }
        List<ResolveInfo> queryIntentServices = packageManager.queryIntentServices(intent, 0);
        if (queryIntentServices == null || queryIntentServices.isEmpty()) {
            this.f22901a.mo18276C_().m19018v().m19014a("Play Service for fetching Install Referrer is unavailable on device");
            return;
        }
        ResolveInfo resolveInfo = queryIntentServices.get(0);
        if (resolveInfo.serviceInfo != null) {
            String str2 = resolveInfo.serviceInfo.packageName;
            if (resolveInfo.serviceInfo.name == null || !"com.android.vending".equals(str2) || !m18972a()) {
                this.f22901a.mo18276C_().m19018v().m19014a("Play Store missing or incompatible. Version 8.3.73 or later required");
                return;
            }
            try {
                this.f22901a.mo18276C_().m19018v().m19013a("Install Referrer Service is", C3296a.m21121a().m21120a(this.f22901a.mo18272G_(), new Intent(intent), epVar, 1) ? "available" : "not available");
            } catch (Exception e) {
                this.f22901a.mo18276C_().m19035I_().m19013a("Exception occurred while binding to Install Referrer Service", e.getMessage());
            }
        }
    }

    @VisibleForTesting
    /* renamed from: a */
    private final boolean m18972a() {
        try {
            C3137b a = C3138c.m21757a(this.f22901a.mo18272G_());
            if (a != null) {
                return a.m21758b("com.android.vending", 128).versionCode >= 80837300;
            }
            this.f22901a.mo18276C_().m19018v().m19014a("Failed to retrieve Package Manager to check Play Store compatibility");
            return false;
        } catch (Exception e) {
            this.f22901a.mo18276C_().m19018v().m19013a("Failed to retrieve Play Store version", e);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Nullable
    @VisibleForTesting
    @WorkerThread
    /* renamed from: a */
    public final Bundle m18970a(String str, AbstractC3491ca caVar) {
        this.f22901a.mo18275D_().mo18251j();
        if (caVar == null) {
            this.f22901a.mo18276C_().m19021e().m19014a("Attempting to use Install Referrer Service while it is not initialized");
            return null;
        }
        Bundle bundle = new Bundle();
        bundle.putString("package_name", str);
        try {
            Bundle a = caVar.mo20588a(bundle);
            if (a != null) {
                return a;
            }
            this.f22901a.mo18276C_().m19035I_().m19014a("Install Referrer Service returned a null response");
            return null;
        } catch (Exception e) {
            this.f22901a.mo18276C_().m19035I_().m19013a("Exception occurred while retrieving the Install Referrer", e.getMessage());
            return null;
        }
    }
}
