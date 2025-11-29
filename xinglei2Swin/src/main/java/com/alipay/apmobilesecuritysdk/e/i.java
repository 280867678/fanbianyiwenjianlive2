package com.alipay.apmobilesecuritysdk.e;

import com.alipay.security.mobile.module.a.a;
import java.util.HashMap;
import java.util.Map;

public final class i {
    private static String a = "";
    private static String b = "";
    private static String c = "";
    private static String d = "";
    private static String e = "";
    private static Map<String, String> f = new HashMap();

    public static synchronized String a(String str) {
        synchronized (i.class) {
            StringBuilder stringBuilder = new StringBuilder("apdidTokenCache");
            stringBuilder.append(str);
            str = stringBuilder.toString();
            if (f.containsKey(str)) {
                str = (String) f.get(str);
                if (a.b(str)) {
                    return str;
                }
            }
            str = "";
            return str;
        }
    }

    public static synchronized void a() {
        synchronized (i.class) {
        }
    }

    public static synchronized void a(b bVar) {
        synchronized (i.class) {
            if (bVar != null) {
                a = bVar.a;
                b = bVar.b;
                c = bVar.c;
            }
        }
    }

    public static synchronized void a(c cVar) {
        synchronized (i.class) {
            if (cVar != null) {
                a = cVar.a;
                b = cVar.b;
                d = cVar.d;
                e = cVar.e;
                c = cVar.c;
            }
        }
    }

    public static synchronized void a(String str, String str2) {
        synchronized (i.class) {
            StringBuilder stringBuilder = new StringBuilder("apdidTokenCache");
            stringBuilder.append(str);
            str = stringBuilder.toString();
            if (f.containsKey(str)) {
                f.remove(str);
            }
            f.put(str, str2);
        }
    }

    public static synchronized boolean a(android.content.Context r8, java.lang.String r9) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = com.alipay.apmobilesecuritysdk.e.i.class;
        monitor-enter(r0);
        r1 = 86400000; // 0x5265c00 float:7.82218E-36 double:4.2687272E-316;
        r3 = com.alipay.apmobilesecuritysdk.e.h.a(r8);	 Catch:{ all -> 0x0012 }
        r5 = 0;
        r7 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1));
        if (r7 >= 0) goto L_0x0011;
    L_0x0010:
        goto L_0x0012;
    L_0x0011:
        r1 = r3;
    L_0x0012:
        r3 = java.lang.System.currentTimeMillis();	 Catch:{ all -> 0x0026 }
        r8 = com.alipay.apmobilesecuritysdk.e.h.h(r8, r9);	 Catch:{ all -> 0x0026 }
        r3 = r3 - r8;	 Catch:{ all -> 0x0026 }
        r8 = java.lang.Math.abs(r3);	 Catch:{ all -> 0x0026 }
        r3 = (r8 > r1 ? 1 : (r8 == r1 ? 0 : -1));
        if (r3 >= 0) goto L_0x002a;
    L_0x0023:
        r8 = 1;
    L_0x0024:
        monitor-exit(r0);
        return r8;
    L_0x0026:
        r8 = move-exception;
        com.alipay.apmobilesecuritysdk.c.a.a(r8);	 Catch:{ all -> 0x002c }
    L_0x002a:
        r8 = 0;
        goto L_0x0024;
    L_0x002c:
        r8 = move-exception;
        monitor-exit(r0);
        goto L_0x0030;
    L_0x002f:
        throw r8;
    L_0x0030:
        goto L_0x002f;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.apmobilesecuritysdk.e.i.a(android.content.Context, java.lang.String):boolean");
    }

    public static synchronized String b() {
        String str;
        synchronized (i.class) {
            str = a;
        }
        return str;
    }

    public static void b(String str) {
        a = str;
    }

    public static synchronized String c() {
        String str;
        synchronized (i.class) {
            str = b;
        }
        return str;
    }

    public static void c(String str) {
        b = str;
    }

    public static synchronized String d() {
        String str;
        synchronized (i.class) {
            str = d;
        }
        return str;
    }

    public static void d(String str) {
        c = str;
    }

    public static synchronized String e() {
        String str;
        synchronized (i.class) {
            str = e;
        }
        return str;
    }

    public static void e(String str) {
        d = str;
    }

    public static synchronized String f() {
        String str;
        synchronized (i.class) {
            str = c;
        }
        return str;
    }

    public static void f(String str) {
        e = str;
    }

    public static synchronized c g() {
        c cVar;
        synchronized (i.class) {
            cVar = new c(a, b, c, d, e);
        }
        return cVar;
    }

    public static void h() {
        f.clear();
        String str = "";
        a = str;
        b = str;
        d = str;
        e = str;
        c = str;
    }
}
