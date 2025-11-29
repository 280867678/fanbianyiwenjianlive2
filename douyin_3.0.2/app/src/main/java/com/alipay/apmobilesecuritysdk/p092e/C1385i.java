package com.alipay.apmobilesecuritysdk.p092e;

import android.content.Context;
import com.alipay.apmobilesecuritysdk.p090c.C1369a;
import com.alipay.p094b.p095a.p096a.p097a.C1391a;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.alipay.apmobilesecuritysdk.e.i */
/* loaded from: classes.dex */
public final class C1385i {

    /* renamed from: a */
    private static String f9484a = "";

    /* renamed from: b */
    private static String f9485b = "";

    /* renamed from: c */
    private static String f9486c = "";

    /* renamed from: d */
    private static String f9487d = "";

    /* renamed from: e */
    private static String f9488e = "";

    /* renamed from: f */
    private static Map<String, String> f9489f = new HashMap();

    /* renamed from: a */
    public static synchronized String m29139a(String str) {
        synchronized (C1385i.class) {
            String str2 = "apdidTokenCache" + str;
            if (f9489f.containsKey(str2)) {
                String str3 = f9489f.get(str2);
                if (C1391a.m29110b(str3)) {
                    return str3;
                }
            }
            return "";
        }
    }

    /* renamed from: a */
    public static synchronized void m29143a() {
        synchronized (C1385i.class) {
        }
    }

    /* renamed from: a */
    public static synchronized void m29141a(C1378b bVar) {
        synchronized (C1385i.class) {
            if (bVar != null) {
                f9484a = bVar.f9470a;
                f9485b = bVar.f9471b;
                f9486c = bVar.f9472c;
            }
        }
    }

    /* renamed from: a */
    public static synchronized void m29140a(C1379c cVar) {
        synchronized (C1385i.class) {
            if (cVar != null) {
                f9484a = cVar.f9473a;
                f9485b = cVar.f9474b;
                f9487d = cVar.f9476d;
                f9488e = cVar.f9477e;
                f9486c = cVar.f9475c;
            }
        }
    }

    /* renamed from: a */
    public static synchronized void m29138a(String str, String str2) {
        synchronized (C1385i.class) {
            String str3 = "apdidTokenCache" + str;
            if (f9489f.containsKey(str3)) {
                f9489f.remove(str3);
            }
            f9489f.put(str3, str2);
        }
    }

    /* renamed from: a */
    public static synchronized boolean m29142a(Context context, String str) {
        boolean z;
        synchronized (C1385i.class) {
            long j = 86400000;
            try {
                long a = C1384h.m29160a(context);
                if (a >= 0) {
                    j = a;
                }
            } catch (Throwable unused) {
            }
            try {
            } catch (Throwable th) {
                C1369a.m29203a(th);
            }
            if (Math.abs(System.currentTimeMillis() - C1384h.m29144h(context, str)) < j) {
                z = true;
            }
            z = false;
        }
        return z;
    }

    /* renamed from: b */
    public static synchronized String m29137b() {
        String str;
        synchronized (C1385i.class) {
            str = f9484a;
        }
        return str;
    }

    /* renamed from: b */
    public static void m29136b(String str) {
        f9484a = str;
    }

    /* renamed from: c */
    public static synchronized String m29135c() {
        String str;
        synchronized (C1385i.class) {
            str = f9485b;
        }
        return str;
    }

    /* renamed from: c */
    public static void m29134c(String str) {
        f9485b = str;
    }

    /* renamed from: d */
    public static synchronized String m29133d() {
        String str;
        synchronized (C1385i.class) {
            str = f9487d;
        }
        return str;
    }

    /* renamed from: d */
    public static void m29132d(String str) {
        f9486c = str;
    }

    /* renamed from: e */
    public static synchronized String m29131e() {
        String str;
        synchronized (C1385i.class) {
            str = f9488e;
        }
        return str;
    }

    /* renamed from: e */
    public static void m29130e(String str) {
        f9487d = str;
    }

    /* renamed from: f */
    public static synchronized String m29129f() {
        String str;
        synchronized (C1385i.class) {
            str = f9486c;
        }
        return str;
    }

    /* renamed from: f */
    public static void m29128f(String str) {
        f9488e = str;
    }

    /* renamed from: g */
    public static synchronized C1379c m29127g() {
        C1379c cVar;
        synchronized (C1385i.class) {
            cVar = new C1379c(f9484a, f9485b, f9486c, f9487d, f9488e);
        }
        return cVar;
    }

    /* renamed from: h */
    public static void m29126h() {
        f9489f.clear();
        f9484a = "";
        f9485b = "";
        f9487d = "";
        f9488e = "";
        f9486c = "";
    }
}
