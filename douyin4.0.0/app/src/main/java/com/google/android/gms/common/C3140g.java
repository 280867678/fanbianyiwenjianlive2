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
import com.google.android.gms.common.internal.C3156aa;
import com.google.android.gms.common.internal.C3210bk;
import com.google.android.gms.common.internal.HideFirstParty;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.p210e.C3138c;
import com.google.android.gms.common.util.C3309ab;
import com.google.android.gms.common.util.C3312ae;
import com.google.android.gms.common.util.C3318e;
import com.google.android.gms.common.util.C3325l;
import com.google.android.gms.common.util.C3335v;
import com.google.android.gms.common.util.VisibleForTesting;
import java.util.concurrent.atomic.AtomicBoolean;

@ShowFirstParty
@KeepForSdk
/* renamed from: com.google.android.gms.common.g */
/* loaded from: classes.dex */
public class C3140g {
    @VisibleForTesting

    /* renamed from: a */
    private static boolean f21358a = false;
    @VisibleForTesting

    /* renamed from: b */
    private static boolean f21359b = false;

    /* renamed from: c */
    private static boolean f21360c = false;
    @VisibleForTesting

    /* renamed from: d */
    private static boolean f21361d = false;
    @KeepForSdk
    @Deprecated

    /* renamed from: e */
    public static final int f21362e = 12451000;
    @KeepForSdk
    @Deprecated

    /* renamed from: f */
    public static final String f21363f = "com.google.android.gms";
    @KeepForSdk

    /* renamed from: g */
    public static final String f21364g = "com.google.android.play.games";
    @KeepForSdk

    /* renamed from: h */
    public static final String f21365h = "com.android.vending";
    @KeepForSdk

    /* renamed from: i */
    static final int f21366i = 39789;
    @KeepForSdk

    /* renamed from: j */
    static final int f21367j = 10436;
    @VisibleForTesting
    @KeepForSdk

    /* renamed from: k */
    static final AtomicBoolean f21368k = new AtomicBoolean();

    /* renamed from: l */
    private static final AtomicBoolean f21369l = new AtomicBoolean();

    @ShowFirstParty
    @KeepForSdk
    /* renamed from: a */
    public static void m21742a() {
        f21369l.set(true);
    }

    @KeepForSdk
    @Deprecated
    /* renamed from: e */
    public static boolean m21731e(int i) {
        if (i == 9) {
            return true;
        }
        switch (i) {
            case 1:
            case 2:
            case 3:
                return true;
            default:
                return false;
        }
    }

    @VisibleForTesting
    @KeepForSdk
    @Deprecated
    /* renamed from: c */
    public static String m21736c(int i) {
        return ConnectionResult.m22486a(i);
    }

    @HideFirstParty
    @KeepForSdk
    @Deprecated
    /* renamed from: d */
    public static int m21733d(Context context) {
        return m21737b(context, f21362e);
    }

    @KeepForSdk
    @Deprecated
    /* renamed from: b */
    public static int m21737b(Context context, int i) {
        try {
            context.getResources().getString(C2907R.string.common_google_play_services_unknown_issue);
        } catch (Throwable unused) {
            Log.e("GooglePlayServicesUtil", "The Google Play services resources were not found. Check your project configuration to ensure that the resources are included.");
        }
        if (!"com.google.android.gms".equals(context.getPackageName()) && !f21369l.get()) {
            int b = C3210bk.m21586b(context);
            if (b != 0) {
                int i2 = f21362e;
                if (b != i2) {
                    StringBuilder sb = new StringBuilder(320);
                    sb.append("The meta-data tag in your app's AndroidManifest.xml does not have the right value.  Expected ");
                    sb.append(i2);
                    sb.append(" but found ");
                    sb.append(b);
                    sb.append(".  You must have the following declaration within the <application> element:     <meta-data android:name=\"com.google.android.gms.version\" android:value=\"@integer/google_play_services_version\" />");
                    throw new IllegalStateException(sb.toString());
                }
            } else {
                throw new IllegalStateException("A required meta-data tag in your app's AndroidManifest.xml does not exist.  You must have the following declaration within the <application> element:     <meta-data android:name=\"com.google.android.gms.version\" android:value=\"@integer/google_play_services_version\" />");
            }
        }
        return m21739a(context, !C3325l.m21023b(context) && !C3325l.m21020e(context), i);
    }

