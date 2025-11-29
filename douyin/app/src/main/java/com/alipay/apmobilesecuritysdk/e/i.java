package com.alipay.apmobilesecuritysdk.e;

import android.content.Context;
import c.a.c.a.a.a.b;
import com.alipay.apmobilesecuritysdk.c.a;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class i {

    /* renamed from: a  reason: collision with root package name */
    private static String f3107a = "";

    /* renamed from: b  reason: collision with root package name */
    private static String f3108b = "";

    /* renamed from: c  reason: collision with root package name */
    private static String f3109c = "";

    /* renamed from: d  reason: collision with root package name */
    private static String f3110d = "";
    private static String e = "";
    private static Map<String, String> f = new HashMap();

    public static synchronized String a(String str) {
        synchronized (i.class) {
            String str2 = "apdidTokenCache" + str;
            if (f.containsKey(str2)) {
                String str3 = f.get(str2);
                if (b.b(str3)) {
                    return str3;
                }
            }
            return "";
        }
    }

    public static synchronized void a() {
        synchronized (i.class) {
        }
    }

    public static synchronized void a(b bVar) {
        synchronized (i.class) {
            if (bVar != null) {
                f3107a = bVar.f3095a;
                f3108b = bVar.f3096b;
                f3109c = bVar.f3097c;
            }
        }
    }

    public static synchronized void a(c cVar) {
        synchronized (i.class) {
            if (cVar != null) {
                f3107a = cVar.f3098a;
                f3108b = cVar.f3099b;
                f3110d = cVar.f3101d;
                e = cVar.e;
                f3109c = cVar.f3100c;
            }
        }
    }

    public static synchronized void a(String str, String str2) {
        synchronized (i.class) {
            String str3 = "apdidTokenCache" + str;
            if (f.containsKey(str3)) {
                f.remove(str3);
            }
            f.put(str3, str2);
        }
    }

    public static synchronized boolean a(Context context, String str) {
        boolean z;
        synchronized (i.class) {
            long j = 86400000;
            try {
                long a2 = h.a(context);
                if (a2 >= 0) {
                    j = a2;
                }
            } catch (Throwable unused) {
            }
            try {
            } catch (Throwable th) {
                a.a(th);
            }
            if (Math.abs(System.currentTimeMillis() - h.h(context, str)) < j) {
                z = true;
            }
            z = false;
        }
        return z;
    }

    public static synchronized String b() {
        String str;
        synchronized (i.class) {
            str = f3107a;
        }
        return str;
    }

    public static void b(String str) {
        f3107a = str;
    }

    public static synchronized String c() {
        String str;
        synchronized (i.class) {
            str = f3108b;
        }
        return str;
    }

    public static void c(String str) {
        f3108b = str;
    }

    public static synchronized String d() {
        String str;
        synchronized (i.class) {
            str = f3110d;
        }
        return str;
    }

    public static void d(String str) {
        f3109c = str;
    }

    public static synchronized String e() {
        String str;
        synchronized (i.class) {
            str = e;
        }
        return str;
    }

    public static void e(String str) {
        f3110d = str;
    }

    public static synchronized String f() {
        String str;
        synchronized (i.class) {
            str = f3109c;
        }
        return str;
    }

    public static void f(String str) {
        e = str;
    }

    public static synchronized c g() {
        c cVar;
        synchronized (i.class) {
            cVar = new c(f3107a, f3108b, f3109c, f3110d, e);
        }
        return cVar;
    }

    public static void h() {
        f.clear();
        f3107a = "";
        f3108b = "";
        f3110d = "";
        e = "";
        f3109c = "";
    }
}
