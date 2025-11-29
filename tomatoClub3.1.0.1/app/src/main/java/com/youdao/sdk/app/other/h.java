package com.youdao.sdk.app.other;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.util.DisplayMetrics;

/* loaded from: classes2.dex */
public class h {
    private static volatile h p;
    private String a;
    private String b;
    private String c;
    private String d;
    private String e;
    private String f;
    private final String g = Build.MANUFACTURER;
    private final String h = Build.MODEL;
    private final String i = Build.PRODUCT;
    private final String j = "1.7.3";
    private final String k = "v1";
    private final String l;
    private final Context m;
    private final ConnectivityManager n;
    private final String o;

    /* loaded from: classes2.dex */
    public enum a {
        UNKNOWN(0),
        ETHERNET(1),
        WIFI(2),
        MOBILE(3);
        
        private final int mId;

        a(int i) {
            this.mId = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static a a(int i) {
            if (i != 0) {
                if (i == 1) {
                    return WIFI;
                }
                if (!(i == 2 || i == 3 || i == 4 || i == 5)) {
                    if (i != 9) {
                        return UNKNOWN;
                    }
                    return ETHERNET;
                }
            }
            return MOBILE;
        }

        @Override // java.lang.Enum
        public String toString() {
            return Integer.toString(this.mId);
        }
    }

    private h(Context context) {
        this.m = context.getApplicationContext();
        this.n = (ConnectivityManager) this.m.getSystemService("connectivity");
        String str = Build.VERSION.RELEASE;
        String str2 = Build.VERSION.SDK;
        this.l = d(this.m);
        this.o = c(this.m);
        TelephonyManager telephonyManager = (TelephonyManager) this.m.getSystemService("phone");
        this.a = telephonyManager.getNetworkOperator();
        if (telephonyManager.getPhoneType() == 2 && telephonyManager.getSimState() == 5) {
            this.a = telephonyManager.getSimOperator();
        }
        this.b = telephonyManager.getNetworkCountryIso();
        try {
            this.c = telephonyManager.getNetworkOperatorName();
        } catch (SecurityException unused) {
            this.c = null;
        }
        this.d = e(this.m);
        this.e = Settings.Secure.getString(context.getContentResolver(), "android_id");
        this.f = b(this.m);
    }

    public static h a(Context context) {
        h hVar = p;
        if (hVar == null) {
            synchronized (h.class) {
                hVar = p;
                if (hVar == null) {
                    hVar = new h(context);
                    p = hVar;
                }
            }
        }
        return hVar;
    }

    private static String b(Context context) {
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        return displayMetrics.widthPixels + "x" + displayMetrics.heightPixels;
    }

    private static String c(Context context) {
        try {
            return context.getPackageName();
        } catch (Exception unused) {
            ro.a("Failed to retrieve PackageInfo#versionName.");
            return null;
        }
    }

    private static String d(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (Exception unused) {
            ro.a("Failed to retrieve PackageInfo#versionName.");
            return null;
        }
    }

    private static String e(Context context) {
        String string = Settings.Secure.getString(context.getContentResolver(), "android_id");
        String a2 = string == null ? "" : q.a(string);
        return "sha:" + a2;
    }

    public String f() {
        return this.a;
    }

    public String g() {
        return this.b;
    }

    public String h() {
        return this.c;
    }

    public String i() {
        return this.d;
    }

    public String j() {
        return this.e;
    }

    public String k() {
        return this.f;
    }

    public String l() {
        return this.g;
    }

    public String m() {
        return this.h;
    }

    public String n() {
        return this.i;
    }

    public String o() {
        return this.j;
    }

    public String p() {
        return this.k;
    }

    public String q() {
        return this.l;
    }

    public String r() {
        return this.o;
    }

    public a b() {
        NetworkInfo activeNetworkInfo;
        int i = -1;
        if (this.m.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") == 0 && (activeNetworkInfo = this.n.getActiveNetworkInfo()) != null) {
            i = activeNetworkInfo.getType();
        }
        return a.a(i);
    }

    public String c() {
        try {
            TelephonyManager telephonyManager = (TelephonyManager) this.m.getSystemService("phone");
            return telephonyManager != null ? telephonyManager.getDeviceId() : "";
        } catch (SecurityException unused) {
            return "";
        }
    }

    public float e() {
        return this.m.getResources().getDisplayMetrics().density;
    }

    public int d() {
        if (this.m.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") != 0) {
            return -1;
        }
        NetworkInfo activeNetworkInfo = this.n.getActiveNetworkInfo();
        if (a.a(activeNetworkInfo != null ? activeNetworkInfo.getType() : -1) == a.MOBILE) {
            return activeNetworkInfo.getSubtype();
        }
        return -1;
    }

    public String a() {
        int i = this.m.getResources().getConfiguration().orientation;
        return i == 1 ? "p" : i == 2 ? "l" : i == 3 ? "s" : "u";
    }
}
