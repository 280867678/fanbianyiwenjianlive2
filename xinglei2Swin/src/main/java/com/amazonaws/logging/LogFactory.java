package com.amazonaws.logging;

import android.util.Log;
import java.util.HashMap;
import java.util.Map;

public class LogFactory {
    private static final String APACHE_COMMONS_LOGGING_LOGFACTORY = "org.apache.commons.logging.LogFactory";
    private static final String TAG = "LogFactory";
    private static Level globalLogLevel;
    private static Map<String, Log> logMap = new HashMap();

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

        private Level(int i) {
            this.value = i;
        }
    }

    public static synchronized Log getLog(Class cls) {
        synchronized (LogFactory.class) {
            cls = getLog(getTruncatedLogTag(cls.getSimpleName()));
        }
        return cls;
    }

    public static synchronized Log getLog(String str) {
        Log log;
        ApacheCommonsLogging apacheCommonsLogging;
        Throwable e;
        synchronized (LogFactory.class) {
            str = getTruncatedLogTag(str);
            log = (Log) logMap.get(str);
            if (log == null) {
                if (checkApacheCommonsLoggingExists()) {
                    try {
                        apacheCommonsLogging = new ApacheCommonsLogging(str);
                        try {
                            logMap.put(str, apacheCommonsLogging);
                        } catch (Exception e2) {
                            e = e2;
                            Log.w(TAG, "Could not create log from org.apache.commons.logging.LogFactory", e);
                            log = apacheCommonsLogging;
                            if (log == null) {
                                log = new AndroidLog(str);
                                logMap.put(str, log);
                            }
                            return log;
                        }
                    } catch (Throwable e3) {
                        Throwable th = e3;
                        apacheCommonsLogging = log;
                        e = th;
                        Log.w(TAG, "Could not create log from org.apache.commons.logging.LogFactory", e);
                        log = apacheCommonsLogging;
                        if (log == null) {
                            log = new AndroidLog(str);
                            logMap.put(str, log);
                        }
                        return log;
                    }
                    log = apacheCommonsLogging;
                }
                if (log == null) {
                    log = new AndroidLog(str);
                    logMap.put(str, log);
                }
            }
        }
        return log;
    }

    public static void setLevel(Level level) {
        globalLogLevel = level;
    }

    public static Level getLevel() {
        return globalLogLevel;
    }

    private static boolean checkApacheCommonsLoggingExists() {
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
        r0 = 0;
        r1 = "org.apache.commons.logging.LogFactory";	 Catch:{ ClassNotFoundException -> 0x0012, Exception -> 0x0008 }
        java.lang.Class.forName(r1);	 Catch:{ ClassNotFoundException -> 0x0012, Exception -> 0x0008 }
        r0 = 1;
        return r0;
    L_0x0008:
        r1 = move-exception;
        r2 = TAG;
        r1 = r1.getMessage();
        android.util.Log.e(r2, r1);
    L_0x0012:
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amazonaws.logging.LogFactory.checkApacheCommonsLoggingExists():boolean");
    }

    private static String getTruncatedLogTag(String str) {
        if (str.length() <= 23) {
            return str;
        }
        String str2 = "Truncating log tag length as it exceed 23, the limit imposed by Android on certain API Levels";
        if (checkApacheCommonsLoggingExists()) {
            new ApacheCommonsLogging(TAG).warn(str2);
        } else {
            Log.w(TAG, str2);
        }
        return str.substring(0, 23);
    }
}
