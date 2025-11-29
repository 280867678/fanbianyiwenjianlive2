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

/* loaded from: classes10.dex */
public class YouDaoLog {
    private static final String LOGTAG = "YouDao";
    private static final Logger LOGGER = Logger.getLogger("com.youdao");
    private static final C8960a LOG_HANDLER = new C8960a();

    static {
        LogManager.getLogManager().addLogger(LOGGER);
        LOGGER.addHandler(LOG_HANDLER);
        LOGGER.setLevel(Level.FINE);
    }

    private YouDaoLog() {
    }

    /* renamed from: c */
    public static void m164c(String str) {
        m163c(str, null);
    }

    /* renamed from: v */
    public static void m156v(String str) {
        m155v(str, null);
    }

    /* renamed from: d */
    public static void m162d(String str) {
        m161d(str, null);
    }

    /* renamed from: i */
    public static void m158i(String str) {
        m157i(str, null);
    }

    /* renamed from: w */
    public static void m154w(String str) {
        m153w(str, null);
    }

    /* renamed from: e */
    public static void m160e(String str) {
        m159e(str, null);
    }

    /* renamed from: c */
    public static void m163c(String str, Throwable th) {
        LOGGER.log(Level.FINEST, str, th);
    }

    /* renamed from: v */
    public static void m155v(String str, Throwable th) {
        LOGGER.log(Level.FINE, str, th);
    }

    /* renamed from: d */
    public static void m161d(String str, Throwable th) {
        LOGGER.log(Level.CONFIG, str, th);
    }

    /* renamed from: i */
    public static void m157i(String str, Throwable th) {
        LOGGER.log(Level.INFO, str, th);
    }

    /* renamed from: w */
    public static void m153w(String str, Throwable th) {
        LOGGER.log(Level.WARNING, str, th);
    }

    /* renamed from: e */
    public static void m159e(String str, Throwable th) {
        LOGGER.log(Level.SEVERE, str, th);
    }

    /* renamed from: com.youdao.sdk.common.YouDaoLog$a */
    /* loaded from: classes10.dex */
    static final class C8960a extends Handler {

        /* renamed from: a */
        private static final Map<Level, Integer> f4221a = new HashMap(7);

        @Override // java.util.logging.Handler
        public void close() {
        }

        @Override // java.util.logging.Handler
        public void flush() {
        }

        private C8960a() {
        }

        static {
            f4221a.put(Level.FINEST, 2);
            f4221a.put(Level.FINER, 2);
            f4221a.put(Level.FINE, 2);
            f4221a.put(Level.CONFIG, 3);
            f4221a.put(Level.INFO, 4);
            f4221a.put(Level.WARNING, 5);
            f4221a.put(Level.SEVERE, 6);
        }

        @Override // java.util.logging.Handler
        public void publish(LogRecord logRecord) {
            Throwable thrown;
            if (isLoggable(logRecord)) {
                int intValue = f4221a.containsKey(logRecord.getLevel()) ? f4221a.get(logRecord.getLevel()).intValue() : 2;
                String str = logRecord.getMessage() + IOUtils.LINE_SEPARATOR_UNIX;
                if (logRecord.getThrown() != null) {
                    str = str + Log.getStackTraceString(thrown);
                }
                Log.println(intValue, YouDaoLog.LOGTAG, str);
            }
        }
    }
}
