package com.amazonaws.logging;

import android.util.Log;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class LogFactory {
    private static final String APACHE_COMMONS_LOGGING_LOGFACTORY = "org.apache.commons.logging.LogFactory";
    private static final String TAG = "LogFactory";
    private static Level globalLogLevel;
    private static Map<String, Log> logMap = new HashMap();

    public static synchronized Log getLog(Class cls) {
        Log log;
        synchronized (LogFactory.class) {
            log = getLog(getTruncatedLogTag(cls.getSimpleName()));
        }
        return log;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0033 A[Catch: all -> 0x003f, TRY_LEAVE, TryCatch #2 {, blocks: (B:4:0x0003, B:6:0x0011, B:8:0x0017, B:9:0x001c, B:14:0x0029, B:16:0x0033), top: B:25:0x0003 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static synchronized com.amazonaws.logging.Log getLog(java.lang.String r6) {
        /*
            java.lang.Class<com.amazonaws.logging.LogFactory> r0 = com.amazonaws.logging.LogFactory.class
            monitor-enter(r0)
            java.lang.String r6 = getTruncatedLogTag(r6)     // Catch: all -> 0x003f
            java.util.Map<java.lang.String, com.amazonaws.logging.Log> r1 = com.amazonaws.logging.LogFactory.logMap     // Catch: all -> 0x003f
            java.lang.Object r1 = r1.get(r6)     // Catch: all -> 0x003f
            com.amazonaws.logging.Log r1 = (com.amazonaws.logging.Log) r1     // Catch: all -> 0x003f
            if (r1 != 0) goto L_0x003d
            boolean r2 = checkApacheCommonsLoggingExists()     // Catch: all -> 0x003f
            if (r2 == 0) goto L_0x0031
            com.amazonaws.logging.ApacheCommonsLogging r2 = new com.amazonaws.logging.ApacheCommonsLogging     // Catch: Exception -> 0x0025, all -> 0x003f
            r2.<init>(r6)     // Catch: Exception -> 0x0025, all -> 0x003f
            java.util.Map<java.lang.String, com.amazonaws.logging.Log> r1 = com.amazonaws.logging.LogFactory.logMap     // Catch: Exception -> 0x0023, all -> 0x003f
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
            java.lang.String r3 = com.amazonaws.logging.LogFactory.TAG     // Catch: all -> 0x003f
            java.lang.String r4 = "Could not create log from org.apache.commons.logging.LogFactory"
            android.util.Log.w(r3, r4, r1)     // Catch: all -> 0x003f
            goto L_0x0021
        L_0x0031:
            if (r1 != 0) goto L_0x003d
            com.amazonaws.logging.AndroidLog r1 = new com.amazonaws.logging.AndroidLog     // Catch: all -> 0x003f
            r1.<init>(r6)     // Catch: all -> 0x003f
            java.util.Map<java.lang.String, com.amazonaws.logging.Log> r2 = com.amazonaws.logging.LogFactory.logMap     // Catch: all -> 0x003f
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
        throw new UnsupportedOperationException("Method not decompiled: com.amazonaws.logging.LogFactory.getLog(java.lang.String):com.amazonaws.logging.Log");
    }

    public static void setLevel(Level level) {
        globalLogLevel = level;
    }

    public static Level getLevel() {
        return globalLogLevel;
    }

    private static boolean checkApacheCommonsLoggingExists() {
        try {
            Class.forName(APACHE_COMMONS_LOGGING_LOGFACTORY);
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        } catch (Exception e) {
            Log.e(TAG, e.getMessage());
            return false;
        }
    }

    private static String getTruncatedLogTag(String str) {
        if (str.length() <= 23) {
            return str;
        }
        if (checkApacheCommonsLoggingExists()) {
            new ApacheCommonsLogging(TAG).warn("Truncating log tag length as it exceed 23, the limit imposed by Android on certain API Levels");
        } else {
            Log.w(TAG, "Truncating log tag length as it exceed 23, the limit imposed by Android on certain API Levels");
        }
        return str.substring(0, 23);
    }

    /* loaded from: classes.dex */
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
