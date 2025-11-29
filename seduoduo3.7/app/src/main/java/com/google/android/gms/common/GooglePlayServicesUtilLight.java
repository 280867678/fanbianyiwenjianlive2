package com.google.android.gms.common;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageInstaller;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.UserManager;
import android.support.p004v4.media.session.MediaSessionCompat;
import android.util.Log;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.internal.zzp;
import com.google.android.gms.common.util.DeviceProperties;
import com.google.android.gms.common.util.PlatformVersion;
import com.google.android.gms.common.util.UidVerifier;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.common.util.zzb;
import com.google.android.gms.common.wrappers.Wrappers;
import java.util.concurrent.atomic.AtomicBoolean;

@ShowFirstParty
@KeepForSdk
/* loaded from: classes.dex */
public class GooglePlayServicesUtilLight {
    @KeepForSdk
    @Deprecated

    /* renamed from: a */
    public static final int f19885a = 12451000;

    /* renamed from: b */
    public static boolean f19886b;
    @VisibleForTesting

    /* renamed from: c */
    public static boolean f19887c;
    @VisibleForTesting
    @KeepForSdk

    /* renamed from: d */
    public static final AtomicBoolean f19888d = new AtomicBoolean();

    /* renamed from: e */
    public static final AtomicBoolean f19889e = new AtomicBoolean();

    @VisibleForTesting
    /* renamed from: a */
    public static int m24973a(Context context, boolean z, int i) {
        Preconditions.m24854a(i >= 0);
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
            GoogleSignatureVerifier.m24966a(context);
            if (!GoogleSignatureVerifier.m24964a(packageInfo2, true)) {
                Log.w("GooglePlayServicesUtil", "Google Play services signature invalid.");
                return 9;
            } else if (z && (!GoogleSignatureVerifier.m24964a(packageInfo, true) || !packageInfo.signatures[0].equals(packageInfo2.signatures[0]))) {
                Log.w("GooglePlayServicesUtil", "Google Play Store signature invalid.");
                return 9;
            } else if (zzb.m24724a(packageInfo2.versionCode) < zzb.m24724a(i)) {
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
    /* renamed from: b */
    public static int m24971b(Context context, int i) {
        try {
            context.getResources().getString(C3155R.string.common_google_play_services_unknown_issue);
        } catch (Throwable unused) {
            Log.e("GooglePlayServicesUtil", "The Google Play services resources were not found. Check your project configuration to ensure that the resources are included.");
        }
        if (!"com.google.android.gms".equals(context.getPackageName()) && !f19889e.get()) {
            int b = zzp.m24777b(context);
            if (b != 0) {
                int i2 = f19885a;
                if (b != i2) {
                    StringBuilder sb = new StringBuilder((int) MediaSessionCompat.MAX_BITMAP_SIZE_IN_DP);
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
        return m24973a(context, !DeviceProperties.m24750c(context) && !DeviceProperties.m24749d(context), i);
    }

    @ShowFirstParty
    @KeepForSdk
    /* renamed from: c */
    public static boolean m24970c(Context context) {
        try {
            if (!f19887c) {
                PackageInfo b = Wrappers.m24714a(context).m24715b("com.google.android.gms", 64);
                GoogleSignatureVerifier.m24966a(context);
                if (b == null || GoogleSignatureVerifier.m24964a(b, false) || !GoogleSignatureVerifier.m24964a(b, true)) {
                    f19886b = false;
                } else {
                    f19886b = true;
                }
            }
        } catch (PackageManager.NameNotFoundException e) {
            Log.w("GooglePlayServicesUtil", "Cannot find Google Play services package name.", e);
        } finally {
            f19887c = true;
        }
        return f19886b || !DeviceProperties.m24753a();
    }

    @KeepForSdk
    @TargetApi(18)
    /* renamed from: d */
    public static boolean m24968d(Context context) {
        Bundle applicationRestrictions;
        return PlatformVersion.m24744b() && (applicationRestrictions = ((UserManager) context.getSystemService("user")).getApplicationRestrictions(context.getPackageName())) != null && "true".equals(applicationRestrictions.getString("restricted_profile"));
    }

    @KeepForSdk
    /* renamed from: b */
    public static Context m24972b(Context context) {
        try {
            return context.createPackageContext("com.google.android.gms", 3);
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    @ShowFirstParty
    @KeepForSdk
    @Deprecated
    /* renamed from: c */
    public static boolean m24969c(Context context, int i) {
        if (i == 18) {
            return true;
        }
        if (i == 1) {
            return m24974a(context, "com.google.android.gms");
        }
        return false;
    }

    @KeepForSdk
    @Deprecated
    /* renamed from: a */
    public static void m24976a(Context context, int i) throws GooglePlayServicesRepairableException, GooglePlayServicesNotAvailableException {
        int a = GoogleApiAvailabilityLight.m24985a().m24983a(context, i);
        if (a != 0) {
            Intent a2 = GoogleApiAvailabilityLight.m24985a().m24982a(context, a, "e");
            StringBuilder sb = new StringBuilder(57);
            sb.append("GooglePlayServices not available due to error ");
            sb.append(a);
            Log.e("GooglePlayServicesUtil", sb.toString());
            if (a2 == null) {
                throw new GooglePlayServicesNotAvailableException(a);
            }
            throw new GooglePlayServicesRepairableException(a, "Google Play Services not available", a2);
        }
    }

    @KeepForSdk
    @TargetApi(19)
    @Deprecated
    /* renamed from: a */
    public static boolean m24975a(Context context, int i, String str) {
        return UidVerifier.m24732a(context, i, str);
    }

    @ShowFirstParty
    @KeepForSdk
    @Deprecated
    /* renamed from: a */
    public static int m24977a(Context context) {
        try {
            return context.getPackageManager().getPackageInfo("com.google.android.gms", 0).versionCode;
        } catch (PackageManager.NameNotFoundException unused) {
            Log.w("GooglePlayServicesUtil", "Google Play services is missing.");
            return 0;
        }
    }

    @TargetApi(21)
    /* renamed from: a */
    public static boolean m24974a(Context context, String str) {
        ApplicationInfo applicationInfo;
        boolean equals = str.equals("com.google.android.gms");
        if (PlatformVersion.m24741e()) {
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
        return applicationInfo.enabled && !m24968d(context);
    }
}
