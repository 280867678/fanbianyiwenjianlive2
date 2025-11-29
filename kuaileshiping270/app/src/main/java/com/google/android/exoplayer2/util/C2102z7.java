package com.google.android.exoplayer2.util;

import android.net.Uri;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.collection.ArraySet;
import com.didi.drouter.loader.host.InterceptorLoader;
import com.didi.drouter.loader.host.RouterLoader;
import com.didi.drouter.loader.host.ServiceLoader;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.CountDownLatch;

/* renamed from: com.google.android.exoplayer2.util.z7 */
/* loaded from: classes6.dex */
public class C2102z7 {
    public static volatile boolean OooO0o;
    public static final Map<String, Object> OooO00o = new ConcurrentHashMap();
    public static Map<Object, C2065y7> OooO0O0 = new ConcurrentHashMap();
    public static final Map<Class<?>, Set<C2065y7>> OooO0OO = new ConcurrentHashMap();
    public static final Set<String> OooO0Oo = new CopyOnWriteArraySet();
    public static final CountDownLatch OooO0o0 = new CountDownLatch(1);

    /* renamed from: com.google.android.exoplayer2.util.z7$OooO00o */
    /* loaded from: classes6.dex */
    public static class OooO00o extends Thread {
        public final /* synthetic */ String OooO0Oo;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO00o(String str, String str2) {
            super(str);
            this.OooO0Oo = str2;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            C2102z7.OooO0oO(this.OooO0Oo);
        }
    }

