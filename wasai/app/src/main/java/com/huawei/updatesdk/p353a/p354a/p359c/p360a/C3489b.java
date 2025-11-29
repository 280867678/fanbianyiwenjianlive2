package com.huawei.updatesdk.p353a.p354a.p359c.p360a;

import android.content.Context;
import android.content.pm.FeatureInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.LocaleList;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import com.amap.api.maps.AMap;
import com.huawei.updatesdk.p353a.p354a.p356b.p357a.p358a.C3484a;
import com.huawei.updatesdk.p353a.p354a.p359c.C3499c;
import com.huawei.updatesdk.p353a.p354a.p359c.C3501e;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* renamed from: com.huawei.updatesdk.a.a.c.a.b */
/* loaded from: classes.dex */
public class C3489b {

    /* renamed from: a */
    private static C3489b f16416a = new C3489b();

    /* renamed from: d */
    private static String f16417d = null;

    /* renamed from: b */
    private int f16418b;

    /* renamed from: c */
    private int f16419c;

    private C3489b() {
        this.f16418b = 0;
        this.f16419c = 0;
        int a = m7764a("ro.maple.enable", 0);
        int a2 = m7764a("persist.mygote.disable", 0);
        if (a == 1 && a2 != 1) {
            this.f16418b = 1;
        }
        this.f16419c = m7764a("ro.build.version.ark", 0);
    }

    /* renamed from: a */
    public static int m7764a(String str, int i) {
        try {
            return ((Integer) Class.forName("android.os.SystemProperties").getMethod("getInt", String.class, Integer.TYPE).invoke(null, str, Integer.valueOf(i))).intValue();
        } catch (Throwable th) {
            C3484a.m7780a("DeviceUtil", "Exception while getting system property: ", th);
            return i;
        }
    }

    /* renamed from: a */
    public static String m7767a() {
        try {
            Object obj = Class.forName("com.huawei.system.BuildEx").getField("DISPLAY").get(null);
            return obj == null ? Build.DISPLAY : obj.toString();
        } catch (ClassNotFoundException unused) {
            return Build.DISPLAY;
        } catch (IllegalAccessException unused2) {
            return Build.DISPLAY;
        } catch (NoSuchFieldException unused3) {
            return Build.DISPLAY;
        } catch (Throwable unused4) {
            return Build.DISPLAY;
        }
    }

