package com.google.android.gms.measurement.internal;

import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.p.b;
import com.google.android.gms.common.p.c;
import com.google.android.gms.common.stats.a;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.measurement.a2;
import java.util.List;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* loaded from: classes.dex */
public final class q4 {

    /* renamed from: a  reason: collision with root package name */
    final b5 f6614a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public q4(b5 b5Var) {
        this.f6614a = b5Var;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @WorkerThread
    public final void a(String str) {
        if (str == null || str.isEmpty()) {
            this.f6614a.b().A().a("Install Referrer Reporter was called with invalid app package name");
            return;
        }
        this.f6614a.a().g();
        if (!a()) {
            this.f6614a.b().A().a("Install Referrer Reporter is not available");
            return;
        }
        this.f6614a.b().A().a("Install Referrer Reporter is initializing");
        p4 p4Var = new p4(this, str);
        this.f6614a.a().g();
        Intent intent = new Intent("com.google.android.finsky.BIND_GET_INSTALL_REFERRER_SERVICE");
        intent.setComponent(new ComponentName("com.android.vending", "com.google.android.finsky.externalreferrer.GetInstallReferrerService"));
        PackageManager packageManager = this.f6614a.f().getPackageManager();
        if (packageManager == null) {
            this.f6614a.b().x().a("Failed to obtain Package Manager to verify binding conditions");
            return;
        }
        List<ResolveInfo> queryIntentServices = packageManager.queryIntentServices(intent, 0);
        if (queryIntentServices == null || queryIntentServices.isEmpty()) {
            this.f6614a.b().A().a("Play Service for fetching Install Referrer is unavailable on device");
            return;
        }
        ResolveInfo resolveInfo = queryIntentServices.get(0);
        ServiceInfo serviceInfo = resolveInfo.serviceInfo;
        if (serviceInfo != null) {
            String str2 = serviceInfo.packageName;
            if (resolveInfo.serviceInfo.name == null || !"com.android.vending".equals(str2) || !a()) {
                this.f6614a.b().A().a("Play Store missing or incompatible. Version 8.3.73 or later required");
                return;
            }
            try {
                this.f6614a.b().A().a("Install Referrer Service is", a.a().a(this.f6614a.f(), new Intent(intent), p4Var, 1) ? "available" : "not available");
            } catch (Exception e) {
                this.f6614a.b().u().a("Exception occurred while binding to Install Referrer Service", e.getMessage());
            }
        }
    }

    @VisibleForTesting
    private final boolean a() {
        try {
            b a2 = c.a(this.f6614a.f());
            if (a2 != null) {
                return a2.b("com.android.vending", 128).versionCode >= 80837300;
            }
            this.f6614a.b().A().a("Failed to retrieve Package Manager to check Play Store compatibility");
            return false;
        } catch (Exception e) {
            this.f6614a.b().A().a("Failed to retrieve Play Store version", e);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Nullable
    @VisibleForTesting
    @WorkerThread
    public final Bundle a(String str, a2 a2Var) {
        this.f6614a.a().g();
        if (a2Var == null) {
            this.f6614a.b().x().a("Attempting to use Install Referrer Service while it is not initialized");
            return null;
        }
        Bundle bundle = new Bundle();
        bundle.putString("package_name", str);
        try {
            Bundle b2 = a2Var.b(bundle);
            if (b2 != null) {
                return b2;
            }
            this.f6614a.b().u().a("Install Referrer Service returned a null response");
            return null;
        } catch (Exception e) {
            this.f6614a.b().u().a("Exception occurred while retrieving the Install Referrer", e.getMessage());
            return null;
        }
    }
}
