package com.alipay.apmobilesecuritysdk.p015e;

import android.content.Context;
import com.alipay.apmobilesecuritysdk.p013c.C0955a;
import com.alipay.security.mobile.module.p017a.C1081a;
import com.slzhibo.library.utils.DateUtils;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.alipay.apmobilesecuritysdk.e.i */
/* loaded from: classes.dex */
public final class C0971i {

    /* renamed from: a */
    private static String f209a = "";

    /* renamed from: b */
    private static String f210b = "";

    /* renamed from: c */
    private static String f211c = "";

    /* renamed from: d */
    private static String f212d = "";

    /* renamed from: e */
    private static String f213e = "";

    /* renamed from: f */
    private static Map<String, String> f214f = new HashMap();

    /* renamed from: a */
    public static synchronized String m2462a(String str) {
        synchronized (C0971i.class) {
            String str2 = "apdidTokenCache" + str;
            if (f214f.containsKey(str2)) {
                String str3 = f214f.get(str2);
                if (C1081a.m2014b(str3)) {
                    return str3;
                }
            }
            return "";
        }
    }

    /* renamed from: a */
    public static synchronized void m2466a() {
        synchronized (C0971i.class) {
        }
    }

    /* renamed from: a */
    public static synchronized void m2464a(C0964b bVar) {
        synchronized (C0971i.class) {
            if (bVar != null) {
                f209a = bVar.f195a;
                f210b = bVar.f196b;
                f211c = bVar.f197c;
            }
        }
    }

    /* renamed from: a */
    public static synchronized void m2463a(C0965c cVar) {
        synchronized (C0971i.class) {
            if (cVar != null) {
                f209a = cVar.f198a;
                f210b = cVar.f199b;
                f212d = cVar.f201d;
                f213e = cVar.f202e;
                f211c = cVar.f200c;
            }
        }
    }

    /* renamed from: a */
    public static synchronized void m2461a(String str, String str2) {
        synchronized (C0971i.class) {
            String str3 = "apdidTokenCache" + str;
            if (f214f.containsKey(str3)) {
                f214f.remove(str3);
            }
            f214f.put(str3, str2);
        }
    }

    /* renamed from: a */
    public static synchronized boolean m2465a(Context context, String str) {
        boolean z;
        synchronized (C0971i.class) {
            long j = DateUtils.ONE_DAY_MILLIONS;
            try {
                long a = C0970h.m2483a(context);
                if (a >= 0) {
                    j = a;
                }
            } catch (Throwable unused) {
            }
            try {
            } catch (Throwable th) {
                C0955a.m2526a(th);
            }
            if (Math.abs(System.currentTimeMillis() - C0970h.m2467h(context, str)) < j) {
                z = true;
            }
            z = false;
        }
        return z;
    }

    /* renamed from: b */
    public static synchronized String m2460b() {
        String str;
        synchronized (C0971i.class) {
            str = f209a;
        }
        return str;
    }

    /* renamed from: b */
    public static void m2459b(String str) {
        f209a = str;
    }

    /* renamed from: c */
    public static synchronized String m2458c() {
        String str;
        synchronized (C0971i.class) {
            str = f210b;
        }
        return str;
    }

    /* renamed from: c */
    public static void m2457c(String str) {
        f210b = str;
    }

    /* renamed from: d */
    public static synchronized String m2456d() {
        String str;
        synchronized (C0971i.class) {
            str = f212d;
        }
        return str;
    }

    /* renamed from: d */
    public static void m2455d(String str) {
        f211c = str;
    }

    /* renamed from: e */
    public static synchronized String m2454e() {
        String str;
        synchronized (C0971i.class) {
            str = f213e;
        }
        return str;
    }

    /* renamed from: e */
    public static void m2453e(String str) {
        f212d = str;
    }

    /* renamed from: f */
    public static synchronized String m2452f() {
        String str;
        synchronized (C0971i.class) {
            str = f211c;
        }
        return str;
    }

    /* renamed from: f */
    public static void m2451f(String str) {
        f213e = str;
    }

    /* renamed from: g */
    public static synchronized C0965c m2450g() {
        C0965c cVar;
        synchronized (C0971i.class) {
            cVar = new C0965c(f209a, f210b, f211c, f212d, f213e);
        }
        return cVar;
    }

    /* renamed from: h */
    public static void m2449h() {
        f214f.clear();
        f209a = "";
        f210b = "";
        f212d = "";
        f213e = "";
        f211c = "";
    }
}
