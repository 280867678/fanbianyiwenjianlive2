package com.youdao.sdk.app.other;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.util.DisplayMetrics;
import com.youdao.sdk.common.YouDaoLog;

/* renamed from: com.youdao.sdk.app.other.h */
public class C4827h {

    /* renamed from: a */
    private static volatile C4827h f2917a;

    /* renamed from: b */
    private String f2918b;

    /* renamed from: c */
    private String f2919c;

    /* renamed from: d */
    private String f2920d;

    /* renamed from: e */
    private String f2921e;

    /* renamed from: f */
    private String f2922f;

    /* renamed from: g */
    private String f2923g;

    /* renamed from: h */
    private final String f2924h = Build.MANUFACTURER;

    /* renamed from: i */
    private final String f2925i = Build.MODEL;

    /* renamed from: j */
    private final String f2926j = Build.PRODUCT;

    /* renamed from: k */
    private final String f2927k;

    /* renamed from: l */
    private final String f2928l;

    /* renamed from: m */
    private final String f2929m;

    /* renamed from: p */
    private final Context f2930p;

    /* renamed from: q */
    private final ConnectivityManager f2931q = ((ConnectivityManager) this.f2930p.getSystemService("connectivity"));

    /* renamed from: r */
    private final String f2932r;

    /* renamed from: a */
    public static C4827h m3167a(Context context) {
        C4827h hVar = f2917a;
        if (hVar == null) {
            synchronized (C4827h.class) {
                hVar = f2917a;
                if (hVar == null) {
                    hVar = new C4827h(context);
                    f2917a = hVar;
                }
            }
        }
        return hVar;
    }

    /* renamed from: com.youdao.sdk.app.other.h$a */
    public enum EnumC4828a {
        UNKNOWN(0),
        ETHERNET(1),
        WIFI(2),
        MOBILE(3);
        
        private final int mId;

        private EnumC4828a(int i) {
            this.mId = i;
        }

        public String toString() {
            return Integer.toString(this.mId);
        }

        /* access modifiers changed from: private */
        public static EnumC4828a fromAndroidNetworkType(int i) {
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

    private C4827h(Context context) {
        this.f2930p = context.getApplicationContext();
        String str = Build.VERSION.RELEASE;
        String str2 = Build.VERSION.SDK;
        this.f2927k = "1.7.3";
        this.f2928l = "v1";
        this.f2929m = m3170d(this.f2930p);
        this.f2932r = m3169c(this.f2930p);
        TelephonyManager telephonyManager = (TelephonyManager) this.f2930p.getSystemService("phone");
        this.f2918b = telephonyManager.getNetworkOperator();
        if (telephonyManager.getPhoneType() == 2 && telephonyManager.getSimState() == 5) {
            this.f2918b = telephonyManager.getSimOperator();
        }
        this.f2919c = telephonyManager.getNetworkCountryIso();
        try {
            this.f2920d = telephonyManager.getNetworkOperatorName();
        } catch (SecurityException unused) {
            this.f2920d = null;
        }
        this.f2921e = m3171e(this.f2930p);
        this.f2922f = Settings.Secure.getString(context.getContentResolver(), "android_id");
        this.f2923g = m3168b(this.f2930p);
    }

    /* renamed from: b */
    private static String m3168b(Context context) {
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        return displayMetrics.widthPixels + "x" + displayMetrics.heightPixels;
    }

    /* renamed from: c */
    private static String m3169c(Context context) {
        try {
            return context.getPackageName();
        } catch (Exception unused) {
            YouDaoLog.m3207d("Failed to retrieve PackageInfo#versionName.");
            return null;
        }
    }

    /* renamed from: d */
    private static String m3170d(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (Exception unused) {
            YouDaoLog.m3207d("Failed to retrieve PackageInfo#versionName.");
            return null;
        }
    }

    /* renamed from: e */
    private static String m3171e(Context context) {
        String str;
        String string = Settings.Secure.getString(context.getContentResolver(), "android_id");
        if (string == null) {
            str = "";
        } else {
            str = C4839z.m3206a(string);
        }
        return "sha:" + str;
    }

    /* renamed from: a */
    public String mo53219a() {
        int i = this.f2930p.getResources().getConfiguration().orientation;
        if (i == 1) {
            return "p";
        }
        if (i == 2) {
            return "l";
        }
        return i == 3 ? "s" : "u";
    }

    /* renamed from: b */
    public EnumC4828a mo53220b() {
        NetworkInfo activeNetworkInfo;
        int i = -1;
        if (this.f2930p.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") == 0 && (activeNetworkInfo = this.f2931q.getActiveNetworkInfo()) != null) {
            i = activeNetworkInfo.getType();
        }
        return EnumC4828a.fromAndroidNetworkType(i);
    }

    /* renamed from: c */
    public String mo53221c() {
        try {
            TelephonyManager telephonyManager = (TelephonyManager) this.f2930p.getSystemService("phone");
            return telephonyManager != null ? telephonyManager.getDeviceId() : "";
        } catch (SecurityException unused) {
            return "";
        }
    }

    /* renamed from: d */
    public int mo53222d() {
        if (this.f2930p.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") != 0) {
            return -1;
        }
        NetworkInfo activeNetworkInfo = this.f2931q.getActiveNetworkInfo();
        if (EnumC4828a.fromAndroidNetworkType(activeNetworkInfo != null ? activeNetworkInfo.getType() : -1) == EnumC4828a.MOBILE) {
            return activeNetworkInfo.getSubtype();
        }
        return -1;
    }

    /* renamed from: e */
    public float mo53223e() {
        return this.f2930p.getResources().getDisplayMetrics().density;
    }

    /* renamed from: f */
    public String mo53224f() {
        return this.f2918b;
    }

    /* renamed from: g */
    public String mo53225g() {
        return this.f2919c;
    }

    /* renamed from: h */
    public String mo53226h() {
        return this.f2920d;
    }

    /* renamed from: i */
    public String mo53227i() {
        return this.f2921e;
    }

    /* renamed from: j */
    public String mo53228j() {
        return this.f2922f;
    }

    /* renamed from: k */
    public String mo53229k() {
        return this.f2923g;
    }

    /* renamed from: l */
    public String mo53230l() {
        return this.f2924h;
    }

    /* renamed from: m */
    public String mo53231m() {
        return this.f2925i;
    }

    /* renamed from: n */
    public String mo53232n() {
        return this.f2926j;
    }

    /* renamed from: o */
    public String mo53233o() {
        return this.f2927k;
    }

    /* renamed from: p */
    public String mo53234p() {
        return this.f2928l;
    }

    /* renamed from: q */
    public String mo53235q() {
        return this.f2929m;
    }

    /* renamed from: r */
    public String mo53236r() {
        return this.f2932r;
    }
}
