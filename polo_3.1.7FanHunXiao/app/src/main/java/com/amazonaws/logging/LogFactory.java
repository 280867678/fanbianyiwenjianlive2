package com.amazonaws.logging;

import java.util.HashMap;
import java.util.Map;
import p067e.p068a.p075o.ApacheCommonsLogging;
import p067e.p068a.p075o.Log;

/* loaded from: classes.dex */
public class LogFactory {

    /* renamed from: a */
    public static final String f249a = "LogFactory";

    /* renamed from: b */
    public static Level f250b;

    /* renamed from: c */
    public static Map<String, Log> f251c = new HashMap();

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

        Level(int i) {
            this.value = i;
        }

        public int getValue() {
            return this.value;
        }
    }

    /* renamed from: a */
    public static synchronized Log m21444a(Class cls) {
        Log a;
        synchronized (LogFactory.class) {
            a = m21443a(m21441b(cls.getSimpleName()));
        }
        return a;
    }

    /* renamed from: b */
    public static Level m21442b() {
        return f250b;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0033 A[Catch: all -> 0x003f, TRY_LEAVE, TryCatch #2 {, blocks: (B:4:0x0003, B:6:0x0011, B:8:0x0017, B:9:0x001c, B:14:0x0029, B:16:0x0033), top: B:25:0x0003 }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static synchronized p067e.p068a.p075o.Log m21443a(java.lang.String r6) {
        /*
            java.lang.Class<com.amazonaws.logging.LogFactory> r0 = com.amazonaws.logging.LogFactory.class
            monitor-enter(r0)
            java.lang.String r6 = m21441b(r6)     // Catch: all -> 0x003f
            java.util.Map<java.lang.String, e.a.o.c> r1 = com.amazonaws.logging.LogFactory.f251c     // Catch: all -> 0x003f
            java.lang.Object r1 = r1.get(r6)     // Catch: all -> 0x003f
            e.a.o.c r1 = (p067e.p068a.p075o.Log) r1     // Catch: all -> 0x003f
            if (r1 != 0) goto L_0x003d
            boolean r2 = m21445a()     // Catch: all -> 0x003f
            if (r2 == 0) goto L_0x0031
            e.a.o.b r2 = new e.a.o.b     // Catch: Exception -> 0x0025, all -> 0x003f
            r2.<init>(r6)     // Catch: Exception -> 0x0025, all -> 0x003f
            java.util.Map<java.lang.String, e.a.o.c> r1 = com.amazonaws.logging.LogFactory.f251c     // Catch: Exception -> 0x0023, all -> 0x003f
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
            java.lang.String r3 = com.amazonaws.logging.LogFactory.f249a     // Catch: all -> 0x003f
            java.lang.String r4 = "Could not create log from org.apache.commons.logging.LogFactory"
            android.util.Log.w(r3, r4, r1)     // Catch: all -> 0x003f
            goto L_0x0021
        L_0x0031:
            if (r1 != 0) goto L_0x003d
            e.a.o.a r1 = new e.a.o.a     // Catch: all -> 0x003f
            r1.<init>(r6)     // Catch: all -> 0x003f
            java.util.Map<java.lang.String, e.a.o.c> r2 = com.amazonaws.logging.LogFactory.f251c     // Catch: all -> 0x003f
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
        throw new UnsupportedOperationException("Method not decompiled: com.amazonaws.logging.LogFactory.m21443a(java.lang.String):e.a.o.c");
    }

    /* renamed from: b */
    public static String m21441b(String str) {
        if (str.length() <= 23) {
            return str;
        }
        if (m21445a()) {
            new ApacheCommonsLogging(f249a).mo10786c("Truncating log tag length as it exceed 23, the limit imposed by Android on certain API Levels");
        } else {
            android.util.Log.w(f249a, "Truncating log tag length as it exceed 23, the limit imposed by Android on certain API Levels");
        }
        return str.substring(0, 23);
    }

    /* renamed from: a */
    public static boolean m21445a() {
        try {
            Class.forName("org.apache.commons.logging.LogFactory");
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        } catch (Exception e) {
            android.util.Log.e(f249a, e.getMessage());
            return false;
        }
    }
}
