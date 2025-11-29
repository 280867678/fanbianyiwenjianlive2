package com.google.android.gms.common;

import android.annotation.TargetApi;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageInstaller;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.UserManager;
import android.util.Log;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.HideFirstParty;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.internal.a0;
import com.google.android.gms.common.internal.m1;
import com.google.android.gms.common.p.c;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.common.util.b0;
import com.google.android.gms.common.util.e;
import com.google.android.gms.common.util.f0;
import com.google.android.gms.common.util.l;
import com.google.android.gms.common.util.v;
import java.util.concurrent.atomic.AtomicBoolean;

@ShowFirstParty
@KeepForSdk
/* loaded from: classes.dex */
public class g {
    @KeepForSdk
    @Deprecated

    /* renamed from: a  reason: collision with root package name */
    public static final int f5948a = 12451000;
    @KeepForSdk
    @Deprecated

    /* renamed from: b  reason: collision with root package name */
    public static final String f5949b = "com.google.android.gms";
    @KeepForSdk

    /* renamed from: c  reason: collision with root package name */
    public static final String f5950c = "com.google.android.play.games";
    @KeepForSdk

    /* renamed from: d  reason: collision with root package name */
    public static final String f5951d = "com.android.vending";
    @KeepForSdk
    static final int e = 39789;
    @KeepForSdk
    static final int f = 10436;
    @VisibleForTesting
    private static boolean g;
    @VisibleForTesting
    private static boolean h;
    private static boolean i;
    @VisibleForTesting
    private static boolean j;
    @VisibleForTesting
    @KeepForSdk
    static final AtomicBoolean k = new AtomicBoolean();
    private static final AtomicBoolean l = new AtomicBoolean();

    @ShowFirstParty
    @KeepForSdk
    public static void a() {
        l.set(true);
    }

    @KeepForSdk
    @Deprecated
    public static int b(Context context, int i2) {
        try {
            context.getResources().getString(R.string.common_google_play_services_unknown_issue);
        } catch (Throwable unused) {
            Log.e("GooglePlayServicesUtil", "The Google Play services resources were not found. Check your project configuration to ensure that the resources are included.");
        }
        if (!"com.google.android.gms".equals(context.getPackageName()) && !l.get()) {
            int b2 = m1.b(context);
            if (b2 != 0) {
                int i3 = f5948a;
                if (b2 != i3) {
                    StringBuilder sb = new StringBuilder(320);
                    sb.append("The meta-data tag in your app's AndroidManifest.xml does not have the right value.  Expected ");
                    sb.append(i3);
                    sb.append(" but found ");
                    sb.append(b2);
                    sb.append(".  You must have the following declaration within the <application> element:     <meta-data android:name=\"com.google.android.gms.version\" android:value=\"@integer/google_play_services_version\" />");
                    throw new IllegalStateException(sb.toString());
                }
            } else {
                throw new IllegalStateException("A required meta-data tag in your app's AndroidManifest.xml does not exist.  You must have the following declaration within the <application> element:     <meta-data android:name=\"com.google.android.gms.version\" android:value=\"@integer/google_play_services_version\" />");
            }
        }
        return a(context, !l.f(context) && !l.g(context), i2);
    }

    @KeepForSdk
    @Deprecated
    public static boolean c(int i2) {
        return i2 == 1 || i2 == 2 || i2 == 3 || i2 == 9;
    }

    @KeepForSdk
    @Deprecated
    public static boolean c(Context context, int i2) {
        return b0.a(context, i2);
    }

