package com.xiaomi.push;

import android.content.Context;
import android.text.TextUtils;
import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* renamed from: com.xiaomi.push.it */
/* loaded from: classes3.dex */
public class C17063it {

    /* renamed from: a */
    private static volatile int f54382a = 0;

    /* renamed from: b */
    private static int f54383b = -1;

    /* renamed from: c */
    private static Map<String, EnumC17092o> f54384c;

    /* renamed from: a */
    public static String m19709a(String str) {
        try {
            try {
                return (String) C16793an.m21380a("android.os.SystemProperties", "get", str, "");
            } catch (Exception e) {
                AbstractC16662c.m22013d("fail to get property. " + e);
                return null;
            }
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: a */
    public static boolean m19711a() {
        return m19705c() == 1;
    }

    /* renamed from: a */
    public static boolean m19710a(Context context) {
        return context != null && m19706b(context.getPackageName());
    }

    /* renamed from: b */
    public static int m19707b(Context context) {
        String a = m19709a("ro.miui.ui.version.code");
        if (TextUtils.isEmpty(a) || !TextUtils.isDigitsOnly(a)) {
            return 0;
        }
        return Integer.parseInt(a);
    }

    /* renamed from: b */
    public static boolean m19708b() {
        return m19705c() == 2;
    }

    /* renamed from: b */
    public static boolean m19706b(String str) {
        return "com.xiaomi.xmsf".equals(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0025  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int m19705c() {
        /*
            int r0 = com.xiaomi.push.C17063it.f54382a
            if (r0 != 0) goto L47
            r0 = 0
            java.lang.String r1 = "ro.miui.ui.version.code"
            java.lang.String r1 = m19709a(r1)     // Catch: java.lang.Throwable -> L29
            boolean r1 = android.text.TextUtils.isEmpty(r1)     // Catch: java.lang.Throwable -> L29
            r2 = 1
            if (r1 == 0) goto L21
            java.lang.String r1 = "ro.miui.ui.version.name"
            java.lang.String r1 = m19709a(r1)     // Catch: java.lang.Throwable -> L29
            boolean r1 = android.text.TextUtils.isEmpty(r1)     // Catch: java.lang.Throwable -> L29
            if (r1 != 0) goto L1f
            goto L21
        L1f:
            r1 = 0
            goto L22
        L21:
            r1 = 1
        L22:
            if (r1 == 0) goto L25
            goto L26
        L25:
            r2 = 2
        L26:
            com.xiaomi.push.C17063it.f54382a = r2     // Catch: java.lang.Throwable -> L29
            goto L31
        L29:
            r1 = move-exception
            java.lang.String r2 = "get isMIUI failed"
            com.xiaomi.p442a.p443a.p444a.AbstractC16662c.m22021a(r2, r1)
            com.xiaomi.push.C17063it.f54382a = r0
        L31:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "isMIUI's value is: "
            r0.append(r1)
            int r1 = com.xiaomi.push.C17063it.f54382a
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            com.xiaomi.p442a.p443a.p444a.AbstractC16662c.m22018b(r0)
        L47:
            int r0 = com.xiaomi.push.C17063it.f54382a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.C17063it.m19705c():int");
    }

    /* renamed from: c */
    public static EnumC17092o m19704c(String str) {
        EnumC17092o d = m19702d(str);
        return d == null ? EnumC17092o.Global : d;
    }

    /* renamed from: d */
    private static EnumC17092o m19702d(String str) {
        m19698h();
        return f54384c.get(str.toUpperCase());
    }

    /* renamed from: d */
    public static String m19703d() {
        int b = C17076je.m19646b();
        return (!m19711a() || b <= 0) ? "" : b < 2 ? "alpha" : b < 3 ? "development" : "stable";
    }

    /* renamed from: e */
    public static boolean m19701e() {
        if (f54383b < 0) {
            Object a = C16793an.m21380a("miui.external.SdkHelper", "isMiuiSystem", new Object[0]);
            f54383b = 0;
            if (a != null && (a instanceof Boolean) && !((Boolean) Boolean.class.cast(a)).booleanValue()) {
                f54383b = 1;
            }
        }
        return f54383b > 0;
    }

    /* renamed from: f */
    public static String m19700f() {
        String a = C17073jb.m19650a("ro.miui.region", "");
        if (TextUtils.isEmpty(a)) {
            a = C17073jb.m19650a("persist.sys.oppo.region", "");
        }
        if (TextUtils.isEmpty(a)) {
            a = C17073jb.m19650a("ro.oppo.regionmark", "");
        }
        if (TextUtils.isEmpty(a)) {
            a = C17073jb.m19650a("ro.hw.country", "");
        }
        if (TextUtils.isEmpty(a)) {
            a = C17073jb.m19650a("ro.csc.countryiso_code", "");
        }
        if (TextUtils.isEmpty(a)) {
            a = C17073jb.m19650a("ro.product.country.region", "");
        }
        if (TextUtils.isEmpty(a)) {
            a = C17073jb.m19650a("gsm.vivo.countrycode", "");
        }
        if (TextUtils.isEmpty(a)) {
            a = C17073jb.m19650a("persist.sys.oem.region", "");
        }
        if (TextUtils.isEmpty(a)) {
            a = C17073jb.m19650a("ro.product.locale.region", "");
        }
        if (TextUtils.isEmpty(a)) {
            a = C17073jb.m19650a("persist.sys.country", "");
        }
        if (!TextUtils.isEmpty(a)) {
            AbstractC16662c.m22023a("get region from system, region = " + a);
        }
        if (!TextUtils.isEmpty(a)) {
            return a;
        }
        String country = Locale.getDefault().getCountry();
        AbstractC16662c.m22023a("locale.default.country = " + country);
        return country;
    }

    /* renamed from: g */
    public static boolean m19699g() {
        return !EnumC17092o.China.name().equalsIgnoreCase(m19704c(m19700f()).name());
    }

    /* renamed from: h */
    private static void m19698h() {
        if (f54384c == null) {
            f54384c = new HashMap();
            f54384c.put("CN", EnumC17092o.China);
            f54384c.put("FI", EnumC17092o.Europe);
            f54384c.put("SE", EnumC17092o.Europe);
            f54384c.put("NO", EnumC17092o.Europe);
            f54384c.put("FO", EnumC17092o.Europe);
            f54384c.put("EE", EnumC17092o.Europe);
            f54384c.put("LV", EnumC17092o.Europe);
            f54384c.put("LT", EnumC17092o.Europe);
            f54384c.put("BY", EnumC17092o.Europe);
            f54384c.put("MD", EnumC17092o.Europe);
            f54384c.put("UA", EnumC17092o.Europe);
            f54384c.put("PL", EnumC17092o.Europe);
            f54384c.put("CZ", EnumC17092o.Europe);
            f54384c.put("SK", EnumC17092o.Europe);
            f54384c.put("HU", EnumC17092o.Europe);
            f54384c.put("DE", EnumC17092o.Europe);
            f54384c.put("AT", EnumC17092o.Europe);
            f54384c.put("CH", EnumC17092o.Europe);
            f54384c.put("LI", EnumC17092o.Europe);
            f54384c.put("GB", EnumC17092o.Europe);
            f54384c.put("IE", EnumC17092o.Europe);
            f54384c.put("NL", EnumC17092o.Europe);
            f54384c.put("BE", EnumC17092o.Europe);
            f54384c.put("LU", EnumC17092o.Europe);
            f54384c.put("FR", EnumC17092o.Europe);
            f54384c.put("RO", EnumC17092o.Europe);
            f54384c.put("BG", EnumC17092o.Europe);
            f54384c.put("RS", EnumC17092o.Europe);
            f54384c.put("MK", EnumC17092o.Europe);
            f54384c.put("AL", EnumC17092o.Europe);
            f54384c.put("GR", EnumC17092o.Europe);
            f54384c.put("SI", EnumC17092o.Europe);
            f54384c.put("HR", EnumC17092o.Europe);
            f54384c.put("IT", EnumC17092o.Europe);
            f54384c.put("SM", EnumC17092o.Europe);
            f54384c.put("MT", EnumC17092o.Europe);
            f54384c.put("ES", EnumC17092o.Europe);
            f54384c.put("PT", EnumC17092o.Europe);
            f54384c.put("AD", EnumC17092o.Europe);
            f54384c.put("CY", EnumC17092o.Europe);
            f54384c.put("DK", EnumC17092o.Europe);
            f54384c.put("RU", EnumC17092o.Russia);
            f54384c.put("IN", EnumC17092o.India);
        }
    }
}
