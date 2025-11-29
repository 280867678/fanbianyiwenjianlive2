package com.amazonaws.logging;

import android.util.Log;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes2.dex */
public class LogFactory {

    /* renamed from: a */
    private static final String f6422a = "LogFactory";

    /* renamed from: b */
    private static final String f6423b = "org.apache.commons.logging.LogFactory";

    /* renamed from: c */
    private static Level f6424c;

    /* renamed from: d */
    private static Map<String, Log> f6425d = new HashMap();

    /* renamed from: a */
    public static synchronized Log m65837a(Class cls) {
        Log a;
        synchronized (LogFactory.class) {
            a = m65836a(m65834b(cls.getSimpleName()));
        }
        return a;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0033 A[Catch: all -> 0x003f, TRY_LEAVE, TryCatch #2 {, blocks: (B:4:0x0003, B:6:0x0011, B:8:0x0017, B:9:0x001c, B:14:0x0029, B:16:0x0033), top: B:25:0x0003 }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static synchronized com.amazonaws.logging.Log m65836a(java.lang.String r6) {
        /*
            java.lang.Class<com.amazonaws.logging.LogFactory> r0 = com.amazonaws.logging.LogFactory.class
            monitor-enter(r0)
            java.lang.String r6 = m65834b(r6)     // Catch: java.lang.Throwable -> L3f
            java.util.Map<java.lang.String, com.amazonaws.logging.Log> r1 = com.amazonaws.logging.LogFactory.f6425d     // Catch: java.lang.Throwable -> L3f
            java.lang.Object r1 = r1.get(r6)     // Catch: java.lang.Throwable -> L3f
            com.amazonaws.logging.Log r1 = (com.amazonaws.logging.Log) r1     // Catch: java.lang.Throwable -> L3f
            if (r1 != 0) goto L3d
            boolean r2 = m65835b()     // Catch: java.lang.Throwable -> L3f
            if (r2 == 0) goto L31
            com.amazonaws.logging.ApacheCommonsLogging r2 = new com.amazonaws.logging.ApacheCommonsLogging     // Catch: java.lang.Exception -> L25 java.lang.Throwable -> L3f
            r2.<init>(r6)     // Catch: java.lang.Exception -> L25 java.lang.Throwable -> L3f
            java.util.Map<java.lang.String, com.amazonaws.logging.Log> r1 = com.amazonaws.logging.LogFactory.f6425d     // Catch: java.lang.Exception -> L23 java.lang.Throwable -> L3f
            r1.put(r6, r2)     // Catch: java.lang.Exception -> L23 java.lang.Throwable -> L3f
        L21:
            r1 = r2
            goto L31
        L23:
            r1 = move-exception
            goto L29
        L25:
            r2 = move-exception
            r5 = r2
            r2 = r1
            r1 = r5
        L29:
            java.lang.String r3 = com.amazonaws.logging.LogFactory.f6422a     // Catch: java.lang.Throwable -> L3f
            java.lang.String r4 = "Could not create log from org.apache.commons.logging.LogFactory"
            android.util.Log.w(r3, r4, r1)     // Catch: java.lang.Throwable -> L3f
            goto L21
        L31:
            if (r1 != 0) goto L3d
            com.amazonaws.logging.AndroidLog r1 = new com.amazonaws.logging.AndroidLog     // Catch: java.lang.Throwable -> L3f
            r1.<init>(r6)     // Catch: java.lang.Throwable -> L3f
            java.util.Map<java.lang.String, com.amazonaws.logging.Log> r2 = com.amazonaws.logging.LogFactory.f6425d     // Catch: java.lang.Throwable -> L3f
            r2.put(r6, r1)     // Catch: java.lang.Throwable -> L3f
        L3d:
            monitor-exit(r0)
            return r1
        L3f:
            r6 = move-exception
            monitor-exit(r0)
            goto L43
        L42:
            throw r6
        L43:
            goto L42
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amazonaws.logging.LogFactory.m65836a(java.lang.String):com.amazonaws.logging.Log");
    }

    /* renamed from: a */
    public static void m65838a(Level level) {
        f6424c = level;
    }

    /* renamed from: a */
    public static Level m65839a() {
        return f6424c;
    }

    /* renamed from: b */
    private static boolean m65835b() {
        try {
            Class.forName(f6423b);
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        } catch (Exception e) {
            Log.e(f6422a, e.getMessage());
            return false;
        }
    }

    /* renamed from: b */
    private static String m65834b(String str) {
        if (str.length() <= 23) {
            return str;
        }
        if (m65835b()) {
            new ApacheCommonsLogging(f6422a).mo65844d("Truncating log tag length as it exceed 23, the limit imposed by Android on certain API Levels");
        } else {
            Log.w(f6422a, "Truncating log tag length as it exceed 23, the limit imposed by Android on certain API Levels");
        }
        return str.substring(0, 23);
    }

    /* loaded from: classes2.dex */
    public enum Level {
        ALL(Integer.MIN_VALUE),
        TRACE(0),
        DEBUG(1),
        INFO(2),
        WARN(3),
        ERROR(4),
        OFF(Integer.MAX_VALUE);
        
        private int value;

        public int getValue() {
            return this.value;
        }

        Level(int i) {
            this.value = i;
        }
    }
}
