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
/* loaded from: classes10.dex */
public class C8939h {

    /* renamed from: a */
    private static volatile C8939h f4187a;

    /* renamed from: b */
    private String f4188b;

    /* renamed from: c */
    private String f4189c;

    /* renamed from: d */
    private String f4190d;

    /* renamed from: e */
    private String f4191e;

    /* renamed from: f */
    private String f4192f;

    /* renamed from: g */
    private String f4193g;

    /* renamed from: m */
    private final String f4199m;

    /* renamed from: p */
    private final Context f4202p;

    /* renamed from: q */
    private final ConnectivityManager f4203q;

    /* renamed from: r */
    private final String f4204r;

    /* renamed from: h */
    private final String f4194h = Build.MANUFACTURER;

    /* renamed from: i */
    private final String f4195i = Build.MODEL;

    /* renamed from: j */
    private final String f4196j = Build.PRODUCT;

    /* renamed from: o */
    private final String f4201o = Build.VERSION.RELEASE;

    /* renamed from: n */
    private final String f4200n = Build.VERSION.SDK;

    /* renamed from: k */
    private final String f4197k = YoudaoParams.SDK_VERSION;

    /* renamed from: l */
    private final String f4198l = "v1";

    /* renamed from: a */
    public static C8939h m211a(Context context) {
        C8939h hVar = f4187a;
        if (hVar == null) {
            synchronized (C8939h.class) {
                hVar = f4187a;
                if (hVar == null) {
                    hVar = new C8939h(context);
                    f4187a = hVar;
                }
            }
        }
        return hVar;
    }

    /* renamed from: com.youdao.sdk.app.other.h$a */
    /* loaded from: classes10.dex */
    public enum EnumC8940a {
        UNKNOWN(0),
        ETHERNET(1),
        WIFI(2),
        MOBILE(3);
        
        private final int mId;

        EnumC8940a(int i) {
            this.mId = i;
        }

        @Override // java.lang.Enum
        public String toString() {
            return Integer.toString(this.mId);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static EnumC8940a fromAndroidNetworkType(int i) {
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

    private C8939h(Context context) {
        this.f4202p = context.getApplicationContext();
        this.f4203q = (ConnectivityManager) this.f4202p.getSystemService("connectivity");
        this.f4199m = m205d(this.f4202p);
        this.f4204r = m207c(this.f4202p);
        TelephonyManager telephonyManager = (TelephonyManager) this.f4202p.getSystemService("phone");
        this.f4188b = telephonyManager.getNetworkOperator();
        if (telephonyManager.getPhoneType() == 2 && telephonyManager.getSimState() == 5) {
            this.f4188b = telephonyManager.getSimOperator();
        }
        this.f4189c = telephonyManager.getNetworkCountryIso();
        try {
            this.f4190d = telephonyManager.getNetworkOperatorName();
        } catch (SecurityException unused) {
            this.f4190d = null;
        }
        this.f4191e = m203e(this.f4202p);
        this.f4192f = Settings.Secure.getString(context.getContentResolver(), "android_id");
        this.f4193g = m209b(this.f4202p);
    }

    /* renamed from: b */
    private static String m209b(Context context) {
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        return displayMetrics.widthPixels + "x" + displayMetrics.heightPixels;
    }

    /* renamed from: c */
    private static String m207c(Context context) {
        try {
            return context.getPackageName();
        } catch (Exception unused) {
            YouDaoLog.m162d("Failed to retrieve PackageInfo#versionName.");
            return null;
        }
    }

    /* renamed from: d */
    private static String m205d(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (Exception unused) {
            YouDaoLog.m162d("Failed to retrieve PackageInfo#versionName.");
            return null;
        }
    }

    /* renamed from: e */
    private static String m203e(Context context) {
        String string = Settings.Secure.getString(context.getContentResolver(), "android_id");
        String a = string == null ? "" : C8959z.m165a(string);
        return "sha:" + a;
    }

    /* renamed from: a */
    public String m212a() {
        int i = this.f4202p.getResources().getConfiguration().orientation;
        return i == 1 ? "p" : i == 2 ? "l" : i == 3 ? "s" : "u";
    }

    /* renamed from: b */
    public EnumC8940a m210b() {
        NetworkInfo activeNetworkInfo;
        int i = -1;
        if (this.f4202p.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") == 0 && (activeNetworkInfo = this.f4203q.getActiveNetworkInfo()) != null) {
            i = activeNetworkInfo.getType();
        }
        return EnumC8940a.fromAndroidNetworkType(i);
    }

    /* renamed from: c */
    public String m208c() {
        try {
            TelephonyManager telephonyManager = (TelephonyManager) this.f4202p.getSystemService("phone");
            return telephonyManager != null ? telephonyManager.getDeviceId() : "";
        } catch (SecurityException unused) {
            return "";
        }
    }

    /* renamed from: d */
    public int m206d() {
        if (this.f4202p.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") != 0) {
            return -1;
        }
        NetworkInfo activeNetworkInfo = this.f4203q.getActiveNetworkInfo();
        if (EnumC8940a.fromAndroidNetworkType(activeNetworkInfo != null ? activeNetworkInfo.getType() : -1) == EnumC8940a.MOBILE) {
            return activeNetworkInfo.getSubtype();
        }
        return -1;
    }

    /* renamed from: e */
    public float m204e() {
        return this.f4202p.getResources().getDisplayMetrics().density;
    }

    /* renamed from: f */
    public String m202f() {
        return this.f4188b;
    }

    /* renamed from: g */
    public String m201g() {
        return this.f4189c;
    }

    /* renamed from: h */
    public String m200h() {
        return this.f4190d;
    }

    /* renamed from: i */
    public String m199i() {
        return this.f4191e;
    }

    /* renamed from: j */
    public String m198j() {
        return this.f4192f;
    }

    /* renamed from: k */
    public String m197k() {
        return this.f4193g;
    }

    /* renamed from: l */
    public String m196l() {
        return this.f4194h;
    }

    /* renamed from: m */
    public String m195m() {
        return this.f4195i;
    }

    /* renamed from: n */
    public String m194n() {
        return this.f4196j;
    }

    /* renamed from: o */
    public String m193o() {
        return this.f4197k;
    }

    /* renamed from: p */
    public String m192p() {
        return this.f4198l;
    }

    /* renamed from: q */
    public String m191q() {
        return this.f4199m;
    }

    /* renamed from: r */
    public String m190r() {
        return this.f4204r;
    }
}
