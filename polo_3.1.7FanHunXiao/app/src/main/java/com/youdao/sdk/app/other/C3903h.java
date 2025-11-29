package com.youdao.sdk.app.other;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.util.DisplayMetrics;
import com.bumptech.glide.manager.DefaultConnectivityMonitorFactory;
import p067e.p475x.p476a.p477a.p478j.C6131p;
import p067e.p475x.p476a.p479b.C6137f;

/* renamed from: com.youdao.sdk.app.other.h */
/* loaded from: classes2.dex */
public class C3903h {

    /* renamed from: p */
    public static volatile C3903h f11668p;

    /* renamed from: a */
    public String f11669a;

    /* renamed from: b */
    public String f11670b;

    /* renamed from: c */
    public String f11671c;

    /* renamed from: d */
    public String f11672d;

    /* renamed from: e */
    public String f11673e;

    /* renamed from: f */
    public String f11674f;

    /* renamed from: g */
    public final String f11675g = Build.MANUFACTURER;

    /* renamed from: h */
    public final String f11676h = Build.MODEL;

    /* renamed from: i */
    public final String f11677i = Build.PRODUCT;

    /* renamed from: j */
    public final String f11678j = "1.7.3";

    /* renamed from: k */
    public final String f11679k = "v1";

    /* renamed from: l */
    public final String f11680l;

    /* renamed from: m */
    public final Context f11681m;

    /* renamed from: n */
    public final ConnectivityManager f11682n;

    /* renamed from: o */
    public final String f11683o;

    /* renamed from: com.youdao.sdk.app.other.h$a */
    /* loaded from: classes2.dex */
    public enum EnumC3904a {
        UNKNOWN(0),
        ETHERNET(1),
        WIFI(2),
        MOBILE(3);
        
        public final int mId;

        EnumC3904a(int i) {
            this.mId = i;
        }

        public static EnumC3904a fromAndroidNetworkType(int i) {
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

    public C3903h(Context context) {
        this.f11681m = context.getApplicationContext();
        this.f11682n = (ConnectivityManager) this.f11681m.getSystemService("connectivity");
        String str = Build.VERSION.RELEASE;
        String str2 = Build.VERSION.SDK;
        this.f11680l = m11088d(this.f11681m);
        this.f11683o = m11090c(this.f11681m);
        TelephonyManager telephonyManager = (TelephonyManager) this.f11681m.getSystemService("phone");
        this.f11669a = telephonyManager.getNetworkOperator();
        if (telephonyManager.getPhoneType() == 2 && telephonyManager.getSimState() == 5) {
            this.f11669a = telephonyManager.getSimOperator();
        }
        this.f11670b = telephonyManager.getNetworkCountryIso();
        try {
            this.f11671c = telephonyManager.getNetworkOperatorName();
        } catch (SecurityException unused) {
            this.f11671c = null;
        }
        this.f11672d = m11086e(this.f11681m);
        this.f11673e = Settings.Secure.getString(context.getContentResolver(), "android_id");
        this.f11674f = m11092b(this.f11681m);
    }

    /* renamed from: a */
    public static C3903h m11094a(Context context) {
        C3903h hVar = f11668p;
        if (hVar == null) {
            synchronized (C3903h.class) {
                hVar = f11668p;
                if (hVar == null) {
                    hVar = new C3903h(context);
                    f11668p = hVar;
                }
            }
        }
        return hVar;
    }

    /* renamed from: b */
    public static String m11092b(Context context) {
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        return displayMetrics.widthPixels + "x" + displayMetrics.heightPixels;
    }

    /* renamed from: c */
    public static String m11090c(Context context) {
        try {
            return context.getPackageName();
        } catch (Exception unused) {
            C6137f.m728a("Failed to retrieve PackageInfo#versionName.");
            return null;
        }
    }

    /* renamed from: d */
    public static String m11088d(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (Exception unused) {
            C6137f.m728a("Failed to retrieve PackageInfo#versionName.");
            return null;
        }
    }

    /* renamed from: e */
    public static String m11086e(Context context) {
        String string = Settings.Secure.getString(context.getContentResolver(), "android_id");
        String a = string == null ? "" : C6131p.m738a(string);
        return "sha:" + a;
    }

    /* renamed from: f */
    public String m11085f() {
        return this.f11669a;
    }

    /* renamed from: g */
    public String m11084g() {
        return this.f11670b;
    }

    /* renamed from: h */
    public String m11083h() {
        return this.f11671c;
    }

    /* renamed from: i */
    public String m11082i() {
        return this.f11672d;
    }

    /* renamed from: j */
    public String m11081j() {
        return this.f11673e;
    }

    /* renamed from: k */
    public String m11080k() {
        return this.f11674f;
    }

    /* renamed from: l */
    public String m11079l() {
        return this.f11675g;
    }

    /* renamed from: m */
    public String m11078m() {
        return this.f11676h;
    }

    /* renamed from: n */
    public String m11077n() {
        return this.f11677i;
    }

    /* renamed from: o */
    public String m11076o() {
        return this.f11678j;
    }

    /* renamed from: p */
    public String m11075p() {
        return this.f11679k;
    }

    /* renamed from: q */
    public String m11074q() {
        return this.f11680l;
    }

    /* renamed from: r */
    public String m11073r() {
        return this.f11683o;
    }

    /* renamed from: b */
    public EnumC3904a m11093b() {
        NetworkInfo activeNetworkInfo;
        int i = -1;
        if (this.f11681m.checkCallingOrSelfPermission(DefaultConnectivityMonitorFactory.NETWORK_PERMISSION) == 0 && (activeNetworkInfo = this.f11682n.getActiveNetworkInfo()) != null) {
            i = activeNetworkInfo.getType();
        }
        return EnumC3904a.fromAndroidNetworkType(i);
    }

    /* renamed from: c */
    public String m11091c() {
        try {
            TelephonyManager telephonyManager = (TelephonyManager) this.f11681m.getSystemService("phone");
            return telephonyManager != null ? telephonyManager.getDeviceId() : "";
        } catch (SecurityException unused) {
            return "";
        }
    }

    /* renamed from: e */
    public float m11087e() {
        return this.f11681m.getResources().getDisplayMetrics().density;
    }

    /* renamed from: d */
    public int m11089d() {
        if (this.f11681m.checkCallingOrSelfPermission(DefaultConnectivityMonitorFactory.NETWORK_PERMISSION) != 0) {
            return -1;
        }
        NetworkInfo activeNetworkInfo = this.f11682n.getActiveNetworkInfo();
        if (EnumC3904a.fromAndroidNetworkType(activeNetworkInfo != null ? activeNetworkInfo.getType() : -1) == EnumC3904a.MOBILE) {
            return activeNetworkInfo.getSubtype();
        }
        return -1;
    }

    /* renamed from: a */
    public String m11095a() {
        int i = this.f11681m.getResources().getConfiguration().orientation;
        return i == 1 ? "p" : i == 2 ? "l" : i == 3 ? "s" : "u";
    }
}
