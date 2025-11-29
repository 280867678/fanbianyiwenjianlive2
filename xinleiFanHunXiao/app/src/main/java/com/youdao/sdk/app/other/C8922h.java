package com.youdao.sdk.app.other;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.util.DisplayMetrics;
import com.youdao.sdk.common.YouDaoLog;
import com.youdao.sdk.common.YoudaoParams;

/* renamed from: com.youdao.sdk.app.other.h */
/* loaded from: classes14.dex */
public class C8922h {

    /* renamed from: a */
    private static volatile C8922h f4184a;

    /* renamed from: b */
    private String f4185b;

    /* renamed from: c */
    private String f4186c;

    /* renamed from: d */
    private String f4187d;

    /* renamed from: e */
    private String f4188e;

    /* renamed from: f */
    private String f4189f;

    /* renamed from: g */
    private String f4190g;

    /* renamed from: m */
    private final String f4196m;

    /* renamed from: p */
    private final Context f4199p;

    /* renamed from: q */
    private final ConnectivityManager f4200q;

    /* renamed from: r */
    private final String f4201r;

    /* renamed from: h */
    private final String f4191h = Build.MANUFACTURER;

    /* renamed from: i */
    private final String f4192i = Build.MODEL;

    /* renamed from: j */
    private final String f4193j = Build.PRODUCT;

    /* renamed from: o */
    private final String f4198o = Build.VERSION.RELEASE;

    /* renamed from: n */
    private final String f4197n = Build.VERSION.SDK;

    /* renamed from: k */
    private final String f4194k = YoudaoParams.SDK_VERSION;

    /* renamed from: l */
    private final String f4195l = "v1";

    /* renamed from: a */
    public static C8922h m338a(Context context) {
        C8922h hVar = f4184a;
        if (hVar == null) {
            synchronized (C8922h.class) {
                hVar = f4184a;
                if (hVar == null) {
                    hVar = new C8922h(context);
                    f4184a = hVar;
                }
            }
        }
        return hVar;
    }

    /* renamed from: com.youdao.sdk.app.other.h$a */
    /* loaded from: classes14.dex */
    public enum EnumC8923a {
        UNKNOWN(0),
        ETHERNET(1),
        WIFI(2),
        MOBILE(3);
        
        private final int mId;

        EnumC8923a(int i) {
            this.mId = i;
        }

        @Override // java.lang.Enum
        public String toString() {
            return Integer.toString(this.mId);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static EnumC8923a fromAndroidNetworkType(int i) {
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

    private C8922h(Context context) {
        this.f4199p = context.getApplicationContext();
        this.f4200q = (ConnectivityManager) this.f4199p.getSystemService("connectivity");
        this.f4196m = m332d(this.f4199p);
        this.f4201r = m334c(this.f4199p);
        TelephonyManager telephonyManager = (TelephonyManager) this.f4199p.getSystemService("phone");
        this.f4185b = telephonyManager.getNetworkOperator();
        if (telephonyManager.getPhoneType() == 2 && telephonyManager.getSimState() == 5) {
            this.f4185b = telephonyManager.getSimOperator();
        }
        this.f4186c = telephonyManager.getNetworkCountryIso();
        try {
            this.f4187d = telephonyManager.getNetworkOperatorName();
        } catch (SecurityException unused) {
            this.f4187d = null;
        }
        this.f4188e = m330e(this.f4199p);
        this.f4189f = Settings.Secure.getString(context.getContentResolver(), "android_id");
        this.f4190g = m336b(this.f4199p);
    }

    /* renamed from: b */
    private static String m336b(Context context) {
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        return displayMetrics.widthPixels + "x" + displayMetrics.heightPixels;
    }

    /* renamed from: c */
    private static String m334c(Context context) {
        try {
            return context.getPackageName();
        } catch (Exception unused) {
            YouDaoLog.m289d("Failed to retrieve PackageInfo#versionName.");
            return null;
        }
    }

    /* renamed from: d */
    private static String m332d(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (Exception unused) {
            YouDaoLog.m289d("Failed to retrieve PackageInfo#versionName.");
            return null;
        }
    }

    /* renamed from: e */
    private static String m330e(Context context) {
        String string = Settings.Secure.getString(context.getContentResolver(), "android_id");
        String a = string == null ? "" : C8942z.m292a(string);
        return "sha:" + a;
    }

    /* renamed from: a */
    public String m339a() {
        int i = this.f4199p.getResources().getConfiguration().orientation;
        return i == 1 ? "p" : i == 2 ? "l" : i == 3 ? "s" : "u";
    }

    /* renamed from: b */
    public EnumC8923a m337b() {
        NetworkInfo activeNetworkInfo;
        int i = -1;
        if (this.f4199p.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") == 0 && (activeNetworkInfo = this.f4200q.getActiveNetworkInfo()) != null) {
            i = activeNetworkInfo.getType();
        }
        return EnumC8923a.fromAndroidNetworkType(i);
    }

    /* renamed from: c */
    public String m335c() {
        try {
            TelephonyManager telephonyManager = (TelephonyManager) this.f4199p.getSystemService("phone");
            return telephonyManager != null ? telephonyManager.getDeviceId() : "";
        } catch (SecurityException unused) {
            return "";
        }
    }

    /* renamed from: d */
    public int m333d() {
        if (this.f4199p.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") != 0) {
            return -1;
        }
        NetworkInfo activeNetworkInfo = this.f4200q.getActiveNetworkInfo();
        if (EnumC8923a.fromAndroidNetworkType(activeNetworkInfo != null ? activeNetworkInfo.getType() : -1) == EnumC8923a.MOBILE) {
            return activeNetworkInfo.getSubtype();
        }
        return -1;
    }

    /* renamed from: e */
    public float m331e() {
        return this.f4199p.getResources().getDisplayMetrics().density;
    }

    /* renamed from: f */
    public String m329f() {
        return this.f4185b;
    }

    /* renamed from: g */
    public String m328g() {
        return this.f4186c;
    }

    /* renamed from: h */
    public String m327h() {
        return this.f4187d;
    }

    /* renamed from: i */
    public String m326i() {
        return this.f4188e;
    }

    /* renamed from: j */
    public String m325j() {
        return this.f4189f;
    }

    /* renamed from: k */
    public String m324k() {
        return this.f4190g;
    }

    /* renamed from: l */
    public String m323l() {
        return this.f4191h;
    }

    /* renamed from: m */
    public String m322m() {
        return this.f4192i;
    }

    /* renamed from: n */
    public String m321n() {
        return this.f4193j;
    }

    /* renamed from: o */
    public String m320o() {
        return this.f4194k;
    }

    /* renamed from: p */
    public String m319p() {
        return this.f4195l;
    }

    /* renamed from: q */
    public String m318q() {
        return this.f4196m;
    }

    /* renamed from: r */
    public String m317r() {
        return this.f4201r;
    }
}
