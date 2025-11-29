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

public class YouDaoLog {
    private static final Logger LOGGER = Logger.getLogger("com.youdao");
    private static final String LOGTAG = "YouDao";
    private static final a LOG_HANDLER = new a();

    static final class a extends Handler {
        private static final Map<Level, Integer> a = new HashMap(7);

        public void close() {
        }

        public void flush() {
        }

        private a() {
        }

        static {
            Map map = a;
            Level level = Level.FINEST;
            Integer valueOf = Integer.valueOf(2);
            map.put(level, valueOf);
            a.put(Level.FINER, valueOf);
            a.put(Level.FINE, valueOf);
            a.put(Level.CONFIG, Integer.valueOf(3));
            a.put(Level.INFO, Integer.valueOf(4));
            a.put(Level.WARNING, Integer.valueOf(5));
            a.put(Level.SEVERE, Integer.valueOf(6));
        }

        public void publish(LogRecord logRecord) {
            if (isLoggable(logRecord)) {
                int intValue = a.containsKey(logRecord.getLevel()) ? ((Integer) a.get(logRecord.getLevel())).intValue() : 2;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(logRecord.getMessage());
                stringBuilder.append(IOUtils.LINE_SEPARATOR_UNIX);
                String stringBuilder2 = stringBuilder.toString();
                logRecord = logRecord.getThrown();
                if (logRecord != null) {
                    StringBuilder stringBuilder3 = new StringBuilder();
                    stringBuilder3.append(stringBuilder2);
                    stringBuilder3.append(Log.getStackTraceString(logRecord));
                    stringBuilder2 = stringBuilder3.toString();
                }
                Log.println(intValue, YouDaoLog.LOGTAG, stringBuilder2);
            }
        }
    }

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
}
