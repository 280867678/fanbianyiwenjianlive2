package d.l.c;

import android.text.TextUtils;
import d.l.a.a.a.c;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* loaded from: classes.dex */
public class z8 {

    /* renamed from: a  reason: collision with root package name */
    private static int f11098a = 0;

    /* renamed from: b  reason: collision with root package name */
    private static int f11099b = -1;

    /* renamed from: c  reason: collision with root package name */
    private static Map<String, c9> f11100c;

    /* JADX WARN: Removed duplicated region for block: B:15:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static synchronized int a() {
        /*
            java.lang.Class<d.l.c.z8> r0 = d.l.c.z8.class
            monitor-enter(r0)
            int r1 = d.l.c.z8.f11098a     // Catch: all -> 0x004e
            if (r1 != 0) goto L_0x004a
            r1 = 0
            java.lang.String r2 = "ro.miui.ui.version.code"
            java.lang.String r2 = m6016a(r2)     // Catch: all -> 0x002c
            boolean r2 = android.text.TextUtils.isEmpty(r2)     // Catch: all -> 0x002c
            r3 = 1
            if (r2 == 0) goto L_0x0024
            java.lang.String r2 = "ro.miui.ui.version.name"
            java.lang.String r2 = m6016a(r2)     // Catch: all -> 0x002c
            boolean r2 = android.text.TextUtils.isEmpty(r2)     // Catch: all -> 0x002c
            if (r2 != 0) goto L_0x0022
            goto L_0x0024
        L_0x0022:
            r2 = 0
            goto L_0x0025
        L_0x0024:
            r2 = 1
        L_0x0025:
            if (r2 == 0) goto L_0x0028
            goto L_0x0029
        L_0x0028:
            r3 = 2
        L_0x0029:
            d.l.c.z8.f11098a = r3     // Catch: all -> 0x002c
            goto L_0x0034
        L_0x002c:
            r2 = move-exception
            java.lang.String r3 = "get isMIUI failed"
            d.l.a.a.a.c.a(r3, r2)     // Catch: all -> 0x004e
            d.l.c.z8.f11098a = r1     // Catch: all -> 0x004e
        L_0x0034:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: all -> 0x004e
            r1.<init>()     // Catch: all -> 0x004e
            java.lang.String r2 = "isMIUI's value is: "
            r1.append(r2)     // Catch: all -> 0x004e
            int r2 = d.l.c.z8.f11098a     // Catch: all -> 0x004e
            r1.append(r2)     // Catch: all -> 0x004e
            java.lang.String r1 = r1.toString()     // Catch: all -> 0x004e
            d.l.a.a.a.c.b(r1)     // Catch: all -> 0x004e
        L_0x004a:
            int r1 = d.l.c.z8.f11098a     // Catch: all -> 0x004e
            monitor-exit(r0)
            return r1
        L_0x004e:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: d.l.c.z8.a():int");
    }

    public static c9 a(String str) {
        c9 b2 = b(str);
        return b2 == null ? c9.Global : b2;
    }

    /* renamed from: a  reason: collision with other method in class */
    public static synchronized String m6015a() {
        synchronized (z8.class) {
            int a2 = h9.a();
            return (!m6018a() || a2 <= 0) ? "" : a2 < 2 ? "alpha" : a2 < 3 ? "development" : "stable";
        }
    }

