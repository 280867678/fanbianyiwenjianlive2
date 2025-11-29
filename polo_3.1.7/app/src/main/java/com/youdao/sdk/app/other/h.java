package com.youdao.sdk.app.other;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.util.DisplayMetrics;
import com.bumptech.glide.manager.DefaultConnectivityMonitorFactory;
import e.x.a.a.j.p;
import e.x.a.b.f;

/* loaded from: classes2.dex */
public class h {
    public static volatile h p;

    /* renamed from: a  reason: collision with root package name */
    public String f7472a;

    /* renamed from: b  reason: collision with root package name */
    public String f7473b;

    /* renamed from: c  reason: collision with root package name */
    public String f7474c;

    /* renamed from: d  reason: collision with root package name */
    public String f7475d;

    /* renamed from: e  reason: collision with root package name */
    public String f7476e;

    /* renamed from: f  reason: collision with root package name */
    public String f7477f;

    /* renamed from: g  reason: collision with root package name */
    public final String f7478g = Build.MANUFACTURER;

    /* renamed from: h  reason: collision with root package name */
    public final String f7479h = Build.MODEL;

    /* renamed from: i  reason: collision with root package name */
    public final String f7480i = Build.PRODUCT;
    public final String j = "1.7.3";
    public final String k = "v1";
    public final String l;
    public final Context m;
    public final ConnectivityManager n;
    public final String o;

    /* loaded from: classes2.dex */
    public enum a {
        UNKNOWN(0),
        ETHERNET(1),
        WIFI(2),
        MOBILE(3);
        
        public final int mId;

        a(int i2) {
            this.mId = i2;
        }

        public static a fromAndroidNetworkType(int i2) {
            if (i2 != 0) {
                if (i2 == 1) {
                    return WIFI;
                }
                if (!(i2 == 2 || i2 == 3 || i2 == 4 || i2 == 5)) {
                    if (i2 != 9) {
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

    public h(Context context) {
        this.m = context.getApplicationContext();
        this.n = (ConnectivityManager) this.m.getSystemService("connectivity");
        String str = Build.VERSION.RELEASE;
        String str2 = Build.VERSION.SDK;
        this.l = d(this.m);
        this.o = c(this.m);
        TelephonyManager telephonyManager = (TelephonyManager) this.m.getSystemService("phone");
        this.f7472a = telephonyManager.getNetworkOperator();
        if (telephonyManager.getPhoneType() == 2 && telephonyManager.getSimState() == 5) {
            this.f7472a = telephonyManager.getSimOperator();
        }
        this.f7473b = telephonyManager.getNetworkCountryIso();
        try {
            this.f7474c = telephonyManager.getNetworkOperatorName();
        } catch (SecurityException unused) {
            this.f7474c = null;
        }
        this.f7475d = e(this.m);
        this.f7476e = Settings.Secure.getString(context.getContentResolver(), "android_id");
        this.f7477f = b(this.m);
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

    public static String b(Context context) {
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        return displayMetrics.widthPixels + "x" + displayMetrics.heightPixels;
    }

    public static String c(Context context) {
        try {
            return context.getPackageName();
        } catch (Exception unused) {
            f.a("Failed to retrieve PackageInfo#versionName.");
            return null;
        }
    }

    public static String d(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (Exception unused) {
            f.a("Failed to retrieve PackageInfo#versionName.");
            return null;
        }
    }

    public static String e(Context context) {
        String string = Settings.Secure.getString(context.getContentResolver(), "android_id");
        String a2 = string == null ? "" : p.a(string);
        return "sha:" + a2;
    }

    public String f() {
        return this.f7472a;
    }

    public String g() {
        return this.f7473b;
    }

    public String h() {
        return this.f7474c;
    }

    public String i() {
        return this.f7475d;
    }

    public String j() {
        return this.f7476e;
    }

    public String k() {
        return this.f7477f;
    }

    public String l() {
        return this.f7478g;
    }

    public String m() {
        return this.f7479h;
    }

    public String n() {
        return this.f7480i;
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
        int i2 = -1;
        if (this.m.checkCallingOrSelfPermission(DefaultConnectivityMonitorFactory.NETWORK_PERMISSION) == 0 && (activeNetworkInfo = this.n.getActiveNetworkInfo()) != null) {
            i2 = activeNetworkInfo.getType();
        }
        return a.fromAndroidNetworkType(i2);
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
        if (this.m.checkCallingOrSelfPermission(DefaultConnectivityMonitorFactory.NETWORK_PERMISSION) != 0) {
            return -1;
        }
        NetworkInfo activeNetworkInfo = this.n.getActiveNetworkInfo();
        if (a.fromAndroidNetworkType(activeNetworkInfo != null ? activeNetworkInfo.getType() : -1) == a.MOBILE) {
            return activeNetworkInfo.getSubtype();
        }
        return -1;
    }

    public String a() {
        int i2 = this.m.getResources().getConfiguration().orientation;
        return i2 == 1 ? "p" : i2 == 2 ? "l" : i2 == 3 ? "s" : "u";
    }
}
