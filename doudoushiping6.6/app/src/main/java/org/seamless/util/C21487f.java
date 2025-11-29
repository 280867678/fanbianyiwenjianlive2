package org.seamless.util;

import com.umeng.socialize.net.utils.C16443b;

/* renamed from: org.seamless.util.f */
/* loaded from: classes.dex */
public class C21487f {
    /* renamed from: a */
    public static boolean m1266a() {
        return m1265a("os.name", "linux");
    }

    /* renamed from: b */
    public static boolean m1264b() {
        return m1265a("os.name", "hp");
    }

    /* renamed from: c */
    public static boolean m1263c() {
        return m1265a("os.name", "sun");
    }

    /* renamed from: d */
    public static boolean m1262d() {
        return m1265a("os.name", "win");
    }

    /* renamed from: e */
    public static boolean m1261e() {
        return m1265a("os.name", C16443b.f51494f);
    }

    /* renamed from: a */
    private static boolean m1265a(String str, String str2) {
        try {
            String property = System.getProperty(str);
            if (property != null) {
                return property.trim().toLowerCase().startsWith(str2);
            }
            return false;
        } catch (Throwable unused) {
            return false;
        }
    }
}
