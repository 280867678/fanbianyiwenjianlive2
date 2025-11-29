package com.google.android.gms.measurement.internal;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Size;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.internal.a0;
import com.google.android.gms.common.p.c;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.common.util.g;
import com.google.android.gms.common.util.x;
import java.lang.reflect.InvocationTargetException;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* loaded from: classes.dex */
public final class ga extends x5 {

    /* renamed from: b  reason: collision with root package name */
    private Boolean f6494b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    private ia f6495c = b.f6428a;

    /* renamed from: d  reason: collision with root package name */
    private Boolean f6496d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ga(b5 b5Var) {
        super(b5Var);
        o.a(b5Var);
    }

    public static boolean A() {
        return o.g.a(null).booleanValue();
    }

    @Nullable
    @VisibleForTesting
    private final Bundle w() {
        try {
            if (f().getPackageManager() == null) {
                b().u().a("Failed to load metadata: PackageManager is null");
                return null;
            }
            ApplicationInfo a2 = c.a(f()).a(f().getPackageName(), 128);
            if (a2 != null) {
                return a2.metaData;
            }
            b().u().a("Failed to load metadata: ApplicationInfo is null");
            return null;
        } catch (PackageManager.NameNotFoundException e) {
            b().u().a("Failed to load metadata: Package name not found", e);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String x() {
        return o.h.a(null);
    }

    public static long y() {
        return o.K.a(null).longValue();
    }

    public static long z() {
        return o.k.a(null).longValue();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void a(@NonNull ia iaVar) {
        this.f6495c = iaVar;
    }

    @WorkerThread
    public final int b(String str, @NonNull p3<Integer> p3Var) {
        if (str == null) {
            return p3Var.a(null).intValue();
        }
        String a2 = this.f6495c.a(str, p3Var.a());
        if (TextUtils.isEmpty(a2)) {
            return p3Var.a(null).intValue();
        }
        try {
            return p3Var.a(Integer.valueOf(Integer.parseInt(a2))).intValue();
        } catch (NumberFormatException unused) {
            return p3Var.a(null).intValue();
        }
    }

    @WorkerThread
    public final double c(String str, @NonNull p3<Double> p3Var) {
        if (str == null) {
            return p3Var.a(null).doubleValue();
        }
        String a2 = this.f6495c.a(str, p3Var.a());
        if (TextUtils.isEmpty(a2)) {
            return p3Var.a(null).doubleValue();
        }
        try {
            return p3Var.a(Double.valueOf(Double.parseDouble(a2))).doubleValue();
        } catch (NumberFormatException unused) {
            return p3Var.a(null).doubleValue();
        }
    }

    @WorkerThread
    public final boolean d(String str, @NonNull p3<Boolean> p3Var) {
        if (str == null) {
            return p3Var.a(null).booleanValue();
        }
        String a2 = this.f6495c.a(str, p3Var.a());
        if (TextUtils.isEmpty(a2)) {
            return p3Var.a(null).booleanValue();
        }
        return p3Var.a(Boolean.valueOf(Boolean.parseBoolean(a2))).booleanValue();
    }

    public final boolean e(String str, p3<Boolean> p3Var) {
        return d(str, p3Var);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    public final boolean f(String str) {
        return d(str, o.U);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    public final boolean g(String str) {
        return d(str, o.O);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    public final String h(String str) {
        p3<String> p3Var = o.P;
        if (str == null) {
            return p3Var.a(null);
        }
        return p3Var.a(this.f6495c.a(str, p3Var.a()));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    public final boolean i(String str) {
        return d(str, o.V);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    public final boolean j(String str) {
        return d(str, o.X);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    public final boolean k(String str) {
        return d(str, o.W);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    public final boolean l(String str) {
        return d(str, o.Y);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    public final boolean m(String str) {
        return d(str, o.Z);
    }

    public final long n() {
        q();
        return 18202L;
    }

    public final boolean o() {
        if (this.f6496d == null) {
            synchronized (this) {
                if (this.f6496d == null) {
                    ApplicationInfo applicationInfo = f().getApplicationInfo();
                    String a2 = x.a();
                    if (applicationInfo != null) {
                        String str = applicationInfo.processName;
                        this.f6496d = Boolean.valueOf(str != null && str.equals(a2));
                    }
                    if (this.f6496d == null) {
                        this.f6496d = Boolean.TRUE;
                        b().u().a("My process not in the list of running processes");
                    }
                }
            }
        }
        return this.f6496d.booleanValue();
    }

    public final boolean p() {
        q();
        Boolean b2 = b("firebase_analytics_collection_deactivated");
        return b2 != null && b2.booleanValue();
    }

    @Override // com.google.android.gms.measurement.internal.x5, com.google.android.gms.measurement.internal.z5
    public final /* bridge */ /* synthetic */ fa q() {
        return super.q();
    }

    public final Boolean r() {
        q();
        return b("firebase_analytics_collection_enabled");
    }

    public final Boolean s() {
        d();
        Boolean b2 = b("google_analytics_adid_collection_enabled");
        return Boolean.valueOf(b2 == null || b2.booleanValue());
    }

    public final String t() {
        return a("debug.firebase.analytics.app", "");
    }

    public final String u() {
        return a("debug.deferred.deeplink", "");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    public final boolean v() {
        if (this.f6494b == null) {
            this.f6494b = b("app_measurement_lite");
            if (this.f6494b == null) {
                this.f6494b = false;
            }
        }
        return this.f6494b.booleanValue() || !this.f6673a.C();
    }

    @WorkerThread
    public final int a(@Size(min = 1) String str) {
        return b(str, o.v);
    }

    public final boolean e(String str) {
        return "1".equals(this.f6495c.a(str, "measurement.event_sampling_enabled"));
    }

    @Override // com.google.android.gms.measurement.internal.x5, com.google.android.gms.measurement.internal.z5
    public final /* bridge */ /* synthetic */ Context f() {
        return super.f();
    }

    @Override // com.google.android.gms.measurement.internal.x5
    public final /* bridge */ /* synthetic */ void g() {
        super.g();
    }

    @Override // com.google.android.gms.measurement.internal.x5
    public final /* bridge */ /* synthetic */ u3 i() {
        return super.i();
    }

    @Override // com.google.android.gms.measurement.internal.x5
    public final /* bridge */ /* synthetic */ s9 j() {
        return super.j();
    }

    @Override // com.google.android.gms.measurement.internal.x5
    public final /* bridge */ /* synthetic */ k4 k() {
        return super.k();
    }

    @Override // com.google.android.gms.measurement.internal.x5, com.google.android.gms.measurement.internal.z5
    public final /* bridge */ /* synthetic */ g l() {
        return super.l();
    }

    @Override // com.google.android.gms.measurement.internal.x5
    public final /* bridge */ /* synthetic */ ga m() {
        return super.m();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    public final boolean n(String str) {
        return d(str, o.a0);
    }

    @WorkerThread
    public final long a(String str, @NonNull p3<Long> p3Var) {
        if (str == null) {
            return p3Var.a(null).longValue();
        }
        String a2 = this.f6495c.a(str, p3Var.a());
        if (TextUtils.isEmpty(a2)) {
            return p3Var.a(null).longValue();
        }
        try {
            return p3Var.a(Long.valueOf(Long.parseLong(a2))).longValue();
        } catch (NumberFormatException unused) {
            return p3Var.a(null).longValue();
        }
    }

    @Override // com.google.android.gms.measurement.internal.x5
    public final /* bridge */ /* synthetic */ void e() {
        super.e();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    public final boolean p(String str) {
        return d(str, o.i0);
    }

    @Override // com.google.android.gms.measurement.internal.x5
    public final /* bridge */ /* synthetic */ i h() {
        return super.h();
    }

    public final boolean d(String str) {
        return "1".equals(this.f6495c.a(str, "gaia_collection_enabled"));
    }

    @Override // com.google.android.gms.measurement.internal.x5
    public final /* bridge */ /* synthetic */ void d() {
        super.d();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Nullable
    @VisibleForTesting
    public final Boolean b(@Size(min = 1) String str) {
        a0.b(str);
        Bundle w = w();
        if (w == null) {
            b().u().a("Failed to load metadata: Metadata bundle is null");
            return null;
        } else if (!w.containsKey(str)) {
            return null;
        } else {
            return Boolean.valueOf(w.getBoolean(str));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:10:0x002a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x002b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @androidx.annotation.Nullable
    @com.google.android.gms.common.util.VisibleForTesting
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.List<java.lang.String> c(@androidx.annotation.Size(min = 1) java.lang.String r4) {
        /*
            r3 = this;
            com.google.android.gms.common.internal.a0.b(r4)
            android.os.Bundle r0 = r3.w()
            r1 = 0
            if (r0 != 0) goto L_0x0019
            com.google.android.gms.measurement.internal.w3 r4 = r3.b()
            com.google.android.gms.measurement.internal.y3 r4 = r4.u()
            java.lang.String r0 = "Failed to load metadata: Metadata bundle is null"
            r4.a(r0)
        L_0x0017:
            r4 = r1
            goto L_0x0028
        L_0x0019:
            boolean r2 = r0.containsKey(r4)
            if (r2 != 0) goto L_0x0020
            goto L_0x0017
        L_0x0020:
            int r4 = r0.getInt(r4)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
        L_0x0028:
            if (r4 != 0) goto L_0x002b
            return r1
        L_0x002b:
            android.content.Context r0 = r3.f()     // Catch: NotFoundException -> 0x0043
            android.content.res.Resources r0 = r0.getResources()     // Catch: NotFoundException -> 0x0043
            int r4 = r4.intValue()     // Catch: NotFoundException -> 0x0043
            java.lang.String[] r4 = r0.getStringArray(r4)     // Catch: NotFoundException -> 0x0043
            if (r4 != 0) goto L_0x003e
            return r1
        L_0x003e:
            java.util.List r4 = java.util.Arrays.asList(r4)     // Catch: NotFoundException -> 0x0043
            return r4
        L_0x0043:
            r4 = move-exception
            com.google.android.gms.measurement.internal.w3 r0 = r3.b()
            com.google.android.gms.measurement.internal.y3 r0 = r0.u()
            java.lang.String r2 = "Failed to load string array from metadata: resource not found"
            r0.a(r2, r4)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.ga.c(java.lang.String):java.util.List");
    }

    public final boolean a(p3<Boolean> p3Var) {
        return d(null, p3Var);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    public final boolean o(String str) {
        return d(str, o.b0);
    }

    private final String a(String str, String str2) {
        try {
            return (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class, String.class).invoke(null, str, str2);
        } catch (ClassNotFoundException e) {
            b().u().a("Could not find SystemProperties class", e);
            return str2;
        } catch (IllegalAccessException e2) {
            b().u().a("Could not access SystemProperties.get()", e2);
            return str2;
        } catch (NoSuchMethodException e3) {
            b().u().a("Could not find SystemProperties.get() method", e3);
            return str2;
        } catch (InvocationTargetException e4) {
            b().u().a("SystemProperties.get() threw an exception", e4);
            return str2;
        }
    }

    @Override // com.google.android.gms.measurement.internal.x5, com.google.android.gms.measurement.internal.z5
    public final /* bridge */ /* synthetic */ w3 b() {
        return super.b();
    }

    @Override // com.google.android.gms.measurement.internal.x5
    public final /* bridge */ /* synthetic */ void c() {
        super.c();
    }

    @Override // com.google.android.gms.measurement.internal.x5, com.google.android.gms.measurement.internal.z5
    public final /* bridge */ /* synthetic */ y4 a() {
        return super.a();
    }
}
