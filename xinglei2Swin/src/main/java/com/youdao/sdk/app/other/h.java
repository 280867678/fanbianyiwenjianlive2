package com.youdao.sdk.app.other;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Build.VERSION;
import android.provider.Settings.Secure;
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
    private final String n = VERSION.SDK;
    private final String o = VERSION.RELEASE;
    private final Context p;
    private final ConnectivityManager q = ((ConnectivityManager) this.p.getSystemService("connectivity"));
    private final String r = c(this.p);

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

        private static a fromAndroidNetworkType(int i) {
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

    private h(android.content.Context r4) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r3 = this;
        r3.<init>();
        r0 = r4.getApplicationContext();
        r3.p = r0;
        r0 = r3.p;
        r1 = "connectivity";
        r0 = r0.getSystemService(r1);
        r0 = (android.net.ConnectivityManager) r0;
        r3.q = r0;
        r0 = android.os.Build.MANUFACTURER;
        r3.h = r0;
        r0 = android.os.Build.MODEL;
        r3.i = r0;
        r0 = android.os.Build.PRODUCT;
        r3.j = r0;
        r0 = android.os.Build.VERSION.RELEASE;
        r3.o = r0;
        r0 = android.os.Build.VERSION.SDK;
        r3.n = r0;
        r0 = "1.7.3";
        r3.k = r0;
        r0 = "v1";
        r3.l = r0;
        r0 = r3.p;
        r0 = d(r0);
        r3.m = r0;
        r0 = r3.p;
        r0 = c(r0);
        r3.r = r0;
        r0 = r3.p;
        r1 = "phone";
        r0 = r0.getSystemService(r1);
        r0 = (android.telephony.TelephonyManager) r0;
        r1 = r0.getNetworkOperator();
        r3.b = r1;
        r1 = r0.getPhoneType();
        r2 = 2;
        if (r1 != r2) goto L_0x0065;
    L_0x0058:
        r1 = r0.getSimState();
        r2 = 5;
        if (r1 != r2) goto L_0x0065;
    L_0x005f:
        r1 = r0.getSimOperator();
        r3.b = r1;
    L_0x0065:
        r1 = r0.getNetworkCountryIso();
        r3.c = r1;
        r0 = r0.getNetworkOperatorName();	 Catch:{ SecurityException -> 0x0072 }
        r3.d = r0;	 Catch:{ SecurityException -> 0x0072 }
        goto L_0x0075;
    L_0x0072:
        r0 = 0;
        r3.d = r0;
    L_0x0075:
        r0 = r3.p;
        r0 = e(r0);
        r3.e = r0;
        r4 = r4.getContentResolver();
        r0 = "android_id";
        r4 = android.provider.Settings.Secure.getString(r4, r0);
        r3.f = r4;
        r4 = r3.p;
        r4 = b(r4);
        r3.g = r4;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.youdao.sdk.app.other.h.<init>(android.content.Context):void");
    }

    private static String b(Context context) {
        context = context.getResources().getDisplayMetrics();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(context.widthPixels);
        stringBuilder.append("x");
        stringBuilder.append(context.heightPixels);
        return stringBuilder.toString();
    }

    private static java.lang.String c(android.content.Context r0) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = r0.getPackageName();	 Catch:{ Exception -> 0x0005 }
        return r0;
    L_0x0005:
        r0 = "Failed to retrieve PackageInfo#versionName.";
        com.youdao.sdk.common.YouDaoLog.d(r0);
        r0 = 0;
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.youdao.sdk.app.other.h.c(android.content.Context):java.lang.String");
    }

    private static java.lang.String d(android.content.Context r2) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = r2.getPackageName();	 Catch:{ Exception -> 0x0010 }
        r2 = r2.getPackageManager();	 Catch:{ Exception -> 0x0010 }
        r1 = 0;	 Catch:{ Exception -> 0x0010 }
        r2 = r2.getPackageInfo(r0, r1);	 Catch:{ Exception -> 0x0010 }
        r2 = r2.versionName;	 Catch:{ Exception -> 0x0010 }
        return r2;
    L_0x0010:
        r2 = "Failed to retrieve PackageInfo#versionName.";
        com.youdao.sdk.common.YouDaoLog.d(r2);
        r2 = 0;
        return r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.youdao.sdk.app.other.h.d(android.content.Context):java.lang.String");
    }

    private static String e(Context context) {
        context = Secure.getString(context.getContentResolver(), "android_id");
        if (context == null) {
            context = "";
        } else {
            context = z.a(context);
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("sha:");
        stringBuilder.append(context);
        return stringBuilder.toString();
    }

    public String a() {
        int i = this.p.getResources().getConfiguration().orientation;
        if (i == 1) {
            return "p";
        }
        if (i == 2) {
            return "l";
        }
        return i == 3 ? "s" : "u";
    }

    public a b() {
        int i = -1;
        if (this.p.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") == 0) {
            NetworkInfo activeNetworkInfo = this.q.getActiveNetworkInfo();
            if (activeNetworkInfo != null) {
                i = activeNetworkInfo.getType();
            }
        }
        return a.fromAndroidNetworkType(i);
    }

    public java.lang.String c() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r2 = this;
        r0 = r2.p;	 Catch:{ SecurityException -> 0x0011 }
        r1 = "phone";	 Catch:{ SecurityException -> 0x0011 }
        r0 = r0.getSystemService(r1);	 Catch:{ SecurityException -> 0x0011 }
        r0 = (android.telephony.TelephonyManager) r0;	 Catch:{ SecurityException -> 0x0011 }
        if (r0 == 0) goto L_0x0011;	 Catch:{ SecurityException -> 0x0011 }
    L_0x000c:
        r0 = r0.getDeviceId();	 Catch:{ SecurityException -> 0x0011 }
        return r0;
    L_0x0011:
        r0 = "";
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.youdao.sdk.app.other.h.c():java.lang.String");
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