    @KeepForSdk
    public static Context d(Context context) {
        try {
            return context.createPackageContext("com.google.android.gms", 3);
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    @KeepForSdk
    public static Resources e(Context context) {
        try {
            return context.getPackageManager().getResourcesForApplication("com.google.android.gms");
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    @ShowFirstParty
    @KeepForSdk
    public static boolean f(Context context) {
        try {
            if (!j) {
                PackageInfo b2 = c.a(context).b("com.google.android.gms", 64);
                h.a(context);
                if (b2 == null || h.a(b2, false) || !h.a(b2, true)) {
                    i = false;
                } else {
                    i = true;
                }
            }
        } catch (PackageManager.NameNotFoundException e2) {
            Log.w("GooglePlayServicesUtil", "Cannot find Google Play services package name.", e2);
        } finally {
            j = true;
        }
        return i || !l.a();
    }

    @HideFirstParty
    @KeepForSdk
    @Deprecated
    public static int g(Context context) {
        return b(context, f5948a);
    }

    @KeepForSdk
    @TargetApi(18)
    public static boolean h(Context context) {
        Bundle applicationRestrictions;
        return v.g() && (applicationRestrictions = ((UserManager) context.getSystemService("user")).getApplicationRestrictions(context.getPackageName())) != null && "true".equals(applicationRestrictions.getString("restricted_profile"));
    }

    @VisibleForTesting
    @Deprecated
    @ShowFirstParty
    @KeepForSdk
    public static boolean i(Context context) {
        return l.c(context);
    }

    @VisibleForTesting
    @KeepForSdk
    @Deprecated
    public static String a(int i2) {
        return ConnectionResult.zza(i2);
    }

    @ShowFirstParty
    @KeepForSdk
    @Deprecated
    public static int c(Context context) {
        a0.b(true);
        return e.a(context, context.getPackageName());
    }

    @ShowFirstParty
    @KeepForSdk
    @Deprecated
    public static boolean d(Context context, int i2) {
        if (i2 == 18) {
            return true;
        }
        if (i2 == 1) {
            return a(context, "com.google.android.gms");
        }
        return false;
    }

    @VisibleForTesting
    private static int a(Context context, boolean z, int i2) {
        a0.a(i2 >= 0);
        PackageManager packageManager = context.getPackageManager();
        PackageInfo packageInfo = null;
        if (z) {
            try {
                packageInfo = packageManager.getPackageInfo("com.android.vending", 8256);
            } catch (PackageManager.NameNotFoundException unused) {
                Log.w("GooglePlayServicesUtil", "Google Play Store is missing.");
                return 9;
            }
        }
        try {
            PackageInfo packageInfo2 = packageManager.getPackageInfo("com.google.android.gms", 64);
            h.a(context);
            if (!h.a(packageInfo2, true)) {
                Log.w("GooglePlayServicesUtil", "Google Play services signature invalid.");
                return 9;
            } else if (z && (!h.a(packageInfo, true) || !packageInfo.signatures[0].equals(packageInfo2.signatures[0]))) {
                Log.w("GooglePlayServicesUtil", "Google Play Store signature invalid.");
                return 9;
            } else if (f0.a(packageInfo2.versionCode) < f0.a(i2)) {
                int i3 = packageInfo2.versionCode;
                StringBuilder sb = new StringBuilder(77);
                sb.append("Google Play services out of date.  Requires ");
                sb.append(i2);
                sb.append(" but found ");
                sb.append(i3);
                Log.w("GooglePlayServicesUtil", sb.toString());
                return 2;
            } else {
                ApplicationInfo applicationInfo = packageInfo2.applicationInfo;
                if (applicationInfo == null) {
                    try {
                        applicationInfo = packageManager.getApplicationInfo("com.google.android.gms", 0);
                    } catch (PackageManager.NameNotFoundException e2) {
                        Log.wtf("GooglePlayServicesUtil", "Google Play services missing when getting application info.", e2);
                        return 1;
                    }
                }
                return !applicationInfo.enabled ? 3 : 0;
            }
        } catch (PackageManager.NameNotFoundException unused2) {
            Log.w("GooglePlayServicesUtil", "Google Play services is missing.");
            return 1;
        }
    }

    @ShowFirstParty
    @KeepForSdk
    @Deprecated
    public static boolean e(Context context, int i2) {
        if (i2 == 9) {
            return a(context, "com.android.vending");
        }
        return false;
    }

    @ShowFirstParty
    @KeepForSdk
    @Deprecated
    public static Intent b(int i2) {
        return e.a().a((Context) null, i2, (String) null);
    }

    @ShowFirstParty
    @KeepForSdk
    @Deprecated
    public static int b(Context context) {
        try {
            return context.getPackageManager().getPackageInfo("com.google.android.gms", 0).versionCode;
        } catch (PackageManager.NameNotFoundException unused) {
            Log.w("GooglePlayServicesUtil", "Google Play services is missing.");
            return 0;
        }
    }

    @KeepForSdk
    @Deprecated
    public static void a(Context context, int i2) throws GooglePlayServicesRepairableException, GooglePlayServicesNotAvailableException {
        int a2 = e.a().a(context, i2);
        if (a2 != 0) {
            Intent a3 = e.a().a(context, a2, "e");
            StringBuilder sb = new StringBuilder(57);
            sb.append("GooglePlayServices not available due to error ");
            sb.append(a2);
            Log.e("GooglePlayServicesUtil", sb.toString());
            if (a3 == null) {
                throw new GooglePlayServicesNotAvailableException(a2);
            }
            throw new GooglePlayServicesRepairableException(a2, "Google Play Services not available", a3);
        }
    }

    @KeepForSdk
    @TargetApi(19)
    @Deprecated
    public static boolean a(Context context, int i2, String str) {
        return b0.a(context, i2, str);
    }

    @KeepForSdk
    @Deprecated
    public static PendingIntent a(int i2, Context context, int i3) {
        return e.a().a(context, i2, i3);
    }

    @KeepForSdk
    @Deprecated
    public static void a(Context context) {
        if (!k.getAndSet(true)) {
            try {
                NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
                if (notificationManager != null) {
                    notificationManager.cancel(f);
                }
            } catch (SecurityException unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @TargetApi(21)
    public static boolean a(Context context, String str) {
        ApplicationInfo applicationInfo;
        boolean equals = str.equals("com.google.android.gms");
        if (v.j()) {
            try {
                for (PackageInstaller.SessionInfo sessionInfo : context.getPackageManager().getPackageInstaller().getAllSessions()) {
                    if (str.equals(sessionInfo.getAppPackageName())) {
                        return true;
                    }
                }
            } catch (Exception unused) {
                return false;
            }
        }
        try {
            applicationInfo = context.getPackageManager().getApplicationInfo(str, 8192);
        } catch (PackageManager.NameNotFoundException unused2) {
        }
        if (equals) {
            return applicationInfo.enabled;
        }
        return applicationInfo.enabled && !h(context);
    }
}
