package com.youdao.sdk.app.other;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.util.DisplayMetrics;
import com.umeng.commonsdk.proguard.C16041ao;
import com.umeng.socialize.net.utils.C16443b;
import com.youdao.sdk.p449a.C17316h;
import com.youdao.sdk.p449a.C17318i;

/* renamed from: com.youdao.sdk.app.other.h */
/* loaded from: classes5.dex */
public class C17339h {

    /* renamed from: a */
    private static volatile C17339h f55120a;

    /* renamed from: b */
    private String f55121b;

    /* renamed from: c */
    private String f55122c;

    /* renamed from: d */
    private String f55123d;

    /* renamed from: e */
    private String f55124e;

    /* renamed from: f */
    private String f55125f;

    /* renamed from: g */
    private String f55126g;

    /* renamed from: m */
    private final String f55132m;

    /* renamed from: p */
    private final Context f55135p;

    /* renamed from: q */
    private final ConnectivityManager f55136q;

    /* renamed from: r */
    private final String f55137r;

    /* renamed from: h */
    private final String f55127h = Build.MANUFACTURER;

    /* renamed from: i */
    private final String f55128i = Build.MODEL;

    /* renamed from: j */
    private final String f55129j = Build.PRODUCT;

    /* renamed from: o */
    private final String f55134o = Build.VERSION.RELEASE;

    /* renamed from: n */
    private final String f55133n = Build.VERSION.SDK;

    /* renamed from: k */
    private final String f55130k = C17318i.f55061j;

    /* renamed from: l */
    private final String f55131l = "v1";

    /* renamed from: a */
    public static C17339h m18691a(Context context) {
        C17339h hVar = f55120a;
        if (hVar == null) {
            synchronized (C17339h.class) {
                hVar = f55120a;
                if (hVar == null) {
                    hVar = new C17339h(context);
                    f55120a = hVar;
                }
            }
        }
        return hVar;
    }

    /* renamed from: com.youdao.sdk.app.other.h$a */
    /* loaded from: classes5.dex */
    public enum EnumC17340a {
        UNKNOWN(0),
        ETHERNET(1),
        WIFI(2),
        MOBILE(3);
        
        private final int mId;

        EnumC17340a(int i) {
            this.mId = i;
        }

        @Override // java.lang.Enum
        public String toString() {
            return Integer.toString(this.mId);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public static EnumC17340a m18669a(int i) {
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

    private C17339h(Context context) {
        this.f55135p = context.getApplicationContext();
        this.f55136q = (ConnectivityManager) this.f55135p.getSystemService("connectivity");
        this.f55132m = m18685d(this.f55135p);
        this.f55137r = m18687c(this.f55135p);
        TelephonyManager telephonyManager = (TelephonyManager) this.f55135p.getSystemService("phone");
        this.f55121b = telephonyManager.getNetworkOperator();
        if (telephonyManager.getPhoneType() == 2 && telephonyManager.getSimState() == 5) {
            this.f55121b = telephonyManager.getSimOperator();
        }
        this.f55122c = telephonyManager.getNetworkCountryIso();
        try {
            this.f55123d = telephonyManager.getNetworkOperatorName();
        } catch (SecurityException unused) {
            this.f55123d = null;
        }
        this.f55124e = m18683e(this.f55135p);
        this.f55125f = Settings.Secure.getString(context.getContentResolver(), C16443b.f51489a);
        this.f55126g = m18689b(this.f55135p);
    }

    /* renamed from: b */
    private static String m18689b(Context context) {
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        return displayMetrics.widthPixels + "x" + displayMetrics.heightPixels;
    }

    /* renamed from: c */
    private static String m18687c(Context context) {
        try {
            return context.getPackageName();
        } catch (Exception unused) {
            C17316h.m18787c("Failed to retrieve PackageInfo#versionName.");
            return null;
        }
    }

    /* renamed from: d */
    private static String m18685d(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (Exception unused) {
            C17316h.m18787c("Failed to retrieve PackageInfo#versionName.");
            return null;
        }
    }

    /* renamed from: e */
    private static String m18683e(Context context) {
        String string = Settings.Secure.getString(context.getContentResolver(), C16443b.f51489a);
        String a = string == null ? "" : C17359z.m18617a(string);
        return "sha:" + a;
    }

    /* renamed from: a */
    public String m18692a() {
        int i = this.f55135p.getResources().getConfiguration().orientation;
        return i == 1 ? "p" : i == 2 ? "l" : i == 3 ? C16041ao.f49863ap : "u";
    }

    /* renamed from: b */
    public EnumC17340a m18690b() {
        NetworkInfo activeNetworkInfo;
        int i = -1;
        if (this.f55135p.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") == 0 && (activeNetworkInfo = this.f55136q.getActiveNetworkInfo()) != null) {
            i = activeNetworkInfo.getType();
        }
        return EnumC17340a.m18669a(i);
    }

    /* renamed from: c */
    public String m18688c() {
        try {
            TelephonyManager telephonyManager = (TelephonyManager) this.f55135p.getSystemService("phone");
            return telephonyManager != null ? telephonyManager.getDeviceId() : "";
        } catch (SecurityException unused) {
            return "";
        }
    }

    /* renamed from: d */
    public int m18686d() {
        if (this.f55135p.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") != 0) {
            return -1;
        }
        NetworkInfo activeNetworkInfo = this.f55136q.getActiveNetworkInfo();
        if (EnumC17340a.m18669a(activeNetworkInfo != null ? activeNetworkInfo.getType() : -1) == EnumC17340a.MOBILE) {
            return activeNetworkInfo.getSubtype();
        }
        return -1;
    }

    /* renamed from: e */
    public float m18684e() {
        return this.f55135p.getResources().getDisplayMetrics().density;
    }

    /* renamed from: f */
    public String m18682f() {
        return this.f55121b;
    }

    /* renamed from: g */
    public String m18681g() {
        return this.f55122c;
    }

    /* renamed from: h */
    public String m18680h() {
        return this.f55123d;
    }

    /* renamed from: i */
    public String m18679i() {
        return this.f55124e;
    }

    /* renamed from: j */
    public String m18678j() {
        return this.f55125f;
    }

    /* renamed from: k */
    public String m18677k() {
        return this.f55126g;
    }

    /* renamed from: l */
    public String m18676l() {
        return this.f55127h;
    }

    /* renamed from: m */
    public String m18675m() {
        return this.f55128i;
    }

    /* renamed from: n */
    public String m18674n() {
        return this.f55129j;
    }

    /* renamed from: o */
    public String m18673o() {
        return this.f55130k;
    }

    /* renamed from: p */
    public String m18672p() {
        return this.f55131l;
    }

    /* renamed from: q */
    public String m18671q() {
        return this.f55132m;
    }

    /* renamed from: r */
    public String m18670r() {
        return this.f55137r;
    }
}
