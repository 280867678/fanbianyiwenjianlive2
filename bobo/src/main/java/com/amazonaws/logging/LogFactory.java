package com.amazonaws.logging;

import android.util.Log;
import java.util.HashMap;
import java.util.Map;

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

    /* JADX WARNING: Removed duplicated region for block: B:17:0x0033  */
    public static synchronized Log getLog(String str) {
        Log log;
        Log log2;
        Exception e;
        synchronized (LogFactory.class) {
            String truncatedLogTag = getTruncatedLogTag(str);
            log = logMap.get(truncatedLogTag);
            if (log == null) {
                if (checkApacheCommonsLoggingExists()) {
                    try {
                        log2 = new ApacheCommonsLogging(truncatedLogTag);
                        try {
                            logMap.put(truncatedLogTag, log2);
                        } catch (Exception e2) {
                            e = e2;
                            Log.w(TAG, "Could not create log from org.apache.commons.logging.LogFactory", e);
                            log = log2;
                            if (log == null) {
                            }
                            return log;
                        }
                    } catch (Exception e3) {
                        log2 = log;
                        e = e3;
                        Log.w(TAG, "Could not create log from org.apache.commons.logging.LogFactory", e);
                        log = log2;
                        if (log == null) {
                        }
                        return log;
                    }
                    log = log2;
                }
                if (log == null) {
                    log = new AndroidLog(truncatedLogTag);
                    logMap.put(truncatedLogTag, log);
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
}
