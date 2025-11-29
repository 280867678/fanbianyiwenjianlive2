package com.amazonaws.logging;

import android.util.Log;
import e.a.o.b;
import e.a.o.c;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class LogFactory {

    /* renamed from: a  reason: collision with root package name */
    public static final String f103a = "LogFactory";

    /* renamed from: b  reason: collision with root package name */
    public static Level f104b;

    /* renamed from: c  reason: collision with root package name */
    public static Map<String, c> f105c = new HashMap();

    /* loaded from: classes.dex */
    public enum Level {
        ALL(Integer.MIN_VALUE),
        TRACE(0),
        DEBUG(1),
        INFO(2),
        WARN(3),
        ERROR(4),
        OFF(Integer.MAX_VALUE);
        
        public int value;

        Level(int i2) {
            this.value = i2;
        }

        public int getValue() {
            return this.value;
        }
    }

    public static synchronized c a(Class cls) {
        c a2;
        synchronized (LogFactory.class) {
            a2 = a(b(cls.getSimpleName()));
        }
        return a2;
    }

    public static Level b() {
        return f104b;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0033 A[Catch: all -> 0x003f, TRY_LEAVE, TryCatch #2 {, blocks: (B:4:0x0003, B:6:0x0011, B:8:0x0017, B:9:0x001c, B:14:0x0029, B:16:0x0033), top: B:25:0x0003 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static synchronized e.a.o.c a(java.lang.String r6) {
        /*
            java.lang.Class<com.amazonaws.logging.LogFactory> r0 = com.amazonaws.logging.LogFactory.class
            monitor-enter(r0)
            java.lang.String r6 = b(r6)     // Catch: all -> 0x003f
            java.util.Map<java.lang.String, e.a.o.c> r1 = com.amazonaws.logging.LogFactory.f105c     // Catch: all -> 0x003f
            java.lang.Object r1 = r1.get(r6)     // Catch: all -> 0x003f
            e.a.o.c r1 = (e.a.o.c) r1     // Catch: all -> 0x003f
            if (r1 != 0) goto L_0x003d
            boolean r2 = a()     // Catch: all -> 0x003f
            if (r2 == 0) goto L_0x0031
            e.a.o.b r2 = new e.a.o.b     // Catch: Exception -> 0x0025, all -> 0x003f
            r2.<init>(r6)     // Catch: Exception -> 0x0025, all -> 0x003f
            java.util.Map<java.lang.String, e.a.o.c> r1 = com.amazonaws.logging.LogFactory.f105c     // Catch: Exception -> 0x0023, all -> 0x003f
            r1.put(r6, r2)     // Catch: Exception -> 0x0023, all -> 0x003f
        L_0x0021:
            r1 = r2
            goto L_0x0031
        L_0x0023:
            r1 = move-exception
            goto L_0x0029
        L_0x0025:
            r2 = move-exception
            r5 = r2
            r2 = r1
            r1 = r5
        L_0x0029:
            java.lang.String r3 = com.amazonaws.logging.LogFactory.f103a     // Catch: all -> 0x003f
            java.lang.String r4 = "Could not create log from org.apache.commons.logging.LogFactory"
            android.util.Log.w(r3, r4, r1)     // Catch: all -> 0x003f
            goto L_0x0021
        L_0x0031:
            if (r1 != 0) goto L_0x003d
            e.a.o.a r1 = new e.a.o.a     // Catch: all -> 0x003f
            r1.<init>(r6)     // Catch: all -> 0x003f
            java.util.Map<java.lang.String, e.a.o.c> r2 = com.amazonaws.logging.LogFactory.f105c     // Catch: all -> 0x003f
            r2.put(r6, r1)     // Catch: all -> 0x003f
        L_0x003d:
            monitor-exit(r0)
            return r1
        L_0x003f:
            r6 = move-exception
            monitor-exit(r0)
            goto L_0x0043
        L_0x0042:
            throw r6
        L_0x0043:
            goto L_0x0042
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amazonaws.logging.LogFactory.a(java.lang.String):e.a.o.c");
    }

    public static String b(String str) {
        if (str.length() <= 23) {
            return str;
        }
        if (a()) {
            new b(f103a).c("Truncating log tag length as it exceed 23, the limit imposed by Android on certain API Levels");
        } else {
            Log.w(f103a, "Truncating log tag length as it exceed 23, the limit imposed by Android on certain API Levels");
        }
        return str.substring(0, 23);
    }

    public static boolean a() {
        try {
            Class.forName("org.apache.commons.logging.LogFactory");
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        } catch (Exception e2) {
            Log.e(f103a, e2.getMessage());
            return false;
        }
    }
}
