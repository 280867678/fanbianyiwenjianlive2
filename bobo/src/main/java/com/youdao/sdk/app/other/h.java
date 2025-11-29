package com.youdao.sdk.app.other;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.util.DisplayMetrics;
import com.gg.ssp.video.a.x;
import com.youdao.sdk.common.YouDaoLog;
import com.youdao.sdk.common.YoudaoParams;

public class h {
    private static volatile h a;
    private String b;
    private String c;
    private String d;
    private String e;
    private String f;
    private String g;
    private final String h = Build.MANUFACTURER;
    private final String i = Build.MODEL;
    private final String j = Build.PRODUCT;
    private final String k = YoudaoParams.SDK_VERSION;
    private final String l = "v1";
    private final String m = d(this.p);
    private final String n = Build.VERSION.SDK;
    private final String o = Build.VERSION.RELEASE;
    private final Context p;
    private final ConnectivityManager q = ((ConnectivityManager) this.p.getSystemService("connectivity"));
    private final String r = c(this.p);

    public static h a(Context context) {
        h hVar = a;
        if (hVar == null) {
            synchronized (h.class) {
                hVar = a;
                if (hVar == null) {
                    hVar = new h(context);
                    a = hVar;
                }
            }
        }
        return hVar;
    }

    public enum a {
        UNKNOWN(0),
        ETHERNET(1),
        WIFI(2),
        MOBILE(3);
        
        private final int mId;

        private a(int i) {
            this.mId = i;
        }

        public String toString() {
            return Integer.toString(this.mId);
        }

        /* access modifiers changed from: private */
        public static a fromAndroidNetworkType(int i) {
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
    }

    private h(Context context) {
        this.p = context.getApplicationContext();
        TelephonyManager telephonyManager = (TelephonyManager) this.p.getSystemService("phone");
        this.b = telephonyManager.getNetworkOperator();
        if (telephonyManager.getPhoneType() == 2 && telephonyManager.getSimState() == 5) {
            this.b = telephonyManager.getSimOperator();
        }
        this.c = telephonyManager.getNetworkCountryIso();
        try {
            this.d = telephonyManager.getNetworkOperatorName();
        } catch (SecurityException unused) {
            this.d = null;
        }
        this.e = e(this.p);
        this.f = Settings.Secure.getString(context.getContentResolver(), "android_id");
        this.g = b(this.p);
    }

    private static String b(Context context) {
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        return displayMetrics.widthPixels + x.a + displayMetrics.heightPixels;
    }

    private static String c(Context context) {
        try {
            return context.getPackageName();
        } catch (Exception unused) {
            YouDaoLog.d("Failed to retrieve PackageInfo#versionName.");
            return null;
        }
    }

    private static String d(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (Exception unused) {
            YouDaoLog.d("Failed to retrieve PackageInfo#versionName.");
            return null;
        }
    }

    private static String e(Context context) {
        String str;
        String string = Settings.Secure.getString(context.getContentResolver(), "android_id");
        if (string == null) {
            str = "";
        } else {
            str = z.a(string);
        }
        return "sha:" + str;
    }

    public String a() {
        int i2 = this.p.getResources().getConfiguration().orientation;
        if (i2 == 1) {
            return "p";
        }
        if (i2 == 2) {
            return "l";
        }
        return i2 == 3 ? "s" : "u";
    }

    public a b() {
        NetworkInfo activeNetworkInfo;
        int i2 = -1;
        if (this.p.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") == 0 && (activeNetworkInfo = this.q.getActiveNetworkInfo()) != null) {
            i2 = activeNetworkInfo.getType();
        }
        return a.fromAndroidNetworkType(i2);
    }

    public String c() {
        try {
            TelephonyManager telephonyManager = (TelephonyManager) this.p.getSystemService("phone");
            return telephonyManager != null ? telephonyManager.getDeviceId() : "";
        } catch (SecurityException unused) {
            return "";
        }
    }

    public int d() {
        if (this.p.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") != 0) {
            return -1;
        }
        NetworkInfo activeNetworkInfo = this.q.getActiveNetworkInfo();
        if (a.fromAndroidNetworkType(activeNetworkInfo != null ? activeNetworkInfo.getType() : -1) == a.MOBILE) {
            return activeNetworkInfo.getSubtype();
        }
        return -1;
    }

    public float e() {
        return this.p.getResources().getDisplayMetrics().density;
    }

    public String f() {
        return this.b;
    }

    public String g() {
        return this.c;
    }

    public String h() {
        return this.d;
    }

    public String i() {
        return this.e;
    }

    public String j() {
        return this.f;
    }

    public String k() {
        return this.g;
    }

    public String l() {
        return this.h;
    }

    public String m() {
        return this.i;
    }

    public String n() {
        return this.j;
    }

    public String o() {
        return this.k;
    }

    public String p() {
        return this.l;
    }

    public String q() {
        return this.m;
    }

    public String r() {
        return this.r;
    }
}
