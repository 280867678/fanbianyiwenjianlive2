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
import com.google.android.gms.common.internal.C2793aa;
import com.google.android.gms.common.internal.C2847bk;
import com.google.android.gms.common.internal.HideFirstParty;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.p190e.C2775c;
import com.google.android.gms.common.util.C2946ab;
import com.google.android.gms.common.util.C2949ae;
import com.google.android.gms.common.util.C2955e;
import com.google.android.gms.common.util.C2962l;
import com.google.android.gms.common.util.C2972v;
import com.google.android.gms.common.util.VisibleForTesting;
import java.util.concurrent.atomic.AtomicBoolean;

@ShowFirstParty
@KeepForSdk
/* renamed from: com.google.android.gms.common.g */
/* loaded from: classes.dex */
public class C2777g {
    @VisibleForTesting

    /* renamed from: a */
    private static boolean f19332a = false;
    @VisibleForTesting

    /* renamed from: b */
    private static boolean f19333b = false;

    /* renamed from: c */
    private static boolean f19334c = false;
    @VisibleForTesting

    /* renamed from: d */
    private static boolean f19335d = false;
    @KeepForSdk
    @Deprecated

    /* renamed from: e */
    public static final int f19336e = 12451000;
    @KeepForSdk
    @Deprecated

    /* renamed from: f */
    public static final String f19337f = "com.google.android.gms";
    @KeepForSdk

    /* renamed from: g */
    public static final String f19338g = "com.google.android.play.games";
    @KeepForSdk

    /* renamed from: h */
    public static final String f19339h = "com.android.vending";
    @KeepForSdk

    /* renamed from: i */
    static final int f19340i = 39789;
    @KeepForSdk

    /* renamed from: j */
    static final int f19341j = 10436;
    @VisibleForTesting
    @KeepForSdk

    /* renamed from: k */
    static final AtomicBoolean f19342k = new AtomicBoolean();

    /* renamed from: l */
    private static final AtomicBoolean f19343l = new AtomicBoolean();

    @ShowFirstParty
    @KeepForSdk
    /* renamed from: a */
    public static void m19157a() {
        f19343l.set(true);
    }