    /* renamed from: a  reason: collision with other method in class */
    public static String m6016a(String str) {
        try {
            try {
                return (String) u.a("android.os.SystemProperties", "get", str, "");
            } catch (Exception e2) {
                c.a(e2);
                return null;
            }
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: a  reason: collision with other method in class */
    private static void m6017a() {
        if (f11100c == null) {
            f11100c = new HashMap();
            f11100c.put("CN", c9.China);
            f11100c.put("FI", c9.Europe);
            f11100c.put("SE", c9.Europe);
            f11100c.put("NO", c9.Europe);
            f11100c.put("FO", c9.Europe);
            f11100c.put("EE", c9.Europe);
            f11100c.put("LV", c9.Europe);
            f11100c.put("LT", c9.Europe);
            f11100c.put("BY", c9.Europe);
            f11100c.put("MD", c9.Europe);
            f11100c.put("UA", c9.Europe);
            f11100c.put("PL", c9.Europe);
            f11100c.put("CZ", c9.Europe);
            f11100c.put("SK", c9.Europe);
            f11100c.put("HU", c9.Europe);
            f11100c.put("DE", c9.Europe);
            f11100c.put("AT", c9.Europe);
            f11100c.put("CH", c9.Europe);
            f11100c.put("LI", c9.Europe);
            f11100c.put("GB", c9.Europe);
            f11100c.put("IE", c9.Europe);
            f11100c.put("NL", c9.Europe);
            f11100c.put("BE", c9.Europe);
            f11100c.put("LU", c9.Europe);
            f11100c.put("FR", c9.Europe);
            f11100c.put("RO", c9.Europe);
            f11100c.put("BG", c9.Europe);
            f11100c.put("RS", c9.Europe);
            f11100c.put("MK", c9.Europe);
            f11100c.put("AL", c9.Europe);
            f11100c.put("GR", c9.Europe);
            f11100c.put("SI", c9.Europe);
            f11100c.put("HR", c9.Europe);
            f11100c.put("IT", c9.Europe);
            f11100c.put("SM", c9.Europe);
            f11100c.put("MT", c9.Europe);
            f11100c.put("ES", c9.Europe);
            f11100c.put("PT", c9.Europe);
            f11100c.put("AD", c9.Europe);
            f11100c.put("CY", c9.Europe);
            f11100c.put("DK", c9.Europe);
            f11100c.put("RU", c9.Russia);
            f11100c.put("IN", c9.India);
        }
    }

    /* renamed from: a  reason: collision with other method in class */
    public static synchronized boolean m6018a() {
        boolean z;
        synchronized (z8.class) {
            z = true;
            if (a() != 1) {
                z = false;
            }
        }
        return z;
    }

    private static c9 b(String str) {
        m6017a();
        return f11100c.get(str.toUpperCase());
    }

    public static String b() {
        String a2 = g9.a("ro.miui.region", "");
        if (TextUtils.isEmpty(a2)) {
            a2 = g9.a("persist.sys.oppo.region", "");
        }
        if (TextUtils.isEmpty(a2)) {
            a2 = g9.a("ro.oppo.regionmark", "");
        }
        if (TextUtils.isEmpty(a2)) {
            a2 = g9.a("ro.hw.country", "");
        }
        if (TextUtils.isEmpty(a2)) {
            a2 = g9.a("ro.csc.countryiso_code", "");
        }
        if (TextUtils.isEmpty(a2)) {
            a2 = g9.a("ro.product.country.region", "");
        }
        if (TextUtils.isEmpty(a2)) {
            a2 = g9.a("gsm.vivo.countrycode", "");
        }
        if (TextUtils.isEmpty(a2)) {
            a2 = g9.a("persist.sys.oem.region", "");
        }
        if (TextUtils.isEmpty(a2)) {
            a2 = g9.a("ro.product.locale.region", "");
        }
        if (TextUtils.isEmpty(a2)) {
            a2 = g9.a("persist.sys.country", "");
        }
        if (!TextUtils.isEmpty(a2)) {
            c.m5604a("get region from system, region = " + a2);
        }
        if (!TextUtils.isEmpty(a2)) {
            return a2;
        }
        String country = Locale.getDefault().getCountry();
        c.m5604a("locale.default.country = " + country);
        return country;
    }

    /* renamed from: b  reason: collision with other method in class */
    public static synchronized boolean m6019b() {
        boolean z;
        synchronized (z8.class) {
            z = a() == 2;
        }
        return z;
    }

    public static boolean c() {
        if (f11099b < 0) {
            Object a2 = u.a("miui.external.SdkHelper", "isMiuiSystem", new Object[0]);
            f11099b = 0;
            if (a2 != null && (a2 instanceof Boolean) && !((Boolean) Boolean.class.cast(a2)).booleanValue()) {
                f11099b = 1;
            }
        }
        return f11099b > 0;
    }

    public static boolean d() {
        return !c9.China.name().equalsIgnoreCase(a(b()).name());
    }
}