    /* renamed from: a */
    public static String m7766a(Context context) {
        DisplayMetrics j = m7745j(context);
        return j != null ? String.valueOf(j.densityDpi) : "";
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0073  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String m7765a(android.content.Context r4, java.lang.String r5) {
        /*
            com.huawei.updatesdk.service.otaupdate.j r0 = com.huawei.updatesdk.service.otaupdate.C3594j.m7339a()
            java.lang.String r0 = r0.m7334c()
            boolean r1 = android.text.TextUtils.isEmpty(r0)
            if (r1 == 0) goto L_0x000f
            return r5
        L_0x000f:
            r1 = 0
            com.huawei.hms.framework.network.grs.GrsBaseInfo r2 = new com.huawei.hms.framework.network.grs.GrsBaseInfo     // Catch: Throwable -> 0x0026, Exception -> 0x0038, NoSuchMethodError -> 0x004a
            r2.<init>()     // Catch: Throwable -> 0x0026, Exception -> 0x0038, NoSuchMethodError -> 0x004a
            r2.setSerCountry(r0)     // Catch: Throwable -> 0x0026, Exception -> 0x0038, NoSuchMethodError -> 0x004a
            com.huawei.hms.framework.network.grs.GrsClient r0 = new com.huawei.hms.framework.network.grs.GrsClient     // Catch: Throwable -> 0x0026, Exception -> 0x0038, NoSuchMethodError -> 0x004a
            r0.<init>(r4, r2)     // Catch: Throwable -> 0x0026, Exception -> 0x0038, NoSuchMethodError -> 0x004a
            java.lang.String r4 = "com.huawei.updatesdk"
            java.lang.String r2 = "ROOT"
            java.lang.String r1 = r0.synGetGrsUrl(r4, r2)     // Catch: Throwable -> 0x0026, Exception -> 0x0038, NoSuchMethodError -> 0x004a
            goto L_0x0065
        L_0x0026:
            r4 = move-exception
            java.lang.String r0 = "DeviceUtil"
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "UpdateSDK Get url from GRS_SDK error: "
            r2.append(r3)
            java.lang.String r4 = r4.toString()
            goto L_0x005b
        L_0x0038:
            r4 = move-exception
            java.lang.String r0 = "DeviceUtil"
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "UpdateSDK Get url from GRS_SDK error: "
            r2.append(r3)
            java.lang.String r4 = r4.toString()
            goto L_0x005b
        L_0x004a:
            r4 = move-exception
            java.lang.String r0 = "DeviceUtil"
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "UpdateSDK Get url from GRS_SDK error: "
            r2.append(r3)
            java.lang.String r4 = r4.toString()
        L_0x005b:
            r2.append(r4)
            java.lang.String r4 = r2.toString()
            android.util.Log.w(r0, r4)
        L_0x0065:
            boolean r4 = android.text.TextUtils.isEmpty(r1)
            if (r4 == 0) goto L_0x0073
            java.lang.String r4 = "DeviceUtil"
            java.lang.String r0 = "UpdateSDK Get url is default url"
            android.util.Log.i(r4, r0)
            return r5
        L_0x0073:
            java.lang.String r4 = "DeviceUtil"
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r0 = "UpdateSDK Get url from GRS_SDK Success!"
            r5.append(r0)
            r5.append(r1)
            java.lang.String r5 = r5.toString()
            android.util.Log.i(r4, r5)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.updatesdk.p353a.p354a.p359c.p360a.C3489b.m7765a(android.content.Context, java.lang.String):java.lang.String");
    }

    /* renamed from: a */
    public static String m7763a(String str, String str2) {
        try {
            return (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class, String.class).invoke(null, str, str2);
        } catch (Throwable th) {
            C3484a.m7780a("DeviceUtil", "Exception while getting system property: ", th);
            return str2;
        }
    }

    /* renamed from: a */
    public static List<String> m7761a(List<String> list, String[] strArr) {
        ArrayList arrayList = new ArrayList();
        for (String str : list) {
            if (!m7762a(str, strArr)) {
                arrayList.add(str);
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    static boolean m7762a(String str, String[] strArr) {
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        for (String str2 : strArr) {
            if (str2.startsWith("config.")) {
                i = 1;
            } else if (!str2.contains(".config.")) {
                i2++;
            }
            if (str2.endsWith("config." + str)) {
                i3++;
            }
        }
        return i + i2 == i3;
    }

    /* renamed from: b */
    public static String m7760b() {
        String str = AMap.ENGLISH;
        String str2 = "";
        String str3 = "US";
        Locale locale = Locale.getDefault();
        if (locale != null) {
            str = locale.getLanguage();
            if (Build.VERSION.SDK_INT >= 21) {
                str2 = locale.getScript();
            }
            str3 = locale.getCountry();
        }
        if (TextUtils.isEmpty(str2)) {
            return str + "_" + str3;
        }
        return str + "_" + str2 + "_" + str3;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static String m7759b(Context context) {
        if (f16417d == null) {
            f16417d = C3501e.m7704a(m7744k(context), ",");
        }
        return f16417d;
    }

    /* renamed from: c */
    public static List<String> m7757c(Context context) {
        ArrayList arrayList = new ArrayList();
        if (Build.VERSION.SDK_INT >= 24) {
            LocaleList locales = context.getResources().getConfiguration().getLocales();
            for (int i = 0; i < locales.size(); i++) {
                String language = locales.get(i).getLanguage();
                if (!TextUtils.isEmpty(language) && !arrayList.contains(language)) {
                    arrayList.add(language);
                }
            }
        } else {
            arrayList.add(context.getResources().getConfiguration().locale.getLanguage());
        }
        return arrayList;
    }

    /* renamed from: c */
    public static String[] m7758c() {
        return Build.VERSION.SDK_INT >= 21 ? Build.SUPPORTED_ABIS == null ? new String[0] : Build.SUPPORTED_ABIS : new String[]{Build.CPU_ABI};
    }

    /* renamed from: d */
    public static int m7756d() {
        StringBuilder sb;
        String str;
        String str2;
        try {
            Class<?> cls = Class.forName("android.os.UserHandle");
            Object invoke = cls.getMethod("myUserId", new Class[0]).invoke(cls, new Object[0]);
            if (invoke instanceof Integer) {
                return ((Integer) invoke).intValue();
            }
            return 0;
        } catch (ClassNotFoundException e) {
            str = "DeviceUtil";
            sb = new StringBuilder();
            sb.append("get current uid ClassNotFoundException! ");
            str2 = e.toString();
            sb.append(str2);
            C3484a.m7777d(str, sb.toString());
            return 0;
        } catch (IllegalAccessException e2) {
            str = "DeviceUtil";
            sb = new StringBuilder();
            sb.append("get current uid IllegalAccessException! ");
            str2 = e2.toString();
            sb.append(str2);
            C3484a.m7777d(str, sb.toString());
            return 0;
        } catch (IllegalArgumentException e3) {
            str = "DeviceUtil";
            sb = new StringBuilder();
            sb.append("get current uid IllegalArgumentException! ");
            str2 = e3.toString();
            sb.append(str2);
            C3484a.m7777d(str, sb.toString());
            return 0;
        } catch (NoSuchMethodException e4) {
            str = "DeviceUtil";
            sb = new StringBuilder();
            sb.append("get current uid NoSuchMethodException! ");
            str2 = e4.toString();
            sb.append(str2);
            C3484a.m7777d(str, sb.toString());
            return 0;
        } catch (InvocationTargetException e5) {
            str = "DeviceUtil";
            sb = new StringBuilder();
            sb.append("get current uid InvocationTargetException! ");
            str2 = e5.toString();
            sb.append(str2);
            C3484a.m7777d(str, sb.toString());
            return 0;
        } catch (Exception e6) {
            str = "DeviceUtil";
            sb = new StringBuilder();
            sb.append("get current uid IllegalAccessException! ");
            str2 = e6.toString();
            sb.append(str2);
            C3484a.m7777d(str, sb.toString());
            return 0;
        } catch (Throwable th) {
            str = "DeviceUtil";
            sb = new StringBuilder();
            sb.append("get current uid IllegalAccessException! ");
            str2 = th.toString();
            sb.append(str2);
            C3484a.m7777d(str, sb.toString());
            return 0;
        }
    }

    /* renamed from: d */
    public static String m7755d(Context context) {
        DisplayMetrics j = m7745j(context);
        if (j == null) {
            return "";
        }
        String valueOf = String.valueOf(j.widthPixels);
        String valueOf2 = String.valueOf(j.heightPixels);
        return valueOf + "_" + valueOf2;
    }

    /* renamed from: e */
    public static String m7754e() {
        return Build.VERSION.RELEASE.trim();
    }

    /* renamed from: e */
    public static boolean m7753e(Context context) {
        PackageManager packageManager = context.getPackageManager();
        try {
            packageManager.getPackageInfo("com.google.android.gsf.login", 16);
            packageManager.getPackageInfo("com.google.android.gsf", 16);
            return (packageManager.getPackageInfo("com.google.android.gms", 16).applicationInfo.flags & 1) != 0;
        } catch (Exception e) {
            C3484a.m7777d("DeviceUtil", e.getMessage());
            return false;
        }
    }

    /* renamed from: f */
    public static int m7751f(Context context) {
        try {
            return Integer.parseInt(context.getPackageManager().getPackageInfo(context.getPackageName(), 16).versionCode + "");
        } catch (Exception unused) {
            return 1;
        }
    }

    /* renamed from: f */
    public static C3489b m7752f() {
        return f16416a;
    }

    /* renamed from: g */
    public static String m7749g(Context context) {
        try {
            return context.getPackageManager().getPackageInfo("com.huawei.appmarket", 16).versionName + "";
        } catch (Exception unused) {
            return "";
        }
    }

    /* renamed from: h */
    public static String m7747h(Context context) {
        String g = m7749g(context);
        int i = 0;
        int i2 = 0;
        while (i < g.length() && i2 < 3) {
            if (g.charAt(i) == '.') {
                i2++;
            }
            i++;
        }
        return 3 == i2 ? g.substring(0, i - 1) : g;
    }

    /* renamed from: i */
    public static String m7746i(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 16).versionName + "";
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: j */
    private static DisplayMetrics m7745j(Context context) {
        Display defaultDisplay;
        Object systemService = context.getSystemService("window");
        WindowManager windowManager = systemService instanceof WindowManager ? (WindowManager) systemService : null;
        if (windowManager == null || (defaultDisplay = windowManager.getDefaultDisplay()) == null) {
            return null;
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        defaultDisplay.getMetrics(displayMetrics);
        return displayMetrics;
    }

    /* renamed from: k */
    private static List<String> m7744k(Context context) {
        ArrayList arrayList = new ArrayList();
        FeatureInfo[] systemAvailableFeatures = context.getPackageManager().getSystemAvailableFeatures();
        if (systemAvailableFeatures != null) {
            for (FeatureInfo featureInfo : systemAvailableFeatures) {
                if (featureInfo.name != null) {
                    arrayList.add(C3499c.m7709a(featureInfo.name));
                }
            }
        }
        return arrayList;
    }

    /* renamed from: g */
    public int m7750g() {
        return this.f16418b;
    }

    /* renamed from: h */
    public int m7748h() {
        return this.f16419c;
    }
}
