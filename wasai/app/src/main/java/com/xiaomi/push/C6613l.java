package com.xiaomi.push;

import android.content.Context;
import android.text.TextUtils;
import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* renamed from: com.xiaomi.push.l */
/* loaded from: classes2.dex */
public class C6613l {

    /* renamed from: a */
    private static volatile int f25733a = 0;

    /* renamed from: a */
    private static Map<String, EnumC6616o> f25734a = null;

    /* renamed from: b */
    private static int f25735b = -1;

    /* JADX WARN: Removed duplicated region for block: B:13:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0025  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int m938a() {
        /*
            int r0 = com.xiaomi.push.C6613l.f25733a
            if (r0 != 0) goto L_0x0047
            r0 = 0
            java.lang.String r1 = "ro.miui.ui.version.code"
            java.lang.String r1 = m931a(r1)     // Catch: Throwable -> 0x0029
            boolean r1 = android.text.TextUtils.isEmpty(r1)     // Catch: Throwable -> 0x0029
            r2 = 1
            if (r1 == 0) goto L_0x0021
            java.lang.String r1 = "ro.miui.ui.version.name"
            java.lang.String r1 = m931a(r1)     // Catch: Throwable -> 0x0029
            boolean r1 = android.text.TextUtils.isEmpty(r1)     // Catch: Throwable -> 0x0029
            if (r1 != 0) goto L_0x001f
            goto L_0x0021
        L_0x001f:
            r1 = 0
            goto L_0x0022
        L_0x0021:
            r1 = 1
        L_0x0022:
            if (r1 == 0) goto L_0x0025
            goto L_0x0026
        L_0x0025:
            r2 = 2
        L_0x0026:
            com.xiaomi.push.C6613l.f25733a = r2     // Catch: Throwable -> 0x0029
            goto L_0x0031
        L_0x0029:
            r1 = move-exception
            java.lang.String r2 = "get isMIUI failed"
            com.xiaomi.p446a.p447a.p448a.AbstractC6188c.m3171a(r2, r1)
            com.xiaomi.push.C6613l.f25733a = r0
        L_0x0031:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "isMIUI's value is: "
            r0.append(r1)
            int r1 = com.xiaomi.push.C6613l.f25733a
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            com.xiaomi.p446a.p447a.p448a.AbstractC6188c.m3168b(r0)
        L_0x0047:
            int r0 = com.xiaomi.push.C6613l.f25733a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.C6613l.m938a():int");
    }

    /* renamed from: a */
    public static int m934a(Context context) {
        String a = m931a("ro.miui.ui.version.code");
        if (TextUtils.isEmpty(a) || !TextUtils.isDigitsOnly(a)) {
            return 0;
        }
        return Integer.parseInt(a);
    }

    /* renamed from: a */
    public static EnumC6616o m932a(String str) {
        EnumC6616o b = m927b(str);
        return b == null ? EnumC6616o.Global : b;
    }

    /* renamed from: a */
    public static String m937a() {
        int a = C6749t.m424a();
        return (!m935a() || a <= 0) ? "" : a < 2 ? "alpha" : a < 3 ? "development" : "stable";
    }

