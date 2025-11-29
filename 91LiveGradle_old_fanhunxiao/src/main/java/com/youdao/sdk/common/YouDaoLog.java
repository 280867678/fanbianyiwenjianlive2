package com.youdao.sdk.common;

import android.util.Log;
import java.util.HashMap;
import java.util.Map;
import java.util.logging.Handler;
import java.util.logging.Level;
import java.util.logging.LogManager;
import java.util.logging.LogRecord;
import java.util.logging.Logger;

public class YouDaoLog {
    private static final Logger LOGGER = Logger.getLogger("com.youdao");
    private static final C4840a LOG_HANDLER = new C4840a();

    static {
        LogManager.getLogManager().addLogger(LOGGER);
        LOGGER.addHandler(LOG_HANDLER);
        LOGGER.setLevel(Level.FINE);
    }

    /* renamed from: d */
    public static void m3207d(String str) {
        m3208d(str, null);
    }

    /* renamed from: w */
    public static void m3211w(String str) {
        m3212w(str, null);
    }

    /* renamed from: e */
    public static void m3209e(String str) {
        m3210e(str, null);
    }

    /* renamed from: d */
    public static void m3208d(String str, Throwable th) {
        LOGGER.log(Level.CONFIG, str, th);
    }

    /* renamed from: w */
    public static void m3212w(String str, Throwable th) {
        LOGGER.log(Level.WARNING, str, th);
    }

    /* renamed from: e */
    public static void m3210e(String str, Throwable th) {
        LOGGER.log(Level.SEVERE, str, th);
    }

    /* renamed from: com.youdao.sdk.common.YouDaoLog$a */
    static final class C4840a extends Handler {

        /* renamed from: a */
        private static final Map<Level, Integer> f2936a = new HashMap(7);

        @Override // java.util.logging.Handler
        public void close() {
        }

        public void flush() {
        }

        private C4840a() {
        }

        static {
            f2936a.put(Level.FINEST, 2);
            f2936a.put(Level.FINER, 2);
            f2936a.put(Level.FINE, 2);
            f2936a.put(Level.CONFIG, 3);
            f2936a.put(Level.INFO, 4);
            f2936a.put(Level.WARNING, 5);
            f2936a.put(Level.SEVERE, 6);
        }

        public void publish(LogRecord logRecord) {
            if (isLoggable(logRecord)) {
                int intValue = f2936a.containsKey(logRecord.getLevel()) ? f2936a.get(logRecord.getLevel()).intValue() : 2;
                String str = logRecord.getMessage() + "\n";
                Throwable thrown = logRecord.getThrown();
                if (thrown != null) {
                    str = str + Log.getStackTraceString(thrown);
                }
                Log.println(intValue, "YouDao", str);
            }
        }
    }
}