    @VisibleForTesting
    /* renamed from: a */
    private static int m21739a(Context context, boolean z, int i) {
        C3156aa.m21627b(i >= 0);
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
            C3141h.m21719a(context);
            if (!C3141h.m21717a(packageInfo2, true)) {
                Log.w("GooglePlayServicesUtil", "Google Play services signature invalid.");
                return 9;
            } else if (z && (!C3141h.m21717a(packageInfo, true) || !packageInfo.signatures[0].equals(packageInfo2.signatures[0]))) {
                Log.w("GooglePlayServicesUtil", "Google Play Store signature invalid.");
                return 9;
            } else if (C3312ae.m21079a(packageInfo2.versionCode) < C3312ae.m21079a(i)) {
                int i2 = packageInfo2.versionCode;
                StringBuilder sb = new StringBuilder(77);
                sb.append("Google Play services out of date.  Requires ");
                sb.append(i);
                sb.append(" but found ");
                sb.append(i2);
                Log.w("GooglePlayServicesUtil", sb.toString());
                return 2;
            } else {
                ApplicationInfo applicationInfo = packageInfo2.applicationInfo;
                if (applicationInfo == null) {
                    try {
                        applicationInfo = packageManager.getApplicationInfo("com.google.android.gms", 0);
                    } catch (PackageManager.NameNotFoundException e) {
                        Log.wtf("GooglePlayServicesUtil", "Google Play services missing when getting application info.", e);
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

    @KeepForSdk
    @Deprecated
    /* renamed from: c */
    public static void m21735c(Context context, int i) throws GooglePlayServicesRepairableException, GooglePlayServicesNotAvailableException {
        int b = C3135e.m21778b().mo21775b(context, i);
        if (b != 0) {
            Intent a = C3135e.m21778b().mo21780a(context, b, "e");
            StringBuilder sb = new StringBuilder(57);
            sb.append("GooglePlayServices not available due to error ");
            sb.append(b);
            Log.e("GooglePlayServicesUtil", sb.toString());
            if (a == null) {
                throw new GooglePlayServicesNotAvailableException(b);
            }
            throw new GooglePlayServicesRepairableException(b, "Google Play Services not available", a);
        }
    }

    @KeepForSdk
    @Deprecated
    /* renamed from: d */
    public static boolean m21732d(Context context, int i) {
        return C3309ab.m21099a(context, i);
    }

    @KeepForSdk
    @TargetApi(19)
    @Deprecated
    /* renamed from: a */
    public static boolean m21741a(Context context, int i, String str) {
        return C3309ab.m21098a(context, i, str);
    }

    @ShowFirstParty
    @KeepForSdk
    @Deprecated
    /* renamed from: d */
    public static Intent m21734d(int i) {
        return C3135e.m21778b().mo21780a((Context) null, i, (String) null);
    }

    @ShowFirstParty
    @KeepForSdk
    /* renamed from: e */
    public static boolean m21730e(Context context) {
        try {
            if (!f21361d) {
                PackageInfo b = C3138c.m21757a(context).m21758b("com.google.android.gms", 64);
                C3141h.m21719a(context);
                if (b == null || C3141h.m21717a(b, false) || !C3141h.m21717a(b, true)) {
                    f21360c = false;
                } else {
                    f21360c = true;
                }
            }
        } catch (PackageManager.NameNotFoundException e) {
            Log.w("GooglePlayServicesUtil", "Cannot find Google Play services package name.", e);
        } finally {
            f21361d = true;
        }
        return f21360c || !C3325l.m21026a();
    }

    @KeepForSdk
    @Deprecated
    /* renamed from: b */
    public static PendingIntent m21738b(int i, Context context, int i2) {
        return C3135e.m21778b().mo21782a(context, i, i2);
    }

    @KeepForSdk
    @Deprecated
    /* renamed from: f */
    public static void m21728f(Context context) {
        if (!f21368k.getAndSet(true)) {
            try {
                NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
                if (notificationManager != null) {
                    notificationManager.cancel(f21367j);
                }
            } catch (SecurityException unused) {
            }
        }
    }

    @KeepForSdk
    /* renamed from: g */
    public static Resources m21726g(Context context) {
        try {
            return context.getPackageManager().getResourcesForApplication("com.google.android.gms");
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    @KeepForSdk
    /* renamed from: h */
    public static Context m21725h(Context context) {
        try {
            return context.createPackageContext("com.google.android.gms", 3);
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    @ShowFirstParty
    @KeepForSdk
    @Deprecated
    /* renamed from: i */
    public static int m21724i(Context context) {
        C3156aa.m21631a(true);
        return C3318e.m21051a(context, context.getPackageName());
    }

    @ShowFirstParty
    @KeepForSdk
    @Deprecated
    /* renamed from: j */
    public static int m21723j(Context context) {
        try {
            return context.getPackageManager().getPackageInfo("com.google.android.gms", 0).versionCode;
        } catch (PackageManager.NameNotFoundException unused) {
            Log.w("GooglePlayServicesUtil", "Google Play services is missing.");
            return 0;
        }
    }

    @VisibleForTesting
    @Deprecated
    @ShowFirstParty
    @KeepForSdk
    /* renamed from: k */
    public static boolean m21722k(Context context) {
        return C3325l.m21022c(context);
    }

    @ShowFirstParty
    @KeepForSdk
    @Deprecated
    /* renamed from: e */
    public static boolean m21729e(Context context, int i) {
        if (i == 18) {
            return true;
        }
        if (i == 1) {
            return m21740a(context, "com.google.android.gms");
        }
        return false;
    }

    @ShowFirstParty
    @KeepForSdk
    @Deprecated
    /* renamed from: f */
    public static boolean m21727f(Context context, int i) {
        if (i == 9) {
            return m21740a(context, "com.android.vending");
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @TargetApi(21)
    /* renamed from: a */
    public static boolean m21740a(Context context, String str) {
        boolean equals = str.equals("com.google.android.gms");
        if (C3335v.m20985j()) {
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
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(str, 8192);
            if (equals) {
                return applicationInfo.enabled;
            }
            return applicationInfo.enabled && !m21721l(context);
        } catch (PackageManager.NameNotFoundException unused2) {
            return false;
        }
    }

    @KeepForSdk
    @TargetApi(18)
    /* renamed from: l */
    public static boolean m21721l(Context context) {
        Bundle applicationRestrictions;
        return C3335v.m20988g() && (applicationRestrictions = ((UserManager) context.getSystemService("user")).getApplicationRestrictions(context.getPackageName())) != null && "true".equals(applicationRestrictions.getString("restricted_profile"));
    }
}
