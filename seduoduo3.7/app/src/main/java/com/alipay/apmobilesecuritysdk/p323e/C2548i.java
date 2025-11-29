package com.alipay.apmobilesecuritysdk.p323e;

import android.content.Context;
import com.alipay.apmobilesecuritysdk.p321c.C2532a;
import com.alipay.security.mobile.module.p325a.C2654a;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.alipay.apmobilesecuritysdk.e.i */
/* loaded from: classes.dex */
public final class C2548i {

    /* renamed from: a */
    public static String f8727a = "";

    /* renamed from: b */
    public static String f8728b = "";

    /* renamed from: c */
    public static String f8729c = "";

    /* renamed from: d */
    public static String f8730d = "";

    /* renamed from: e */
    public static String f8731e = "";

    /* renamed from: f */
    public static Map<String, String> f8732f = new HashMap();

    /* renamed from: a */
    public static synchronized String m35746a(String str) {
        synchronized (C2548i.class) {
            String str2 = "apdidTokenCache" + str;
            if (f8732f.containsKey(str2)) {
                String str3 = f8732f.get(str2);
                if (C2654a.m35317b(str3)) {
                    return str3;
                }
            }
            return "";
        }
    }

    /* renamed from: a */
    public static synchronized void m35750a() {
        synchronized (C2548i.class) {
        }
    }

    /* renamed from: a */
    public static synchronized void m35748a(C2541b bVar) {
        synchronized (C2548i.class) {
            if (bVar != null) {
                f8727a = bVar.f8713a;
                f8728b = bVar.f8714b;
                f8729c = bVar.f8715c;
            }
        }
    }

    /* renamed from: a */
    public static synchronized void m35747a(C2542c cVar) {
        synchronized (C2548i.class) {
            if (cVar != null) {
                f8727a = cVar.f8716a;
                f8728b = cVar.f8717b;
                f8730d = cVar.f8719d;
                f8731e = cVar.f8720e;
                f8729c = cVar.f8718c;
            }
        }
    }

    /* renamed from: a */
    public static synchronized void m35745a(String str, String str2) {
        synchronized (C2548i.class) {
            String str3 = "apdidTokenCache" + str;
            if (f8732f.containsKey(str3)) {
                f8732f.remove(str3);
            }
            f8732f.put(str3, str2);
        }
    }

    /* renamed from: a */
    public static synchronized boolean m35749a(Context context, String str) {
        boolean z;
        synchronized (C2548i.class) {
            long j = 86400000;
            try {
                long a = C2547h.m35767a(context);
                if (a >= 0) {
                    j = a;
                }
            } catch (Throwable unused) {
            }
            try {
            } catch (Throwable th) {
                C2532a.m35810a(th);
            }
            if (Math.abs(System.currentTimeMillis() - C2547h.m35751h(context, str)) < j) {
                z = true;
            }
            z = false;
        }
        return z;
    }

    /* renamed from: b */
    public static synchronized String m35744b() {
        String str;
        synchronized (C2548i.class) {
            str = f8727a;
        }
        return str;
    }

    /* renamed from: b */
    public static void m35743b(String str) {
        f8727a = str;
    }

    /* renamed from: c */
    public static synchronized String m35742c() {
        String str;
        synchronized (C2548i.class) {
            str = f8728b;
        }
        return str;
    }

    /* renamed from: c */
    public static void m35741c(String str) {
        f8728b = str;
    }

    /* renamed from: d */
    public static synchronized String m35740d() {
        String str;
        synchronized (C2548i.class) {
            str = f8730d;
        }
        return str;
    }

    /* renamed from: d */
    public static void m35739d(String str) {
        f8729c = str;
    }

    /* renamed from: e */
    public static synchronized String m35738e() {
        String str;
        synchronized (C2548i.class) {
            str = f8731e;
        }
        return str;
    }

    /* renamed from: e */
    public static void m35737e(String str) {
        f8730d = str;
    }

    /* renamed from: f */
    public static synchronized String m35736f() {
        String str;
        synchronized (C2548i.class) {
            str = f8729c;
        }
        return str;
    }

    /* renamed from: f */
    public static void m35735f(String str) {
        f8731e = str;
    }

    /* renamed from: g */
    public static synchronized C2542c m35734g() {
        C2542c cVar;
        synchronized (C2548i.class) {
            cVar = new C2542c(f8727a, f8728b, f8729c, f8730d, f8731e);
        }
        return cVar;
    }

    /* renamed from: h */
    public static void m35733h() {
        f8732f.clear();
        f8727a = "";
        f8728b = "";
        f8730d = "";
        f8731e = "";
        f8729c = "";
    }
}
