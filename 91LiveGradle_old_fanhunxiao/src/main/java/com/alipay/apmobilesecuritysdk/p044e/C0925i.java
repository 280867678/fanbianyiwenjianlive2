package com.alipay.apmobilesecuritysdk.p044e;

import android.content.Context;
import com.alipay.apmobilesecuritysdk.p042c.C0909a;
import com.alipay.security.mobile.module.p046a.C1027a;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.alipay.apmobilesecuritysdk.e.i */
public final class C0925i {

    /* renamed from: a */
    private static String f876a = "";

    /* renamed from: b */
    private static String f877b = "";

    /* renamed from: c */
    private static String f878c = "";

    /* renamed from: d */
    private static String f879d = "";

    /* renamed from: e */
    private static String f880e = "";

    /* renamed from: f */
    private static Map<String, String> f881f = new HashMap();

    /* renamed from: a */
    public static synchronized String m1013a(String str) {
        synchronized (C0925i.class) {
            String str2 = "apdidTokenCache" + str;
            if (f881f.containsKey(str2)) {
                String str3 = f881f.get(str2);
                if (C1027a.m1469b(str3)) {
                    return str3;
                }
            }
            return "";
        }
    }

    /* renamed from: a */
    public static synchronized void m1014a() {
        synchronized (C0925i.class) {
        }
    }

    /* renamed from: a */
    public static synchronized void m1015a(C0918b bVar) {
        synchronized (C0925i.class) {
            if (bVar != null) {
                f876a = bVar.f862a;
                f877b = bVar.f863b;
                f878c = bVar.f864c;
            }
        }
    }

    /* renamed from: a */
    public static synchronized void m1016a(C0919c cVar) {
        synchronized (C0925i.class) {
            if (cVar != null) {
                f876a = cVar.f865a;
                f877b = cVar.f866b;
                f879d = cVar.f868d;
                f880e = cVar.f869e;
                f878c = cVar.f867c;
            }
        }
    }

    /* renamed from: a */
    public static synchronized void m1017a(String str, String str2) {
        synchronized (C0925i.class) {
            String str3 = "apdidTokenCache" + str;
            if (f881f.containsKey(str3)) {
                f881f.remove(str3);
            }
            f881f.put(str3, str2);
        }
    }

    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:8:0x0012 */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x0023  */
    /* renamed from: a */
    public static synchronized boolean m1018a(Context context, String str) {
        boolean z;
        synchronized (C0925i.class) {
            long j = 86400000;
            long a = C0924h.m996a(context);
            if (a >= 0) {
                j = a;
            }
            try {
                if (Math.abs(System.currentTimeMillis() - C0924h.m1012h(context, str)) < j) {
                    z = true;
                }
            } catch (Throwable th) {
                C0909a.m953a(th);
            }
            z = false;
        }
        return z;
    }

    /* renamed from: b */
    public static synchronized String m1019b() {
        String str;
        synchronized (C0925i.class) {
            str = f876a;
        }
        return str;
    }

    /* renamed from: b */
    public static void m1020b(String str) {
        f876a = str;
    }

    /* renamed from: c */
    public static synchronized String m1021c() {
        String str;
        synchronized (C0925i.class) {
            str = f877b;
        }
        return str;
    }

    /* renamed from: c */
    public static void m1022c(String str) {
        f877b = str;
    }

    /* renamed from: d */
    public static synchronized String m1023d() {
        String str;
        synchronized (C0925i.class) {
            str = f879d;
        }
        return str;
    }

    /* renamed from: d */
    public static void m1024d(String str) {
        f878c = str;
    }

    /* renamed from: e */
    public static synchronized String m1025e() {
        String str;
        synchronized (C0925i.class) {
            str = f880e;
        }
        return str;
    }

    /* renamed from: e */
    public static void m1026e(String str) {
        f879d = str;
    }

    /* renamed from: f */
    public static synchronized String m1027f() {
        String str;
        synchronized (C0925i.class) {
            str = f878c;
        }
        return str;
    }

    /* renamed from: f */
    public static void m1028f(String str) {
        f880e = str;
    }

    /* renamed from: g */
    public static synchronized C0919c m1029g() {
        C0919c cVar;
        synchronized (C0925i.class) {
            cVar = new C0919c(f876a, f877b, f878c, f879d, f880e);
        }
        return cVar;
    }

    /* renamed from: h */
    public static void m1030h() {
        f881f.clear();
        f876a = "";
        f877b = "";
        f879d = "";
        f880e = "";
        f878c = "";
    }
}
