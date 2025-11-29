package com.alipay.apmobilesecuritysdk.p064e;

import android.content.Context;
import com.alipay.apmobilesecuritysdk.p062c.C2666a;
import com.alipay.p066b.p067a.p068a.p069a.C2688a;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.alipay.apmobilesecuritysdk.e.i */
/* loaded from: classes2.dex */
public final class C2682i {

    /* renamed from: a */
    private static String f5256a = "";

    /* renamed from: b */
    private static String f5257b = "";

    /* renamed from: c */
    private static String f5258c = "";

    /* renamed from: d */
    private static String f5259d = "";

    /* renamed from: e */
    private static String f5260e = "";

    /* renamed from: f */
    private static Map<String, String> f5261f = new HashMap();

    /* renamed from: a */
    public static synchronized String m67029a(String str) {
        synchronized (C2682i.class) {
            String str2 = "apdidTokenCache" + str;
            if (f5261f.containsKey(str2)) {
                String str3 = f5261f.get(str2);
                if (C2688a.m67000b(str3)) {
                    return str3;
                }
            }
            return "";
        }
    }

    /* renamed from: a */
    public static synchronized void m67033a() {
        synchronized (C2682i.class) {
        }
    }

    /* renamed from: a */
    public static synchronized void m67031a(C2675b bVar) {
        synchronized (C2682i.class) {
            if (bVar != null) {
                f5256a = bVar.f5242a;
                f5257b = bVar.f5243b;
                f5258c = bVar.f5244c;
            }
        }
    }

    /* renamed from: a */
    public static synchronized void m67030a(C2676c cVar) {
        synchronized (C2682i.class) {
            if (cVar != null) {
                f5256a = cVar.f5245a;
                f5257b = cVar.f5246b;
                f5259d = cVar.f5248d;
                f5260e = cVar.f5249e;
                f5258c = cVar.f5247c;
            }
        }
    }

    /* renamed from: a */
    public static synchronized void m67028a(String str, String str2) {
        synchronized (C2682i.class) {
            String str3 = "apdidTokenCache" + str;
            if (f5261f.containsKey(str3)) {
                f5261f.remove(str3);
            }
            f5261f.put(str3, str2);
        }
    }

    /* renamed from: a */
    public static synchronized boolean m67032a(Context context, String str) {
        boolean z;
        synchronized (C2682i.class) {
            long j = 86400000;
            try {
                long a = C2681h.m67050a(context);
                if (a >= 0) {
                    j = a;
                }
            } catch (Throwable unused) {
            }
            try {
            } catch (Throwable th) {
                C2666a.m67093a(th);
            }
            if (Math.abs(System.currentTimeMillis() - C2681h.m67034h(context, str)) < j) {
                z = true;
            }
            z = false;
        }
        return z;
    }

    /* renamed from: b */
    public static synchronized String m67027b() {
        String str;
        synchronized (C2682i.class) {
            str = f5256a;
        }
        return str;
    }

    /* renamed from: b */
    public static void m67026b(String str) {
        f5256a = str;
    }

    /* renamed from: c */
    public static synchronized String m67025c() {
        String str;
        synchronized (C2682i.class) {
            str = f5257b;
        }
        return str;
    }

    /* renamed from: c */
    public static void m67024c(String str) {
        f5257b = str;
    }

    /* renamed from: d */
    public static synchronized String m67023d() {
        String str;
        synchronized (C2682i.class) {
            str = f5259d;
        }
        return str;
    }

    /* renamed from: d */
    public static void m67022d(String str) {
        f5258c = str;
    }

    /* renamed from: e */
    public static synchronized String m67021e() {
        String str;
        synchronized (C2682i.class) {
            str = f5260e;
        }
        return str;
    }

    /* renamed from: e */
    public static void m67020e(String str) {
        f5259d = str;
    }

    /* renamed from: f */
    public static synchronized String m67019f() {
        String str;
        synchronized (C2682i.class) {
            str = f5258c;
        }
        return str;
    }

    /* renamed from: f */
    public static void m67018f(String str) {
        f5260e = str;
    }

    /* renamed from: g */
    public static synchronized C2676c m67017g() {
        C2676c cVar;
        synchronized (C2682i.class) {
            cVar = new C2676c(f5256a, f5257b, f5258c, f5259d, f5260e);
        }
        return cVar;
    }

    /* renamed from: h */
    public static void m67016h() {
        f5261f.clear();
        f5256a = "";
        f5257b = "";
        f5259d = "";
        f5260e = "";
        f5258c = "";
    }
}