    /* renamed from: a */
    public static String m931a(String str) {
        try {
            try {
                return (String) C6340bh.m2547a("android.os.SystemProperties", "get", str, "");
            } catch (Exception e) {
                AbstractC6188c.m3163d("fail to get property. " + e);
                return null;
            }
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: a */
    private static void m936a() {
        if (f25734a == null) {
            f25734a = new HashMap();
            f25734a.put("CN", EnumC6616o.China);
            f25734a.put("FI", EnumC6616o.Europe);
            f25734a.put("SE", EnumC6616o.Europe);
            f25734a.put("NO", EnumC6616o.Europe);
            f25734a.put("FO", EnumC6616o.Europe);
            f25734a.put("EE", EnumC6616o.Europe);
            f25734a.put("LV", EnumC6616o.Europe);
            f25734a.put("LT", EnumC6616o.Europe);
            f25734a.put("BY", EnumC6616o.Europe);
            f25734a.put("MD", EnumC6616o.Europe);
            f25734a.put("UA", EnumC6616o.Europe);
            f25734a.put("PL", EnumC6616o.Europe);
            f25734a.put("CZ", EnumC6616o.Europe);
            f25734a.put("SK", EnumC6616o.Europe);
            f25734a.put("HU", EnumC6616o.Europe);
            f25734a.put("DE", EnumC6616o.Europe);
            f25734a.put("AT", EnumC6616o.Europe);
            f25734a.put("CH", EnumC6616o.Europe);
            f25734a.put("LI", EnumC6616o.Europe);
            f25734a.put("GB", EnumC6616o.Europe);
            f25734a.put("IE", EnumC6616o.Europe);
            f25734a.put("NL", EnumC6616o.Europe);
            f25734a.put("BE", EnumC6616o.Europe);
            f25734a.put("LU", EnumC6616o.Europe);
            f25734a.put("FR", EnumC6616o.Europe);
            f25734a.put("RO", EnumC6616o.Europe);
            f25734a.put("BG", EnumC6616o.Europe);
            f25734a.put("RS", EnumC6616o.Europe);
            f25734a.put("MK", EnumC6616o.Europe);
            f25734a.put("AL", EnumC6616o.Europe);
            f25734a.put("GR", EnumC6616o.Europe);
            f25734a.put("SI", EnumC6616o.Europe);
            f25734a.put("HR", EnumC6616o.Europe);
            f25734a.put("IT", EnumC6616o.Europe);
            f25734a.put("SM", EnumC6616o.Europe);
            f25734a.put("MT", EnumC6616o.Europe);
            f25734a.put("ES", EnumC6616o.Europe);
            f25734a.put("PT", EnumC6616o.Europe);
            f25734a.put("AD", EnumC6616o.Europe);
            f25734a.put("CY", EnumC6616o.Europe);
            f25734a.put("DK", EnumC6616o.Europe);
            f25734a.put("RU", EnumC6616o.Russia);
            f25734a.put("IN", EnumC6616o.India);
        }
    }

    /* renamed from: a */
    public static boolean m935a() {
        return m938a() == 1;
    }

    /* renamed from: a */
    public static boolean m933a(Context context) {
        return context != null && m930a(context.getPackageName());
    }

    /* renamed from: a */
    public static boolean m930a(String str) {
        return "com.xiaomi.xmsf".equals(str);
    }

    /* renamed from: b */
    private static EnumC6616o m927b(String str) {
        m936a();
        return f25734a.get(str.toUpperCase());
    }

    /* renamed from: b */
    public static String m929b() {
        String a = C6621s.m911a("ro.miui.region", "");
        if (TextUtils.isEmpty(a)) {
            a = C6621s.m911a("persist.sys.oppo.region", "");
        }
        if (TextUtils.isEmpty(a)) {
            a = C6621s.m911a("ro.oppo.regionmark", "");
        }
        if (TextUtils.isEmpty(a)) {
            a = C6621s.m911a("ro.hw.country", "");
        }
        if (TextUtils.isEmpty(a)) {
            a = C6621s.m911a("ro.csc.countryiso_code", "");
        }
        if (TextUtils.isEmpty(a)) {
            a = C6621s.m911a("ro.product.country.region", "");
        }
        if (TextUtils.isEmpty(a)) {
            a = C6621s.m911a("gsm.vivo.countrycode", "");
        }
        if (TextUtils.isEmpty(a)) {
            a = C6621s.m911a("persist.sys.oem.region", "");
        }
        if (TextUtils.isEmpty(a)) {
            a = C6621s.m911a("ro.product.locale.region", "");
        }
        if (TextUtils.isEmpty(a)) {
            a = C6621s.m911a("persist.sys.country", "");
        }
        if (!TextUtils.isEmpty(a)) {
            AbstractC6188c.m3173a("get region from system, region = " + a);
        }
        if (!TextUtils.isEmpty(a)) {
            return a;
        }
        String country = Locale.getDefault().getCountry();
        AbstractC6188c.m3173a("locale.default.country = " + country);
        return country;
    }

    /* renamed from: b */
    public static boolean m928b() {
        return m938a() == 2;
    }

    /* renamed from: c */
    public static boolean m926c() {
        if (f25735b < 0) {
            Object a = C6340bh.m2547a("miui.external.SdkHelper", "isMiuiSystem", new Object[0]);
            f25735b = 0;
            if (a != null && (a instanceof Boolean) && !((Boolean) Boolean.class.cast(a)).booleanValue()) {
                f25735b = 1;
            }
        }
        return f25735b > 0;
    }

    /* renamed from: d */
    public static boolean m925d() {
        return !EnumC6616o.China.name().equalsIgnoreCase(m932a(m929b()).name());
    }
}