    public static boolean OooO(String str, Pair... pairArr) {
        try {
            for (Pair pair : pairArr) {
                ((AbstractC1992w7) C1314d8.OooO00o(Class.forName(String.format("com.didi.drouter.loader.%s.%sLoader", str, pair.first)), new Object[0])).load((Map) pair.second);
            }
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    public static void OooO0O0() {
        if (!OooO0o) {
            OooO0OO("host", false);
            try {
                OooO0o0.await();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    public static void OooO0OO(String str, boolean z) {
        if (!OooO0Oo.contains(str)) {
            synchronized (C2102z7.class) {
                if (!OooO0Oo.contains(str)) {
                    OooO0Oo.add(str);
                    if (!z) {
                        OooO0oO(str);
                    } else {
                        new OooO00o("drouter-table-thread", str).start();
                    }
                }
            }
        }
    }

    @NonNull
    public static Map<Object, C2065y7> OooO0Oo() {
        OooO0O0();
        return OooO0O0;
    }

    @NonNull
    public static Set<C2065y7> OooO0o(Class<?> cls) {
        OooO0O0();
        Set<C2065y7> set = OooO0OO.get(cls);
        return set == null ? Collections.emptySet() : set;
    }

    @NonNull
    public static Set<C2065y7> OooO0o0(@NonNull Uri uri) {
        OooO0O0();
        ArraySet arraySet = new ArraySet();
        Object obj = OooO00o.get(C1457h8.OooO0o0(uri));
        if (obj instanceof C2065y7) {
            arraySet.add((C2065y7) obj);
        }
        Map map = (Map) OooO00o.get("RegexRouter");
        if (map != null) {
            for (C2065y7 y7Var : map.values()) {
                if (y7Var.OooOoOO(uri)) {
                    arraySet.add(y7Var);
                }
            }
        }
        return arraySet;
    }

    public static void OooO0oO(String str) {
        boolean z;
        long currentTimeMillis = System.currentTimeMillis();
        if ("host".equals(str)) {
            z = OooO0oo();
            OooO0o = true;
            OooO0o0.countDown();
        } else {
            z = OooO(str, Pair.create("Router", OooO00o), Pair.create("Interceptor", OooO0O0), Pair.create("Service", OooO0OO));
        }
        if (!z) {
            C1387f8.OooO0o0().OooO0OO("DRouterTable in app \"%s\" not found, please apply drouter plugin first.", str);
        }
        C1387f8.OooO0o0().OooO0O0("[===DRouter load complete=== waste time: %sms]", Long.valueOf(System.currentTimeMillis() - currentTimeMillis));
    }

    public static boolean OooO0oo() {
        try {
            new RouterLoader().load(OooO00o);
            new InterceptorLoader().load(OooO0O0);
            new ServiceLoader().load(OooO0OO);
            return true;
        } catch (NoClassDefFoundError unused) {
            return false;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0060, code lost:
        if (r1.remove(com.google.android.exoplayer2.util.C1457h8.OooO0o0(r13.OooO00o)) != null) goto L16;
     */
    @androidx.annotation.MainThread
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static synchronized void OooOO0(com.google.android.exoplayer2.util.C2028x7 r13, com.google.android.exoplayer2.util.AbstractC2064y6 r14) {
        /*
            java.lang.Class<com.google.android.exoplayer2.util.z7> r0 = com.google.android.exoplayer2.util.C2102z7.class
            monitor-enter(r0)
            if (r13 == 0) goto Lae
            if (r14 == 0) goto Lae
            int r1 = com.google.android.exoplayer2.util.C2065y7.OooOo0o     // Catch: java.lang.Throwable -> Lab
            com.google.android.exoplayer2.util.y7 r1 = com.google.android.exoplayer2.util.C2065y7.OooO0o0(r1)     // Catch: java.lang.Throwable -> Lab
            android.net.Uri r2 = r13.OooO00o     // Catch: java.lang.Throwable -> Lab
            java.lang.String r3 = r2.getScheme()     // Catch: java.lang.Throwable -> Lab
            android.net.Uri r2 = r13.OooO00o     // Catch: java.lang.Throwable -> Lab
            java.lang.String r4 = r2.getHost()     // Catch: java.lang.Throwable -> Lab
            android.net.Uri r2 = r13.OooO00o     // Catch: java.lang.Throwable -> Lab
            java.lang.String r5 = r2.getPath()     // Catch: java.lang.Throwable -> Lab
            r6 = 0
            r7 = 0
            java.lang.Class<? extends com.google.android.exoplayer2.util.z6>[] r8 = r13.OooO0O0     // Catch: java.lang.Throwable -> Lab
            java.lang.String[] r9 = r13.OooO0OO     // Catch: java.lang.Throwable -> Lab
            int r10 = r13.OooO0Oo     // Catch: java.lang.Throwable -> Lab
            r11 = 0
            boolean r12 = r13.OooO0o0     // Catch: java.lang.Throwable -> Lab
            r2 = r1
            r2.OooO0OO(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)     // Catch: java.lang.Throwable -> Lab
            boolean r1 = r1.OooOoo0()     // Catch: java.lang.Throwable -> Lab
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L64
            java.util.Map<java.lang.String, java.lang.Object> r1 = com.google.android.exoplayer2.util.C2102z7.OooO00o     // Catch: java.lang.Throwable -> Lab
            java.lang.String r4 = "RegexRouter"
            java.lang.Object r1 = r1.get(r4)     // Catch: java.lang.Throwable -> Lab
            java.util.Map r1 = (java.util.Map) r1     // Catch: java.lang.Throwable -> Lab
            if (r1 == 0) goto L89
            android.net.Uri r4 = r13.OooO00o     // Catch: java.lang.Throwable -> Lab
            java.lang.String r4 = com.google.android.exoplayer2.util.C1457h8.OooO0o0(r4)     // Catch: java.lang.Throwable -> Lab
            java.lang.Object r4 = r1.get(r4)     // Catch: java.lang.Throwable -> Lab
            com.google.android.exoplayer2.util.y7 r4 = (com.google.android.exoplayer2.util.C2065y7) r4     // Catch: java.lang.Throwable -> Lab
            if (r4 == 0) goto L89
            com.google.android.exoplayer2.util.y6 r4 = r4.OooO()     // Catch: java.lang.Throwable -> Lab
            if (r4 != r14) goto L89
            android.net.Uri r4 = r13.OooO00o     // Catch: java.lang.Throwable -> Lab
            java.lang.String r4 = com.google.android.exoplayer2.util.C1457h8.OooO0o0(r4)     // Catch: java.lang.Throwable -> Lab
            java.lang.Object r1 = r1.remove(r4)     // Catch: java.lang.Throwable -> Lab
            if (r1 == 0) goto L89
        L62:
            r1 = 1
            goto L8a
        L64:
            java.util.Map<java.lang.String, java.lang.Object> r1 = com.google.android.exoplayer2.util.C2102z7.OooO00o     // Catch: java.lang.Throwable -> Lab
            android.net.Uri r4 = r13.OooO00o     // Catch: java.lang.Throwable -> Lab
            java.lang.String r4 = com.google.android.exoplayer2.util.C1457h8.OooO0o0(r4)     // Catch: java.lang.Throwable -> Lab
            java.lang.Object r1 = r1.get(r4)     // Catch: java.lang.Throwable -> Lab
            com.google.android.exoplayer2.util.y7 r1 = (com.google.android.exoplayer2.util.C2065y7) r1     // Catch: java.lang.Throwable -> Lab
            if (r1 == 0) goto L89
            com.google.android.exoplayer2.util.y6 r1 = r1.OooO()     // Catch: java.lang.Throwable -> Lab
            if (r1 != r14) goto L89
            java.util.Map<java.lang.String, java.lang.Object> r1 = com.google.android.exoplayer2.util.C2102z7.OooO00o     // Catch: java.lang.Throwable -> Lab
            android.net.Uri r4 = r13.OooO00o     // Catch: java.lang.Throwable -> Lab
            java.lang.String r4 = com.google.android.exoplayer2.util.C1457h8.OooO0o0(r4)     // Catch: java.lang.Throwable -> Lab
            java.lang.Object r1 = r1.remove(r4)     // Catch: java.lang.Throwable -> Lab
            if (r1 == 0) goto L89
            goto L62
        L89:
            r1 = 0
        L8a:
            if (r1 == 0) goto Lae
            com.google.android.exoplayer2.util.f8 r1 = com.google.android.exoplayer2.util.C1387f8.OooO0o0()     // Catch: java.lang.Throwable -> Lab
            java.lang.String r4 = "unregister \"%s\" with handler \"%s\" success"
            r5 = 2
            java.lang.Object[] r5 = new java.lang.Object[r5]     // Catch: java.lang.Throwable -> Lab
            android.net.Uri r13 = r13.OooO00o     // Catch: java.lang.Throwable -> Lab
            java.lang.String r13 = com.google.android.exoplayer2.util.C1457h8.OooO0o0(r13)     // Catch: java.lang.Throwable -> Lab
            r5[r3] = r13     // Catch: java.lang.Throwable -> Lab
            java.lang.Class r13 = r14.getClass()     // Catch: java.lang.Throwable -> Lab
            java.lang.String r13 = r13.getSimpleName()     // Catch: java.lang.Throwable -> Lab
            r5[r2] = r13     // Catch: java.lang.Throwable -> Lab
            r1.OooO0O0(r4, r5)     // Catch: java.lang.Throwable -> Lab
            goto Lae
        Lab:
            r13 = move-exception
            monitor-exit(r0)
            throw r13
        Lae:
            monitor-exit(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.util.C2102z7.OooOO0(com.google.android.exoplayer2.util.x7, com.google.android.exoplayer2.util.y6):void");
    }

    public static synchronized void OooOO0O(C1204a8<?> a8Var, Object obj) {
        synchronized (C2102z7.class) {
            if (!(a8Var == null || obj == null)) {
                Set<C2065y7> set = OooO0OO.get(a8Var.OooO00o);
                if (set != null && set.remove(a8Var.OooO0O0)) {
                    C1387f8.OooO0o0().OooO0O0("unregister \"%s\" with service \"%s\" success", a8Var.OooO00o.getSimpleName(), obj);
                }
            }
        }
    }
}
