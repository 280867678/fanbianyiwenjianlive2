package com.youdao.sdk.common;

import android.util.Log;
import com.seven.movie.common.utils.IOUtils;
import java.util.HashMap;
import java.util.Map;
import java.util.logging.Handler;
import java.util.logging.Level;
import java.util.logging.LogManager;
import java.util.logging.LogRecord;
import java.util.logging.Logger;

/* loaded from: classes14.dex */
public class YouDaoLog {
    private static final String LOGTAG = "YouDao";
    private static final Logger LOGGER = Logger.getLogger("com.youdao");
    private static final a LOG_HANDLER = new a();

    static {
        LogManager.getLogManager().addLogger(LOGGER);
        LOGGER.addHandler(LOG_HANDLER);
        LOGGER.setLevel(Level.FINE);
    }

    private YouDaoLog() {
    }

    public static void c(String str) {
        c(str, null);
    }

    public static void v(String str) {
        v(str, null);
    }

    public static void d(String str) {
        d(str, null);
    }

    public static void i(String str) {
        i(str, null);
    }

    public static void w(String str) {
        w(str, null);
    }

    public static void e(String str) {
        e(str, null);
    }

    public static void c(String str, Throwable th) {
        LOGGER.log(Level.FINEST, str, th);
    }

    public static void v(String str, Throwable th) {
        LOGGER.log(Level.FINE, str, th);
    }

    public static void d(String str, Throwable th) {
        LOGGER.log(Level.CONFIG, str, th);
    }

    public static void i(String str, Throwable th) {
        LOGGER.log(Level.INFO, str, th);
    }

    public static void w(String str, Throwable th) {
        LOGGER.log(Level.WARNING, str, th);
    }

    public static void e(String str, Throwable th) {
        LOGGER.log(Level.SEVERE, str, th);
    }

    /* loaded from: classes14.dex */
    static final class a extends Handler {
        private static final Map<Level, Integer> a = new HashMap(7);

        @Override // java.util.logging.Handler
        public void close() {
        }

        @Override // java.util.logging.Handler
        public void flush() {
        }

        private a() {
        }

        static {
            a.put(Level.FINEST, 2);
            a.put(Level.FINER, 2);
            a.put(Level.FINE, 2);
            a.put(Level.CONFIG, 3);
            a.put(Level.INFO, 4);
            a.put(Level.WARNING, 5);
            a.put(Level.SEVERE, 6);
        }

        @Override // java.util.logging.Handler
        public void publish(LogRecord logRecord) {
            Throwable thrown;
            if (isLoggable(logRecord)) {
                int intValue = a.containsKey(logRecord.getLevel()) ? a.get(logRecord.getLevel()).intValue() : 2;
                String str = logRecord.getMessage() + IOUtils.LINE_SEPARATOR_UNIX;
                if (logRecord.getThrown() != null) {
                    str = str + Log.getStackTraceString(thrown);
                }
                Log.println(intValue, YouDaoLog.LOGTAG, str);
            }
        }
    }
}
