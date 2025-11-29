package com.alipay.apmobilesecuritysdk.p186e;

import android.content.Context;
import cn.jiguang.internal.JConstants;
import com.alipay.apmobilesecuritysdk.p184c.C1809a;
import com.alipay.p188b.p189a.p190a.p191a.C1831a;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.alipay.apmobilesecuritysdk.e.i */
/* loaded from: classes.dex */
public final class C1825i {

    /* renamed from: a */
    private static String f8078a = "";

    /* renamed from: b */
    private static String f8079b = "";

    /* renamed from: c */
    private static String f8080c = "";

    /* renamed from: d */
    private static String f8081d = "";

    /* renamed from: e */
    private static String f8082e = "";

    /* renamed from: f */
    private static Map<String, String> f8083f = new HashMap();

    /* renamed from: a */
    public static synchronized String m16646a(String str) {
        synchronized (C1825i.class) {
            String str2 = "apdidTokenCache" + str;
            if (f8083f.containsKey(str2)) {
                String str3 = f8083f.get(str2);
                if (C1831a.m16617b(str3)) {
                    return str3;
                }
            }
            return "";
        }
    }

    /* renamed from: a */
    public static synchronized void m16650a() {
        synchronized (C1825i.class) {
        }
    }

    /* renamed from: a */
    public static synchronized void m16648a(C1818b bVar) {
        synchronized (C1825i.class) {
            if (bVar != null) {
                f8078a = bVar.m16697a();
                f8079b = bVar.m16696b();
                f8080c = bVar.m16695c();
            }
        }
    }

    /* renamed from: a */
    public static synchronized void m16647a(C1819c cVar) {
        synchronized (C1825i.class) {
            if (cVar != null) {
                f8078a = cVar.m16694a();
                f8079b = cVar.m16693b();
                f8081d = cVar.m16691d();
                f8082e = cVar.m16690e();
                f8080c = cVar.m16692c();
            }
        }
    }

    /* renamed from: a */
    public static synchronized void m16645a(String str, String str2) {
        synchronized (C1825i.class) {
            String str3 = "apdidTokenCache" + str;
            if (f8083f.containsKey(str3)) {
                f8083f.remove(str3);
            }
            f8083f.put(str3, str2);
        }
    }

    /* renamed from: a */
    public static synchronized boolean m16649a(Context context, String str) {
        boolean z;
        synchronized (C1825i.class) {
            long j = JConstants.DAY;
            try {
                long a = C1824h.m16667a(context);
                if (a >= 0) {
                    j = a;
                }
            } catch (Throwable unused) {
            }
            try {
            } catch (Throwable th) {
                C1809a.m16718a(th);
            }
            if (Math.abs(System.currentTimeMillis() - C1824h.m16651h(context, str)) < j) {
                z = true;
            }
            z = false;
        }
        return z;
    }

    /* renamed from: b */
    public static synchronized String m16644b() {
        String str;
        synchronized (C1825i.class) {
            str = f8078a;
        }
        return str;
    }

    /* renamed from: b */
    public static void m16643b(String str) {
        f8078a = str;
    }

    /* renamed from: c */
    public static synchronized String m16642c() {
        String str;
        synchronized (C1825i.class) {
            str = f8079b;
        }
        return str;
    }

    /* renamed from: c */
    public static void m16641c(String str) {
        f8079b = str;
    }

    /* renamed from: d */
    public static synchronized String m16640d() {
        String str;
        synchronized (C1825i.class) {
            str = f8081d;
        }
        return str;
    }

    /* renamed from: d */
    public static void m16639d(String str) {
        f8080c = str;
    }

    /* renamed from: e */
    public static synchronized String m16638e() {
        String str;
        synchronized (C1825i.class) {
            str = f8082e;
        }
        return str;
    }

    /* renamed from: e */
    public static void m16637e(String str) {
        f8081d = str;
    }

    /* renamed from: f */
    public static synchronized String m16636f() {
        String str;
        synchronized (C1825i.class) {
            str = f8080c;
        }
        return str;
    }

    /* renamed from: f */
    public static void m16635f(String str) {
        f8082e = str;
    }

    /* renamed from: g */
    public static synchronized C1819c m16634g() {
        C1819c cVar;
        synchronized (C1825i.class) {
            cVar = new C1819c(f8078a, f8079b, f8080c, f8081d, f8082e);
        }
        return cVar;
    }

    /* renamed from: h */
    public static void m16633h() {
        f8083f.clear();
        f8078a = "";
        f8079b = "";
        f8081d = "";
        f8082e = "";
        f8080c = "";
    }
}
