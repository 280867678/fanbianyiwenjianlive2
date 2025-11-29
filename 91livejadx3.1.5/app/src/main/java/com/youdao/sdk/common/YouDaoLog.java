package com.youdao.sdk.common;

import android.util.Log;
import java.util.HashMap;
import java.util.Map;
import java.util.logging.Handler;
import java.util.logging.Level;
import java.util.logging.LogManager;
import java.util.logging.LogRecord;
import java.util.logging.Logger;

/* loaded from: classes3.dex */
public class YouDaoLog {
    private static final Logger LOGGER = Logger.getLogger("com.youdao");
    private static final a LOG_HANDLER = new a();

    static {
        LogManager.getLogManager().addLogger(LOGGER);
        LOGGER.addHandler(LOG_HANDLER);
        LOGGER.setLevel(Level.FINE);
    }

    public static void d(String str) {
        d(str, null);
    }

    public static void w(String str) {
        w(str, null);
    }

    public static void e(String str) {
        e(str, null);
    }

    public static void d(String str, Throwable th) {
        LOGGER.log(Level.CONFIG, str, th);
    }

    public static void w(String str, Throwable th) {
        LOGGER.log(Level.WARNING, str, th);
    }

    public static void e(String str, Throwable th) {
        LOGGER.log(Level.SEVERE, str, th);
    }

    /* loaded from: classes3.dex */
    static final class a extends Handler {

        /* renamed from: a  reason: collision with root package name */
        private static final Map<Level, Integer> f1017a = new HashMap(7);

        @Override // java.util.logging.Handler
        public void close() {
        }

        @Override // java.util.logging.Handler
        public void flush() {
        }

        private a() {
        }

        static {
            f1017a.put(Level.FINEST, 2);
            f1017a.put(Level.FINER, 2);
            f1017a.put(Level.FINE, 2);
            f1017a.put(Level.CONFIG, 3);
            f1017a.put(Level.INFO, 4);
            f1017a.put(Level.WARNING, 5);
            f1017a.put(Level.SEVERE, 6);
        }

        @Override // java.util.logging.Handler
        public void publish(LogRecord logRecord) {
            Throwable thrown;
            if (isLoggable(logRecord)) {
                int intValue = f1017a.containsKey(logRecord.getLevel()) ? f1017a.get(logRecord.getLevel()).intValue() : 2;
                String str = logRecord.getMessage() + "\n";
                if (logRecord.getThrown() != null) {
                    str = str + Log.getStackTraceString(thrown);
                }
                Log.println(intValue, "YouDao", str);
            }
        }
    }
}
