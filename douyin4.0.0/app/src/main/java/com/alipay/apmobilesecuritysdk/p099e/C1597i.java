package com.alipay.apmobilesecuritysdk.p099e;

import android.content.Context;
import com.alipay.apmobilesecuritysdk.p097c.C1581a;
import com.alipay.p101b.p102a.p103a.p104a.C1603a;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.alipay.apmobilesecuritysdk.e.i */
/* loaded from: classes.dex */
public final class C1597i {

    /* renamed from: a */
    private static String f11014a = "";

    /* renamed from: b */
    private static String f11015b = "";

    /* renamed from: c */
    private static String f11016c = "";

    /* renamed from: d */
    private static String f11017d = "";

    /* renamed from: e */
    private static String f11018e = "";

    /* renamed from: f */
    private static Map<String, String> f11019f = new HashMap();

    /* renamed from: a */
    public static synchronized String m32983a(String str) {
        synchronized (C1597i.class) {
            String str2 = "apdidTokenCache" + str;
            if (f11019f.containsKey(str2)) {
                String str3 = f11019f.get(str2);
                if (C1603a.m32954b(str3)) {
                    return str3;
                }
            }
            return "";
        }
    }

    /* renamed from: a */
    public static synchronized void m32987a() {
        synchronized (C1597i.class) {
        }
    }

    /* renamed from: a */
    public static synchronized void m32985a(C1590b bVar) {
        synchronized (C1597i.class) {
            if (bVar != null) {
                f11014a = bVar.f11000a;
                f11015b = bVar.f11001b;
                f11016c = bVar.f11002c;
            }
        }
    }

    /* renamed from: a */
    public static synchronized void m32984a(C1591c cVar) {
        synchronized (C1597i.class) {
            if (cVar != null) {
                f11014a = cVar.f11003a;
                f11015b = cVar.f11004b;
                f11017d = cVar.f11006d;
                f11018e = cVar.f11007e;
                f11016c = cVar.f11005c;
            }
        }
    }

    /* renamed from: a */
    public static synchronized void m32982a(String str, String str2) {
        synchronized (C1597i.class) {
            String str3 = "apdidTokenCache" + str;
            if (f11019f.containsKey(str3)) {
                f11019f.remove(str3);
            }
            f11019f.put(str3, str2);
        }
    }

    /* renamed from: a */
    public static synchronized boolean m32986a(Context context, String str) {
        boolean z;
        synchronized (C1597i.class) {
            long j = 86400000;
            try {
                long a = C1596h.m33004a(context);
                if (a >= 0) {
                    j = a;
                }
            } catch (Throwable unused) {
            }
            try {
            } catch (Throwable th) {
                C1581a.m33047a(th);
            }
            if (Math.abs(System.currentTimeMillis() - C1596h.m32988h(context, str)) < j) {
                z = true;
            }
            z = false;
        }
        return z;
    }

    /* renamed from: b */
    public static synchronized String m32981b() {
        String str;
        synchronized (C1597i.class) {
            str = f11014a;
        }
        return str;
    }

    /* renamed from: b */
    public static void m32980b(String str) {
        f11014a = str;
    }

    /* renamed from: c */
    public static synchronized String m32979c() {
        String str;
        synchronized (C1597i.class) {
            str = f11015b;
        }
        return str;
    }

    /* renamed from: c */
    public static void m32978c(String str) {
        f11015b = str;
    }

    /* renamed from: d */
    public static synchronized String m32977d() {
        String str;
        synchronized (C1597i.class) {
            str = f11017d;
        }
        return str;
    }

    /* renamed from: d */
    public static void m32976d(String str) {
        f11016c = str;
    }

    /* renamed from: e */
    public static synchronized String m32975e() {
        String str;
        synchronized (C1597i.class) {
            str = f11018e;
        }
        return str;
    }

    /* renamed from: e */
    public static void m32974e(String str) {
        f11017d = str;
    }

    /* renamed from: f */
    public static synchronized String m32973f() {
        String str;
        synchronized (C1597i.class) {
            str = f11016c;
        }
        return str;
    }

    /* renamed from: f */
    public static void m32972f(String str) {
        f11018e = str;
    }

    /* renamed from: g */
    public static synchronized C1591c m32971g() {
        C1591c cVar;
        synchronized (C1597i.class) {
            cVar = new C1591c(f11014a, f11015b, f11016c, f11017d, f11018e);
        }
        return cVar;
    }

    /* renamed from: h */
    public static void m32970h() {
        f11019f.clear();
        f11014a = "";
        f11015b = "";
        f11017d = "";
        f11018e = "";
        f11016c = "";
    }
}