    @KeepForSdk
    @Deprecated
    /* renamed from: e */
    public static boolean m19146e(int i) {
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
    public static String m19151c(int i) {
        return ConnectionResult.m19901a(i);
    }

    @HideFirstParty
    @KeepForSdk
    @Deprecated
    /* renamed from: d */
    public static int m19148d(Context context) {
        return m19152b(context, f19336e);
    }

    @KeepForSdk
    @Deprecated
    /* renamed from: b */
    public static int m19152b(Context context, int i) {
        try {
            context.getResources().getString(C2544R.string.common_google_play_services_unknown_issue);
        } catch (Throwable unused) {
            Log.e("GooglePlayServicesUtil", "The Google Play services resources were not found. Check your project configuration to ensure that the resources are included.");
        }
        if (!"com.google.android.gms".equals(context.getPackageName()) && !f19343l.get()) {
            int b = C2847bk.m19001b(context);
            if (b != 0) {
                int i2 = f19336e;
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
        return m19154a(context, !C2962l.m18438b(context) && !C2962l.m18435e(context), i);
    }

    @VisibleForTesting
    /* renamed from: a */
    private static int m19154a(Context context, boolean z, int i) {
        C2793aa.m19042b(i >= 0);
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
            C2778h.m19134a(context);
            if (!C2778h.m19132a(packageInfo2, true)) {
                Log.w("GooglePlayServicesUtil", "Google Play services signature invalid.");
                return 9;
            } else if (z && (!C2778h.m19132a(packageInfo, true) || !packageInfo.signatures[0].equals(packageInfo2.signatures[0]))) {
                Log.w("GooglePlayServicesUtil", "Google Play Store signature invalid.");
                return 9;
            } else if (C2949ae.m18494a(packageInfo2.versionCode) < C2949ae.m18494a(i)) {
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
    public static void m19150c(Context context, int i) throws GooglePlayServicesRepairableException, GooglePlayServicesNotAvailableException {
        int b = C2772e.m19193b().mo19190b(context, i);
        if (b != 0) {
            Intent a = C2772e.m19193b().mo19195a(context, b, "e");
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
    public static boolean m19147d(Context context, int i) {
        return C2946ab.m18514a(context, i);
    }

    @KeepForSdk
    @TargetApi(19)
    @Deprecated
    /* renamed from: a */
    public static boolean m19156a(Context context, int i, String str) {
        return C2946ab.m18513a(context, i, str);
    }

    @ShowFirstParty
    @KeepForSdk
    @Deprecated
    /* renamed from: d */
    public static Intent m19149d(int i) {
        return C2772e.m19193b().mo19195a((Context) null, i, (String) null);
    }

    @ShowFirstParty
    @KeepForSdk
    /* renamed from: e */
    public static boolean m19145e(Context context) {
        try {
            if (!f19335d) {
                PackageInfo b = C2775c.m19172a(context).m19173b("com.google.android.gms", 64);
                C2778h.m19134a(context);
                if (b == null || C2778h.m19132a(b, false) || !C2778h.m19132a(b, true)) {
                    f19334c = false;
                } else {
                    f19334c = true;
                }
            }
        } catch (PackageManager.NameNotFoundException e) {
            Log.w("GooglePlayServicesUtil", "Cannot find Google Play services package name.", e);
        } finally {
            f19335d = true;
        }
        return f19334c || !C2962l.m18441a();
    }

    @KeepForSdk
    @Deprecated
    /* renamed from: b */
    public static PendingIntent m19153b(int i, Context context, int i2) {
        return C2772e.m19193b().mo19197a(context, i, i2);
    }

    @KeepForSdk
    @Deprecated
    /* renamed from: f */
    public static void m19143f(Context context) {
        if (!f19342k.getAndSet(true)) {
            try {
                NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
                if (notificationManager != null) {
                    notificationManager.cancel(f19341j);
                }
            } catch (SecurityException unused) {
            }
        }
    }

    @KeepForSdk
    /* renamed from: g */
    public static Resources m19141g(Context context) {
        try {
            return context.getPackageManager().getResourcesForApplication("com.google.android.gms");
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    @KeepForSdk
    /* renamed from: h */
    public static Context m19140h(Context context) {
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
    public static int m19139i(Context context) {
        C2793aa.m19046a(true);
        return C2955e.m18466a(context, context.getPackageName());
    }

    @ShowFirstParty
    @KeepForSdk
    @Deprecated
    /* renamed from: j */
    public static int m19138j(Context context) {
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
    public static boolean m19137k(Context context) {
        return C2962l.m18437c(context);
    }

    @ShowFirstParty
    @KeepForSdk
    @Deprecated
    /* renamed from: e */
    public static boolean m19144e(Context context, int i) {
        if (i == 18) {
            return true;
        }
        if (i == 1) {
            return m19155a(context, "com.google.android.gms");
        }
        return false;
    }

    @ShowFirstParty
    @KeepForSdk
    @Deprecated
    /* renamed from: f */
    public static boolean m19142f(Context context, int i) {
        if (i == 9) {
            return m19155a(context, "com.android.vending");
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @TargetApi(21)
    /* renamed from: a */
    public static boolean m19155a(Context context, String str) {
        boolean equals = str.equals("com.google.android.gms");
        if (C2972v.m18400j()) {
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
            return applicationInfo.enabled && !m19136l(context);
        } catch (PackageManager.NameNotFoundException unused2) {
            return false;
        }
    }

    @KeepForSdk
    @TargetApi(18)
    /* renamed from: l */
    public static boolean m19136l(Context context) {
        Bundle applicationRestrictions;
        return C2972v.m18403g() && (applicationRestrictions = ((UserManager) context.getSystemService("user")).getApplicationRestrictions(context.getPackageName())) != null && "true".equals(applicationRestrictions.getString("restricted_profile"));
    }
}
