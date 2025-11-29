package com.youdao.sdk.p449a;

import android.util.Log;
import java.util.HashMap;
import java.util.Map;
import java.util.logging.Handler;
import java.util.logging.Level;
import java.util.logging.LogManager;
import java.util.logging.LogRecord;
import java.util.logging.Logger;

/* renamed from: com.youdao.sdk.a.h */
/* loaded from: classes5.dex */
public class C17316h {

    /* renamed from: a */
    private static final String f55048a = "YouDao";

    /* renamed from: b */
    private static final Logger f55049b = Logger.getLogger("com.youdao");

    /* renamed from: c */
    private static final C17317a f55050c = new C17317a();

    static {
        LogManager.getLogManager().addLogger(f55049b);
        f55049b.addHandler(f55050c);
        f55049b.setLevel(Level.FINE);
    }

    private C17316h() {
    }

    /* renamed from: a */
    public static void m18791a(String str) {
        m18790a(str, null);
    }

    /* renamed from: b */
    public static void m18789b(String str) {
        m18788b(str, null);
    }

    /* renamed from: c */
    public static void m18787c(String str) {
        m18786c(str, null);
    }

    /* renamed from: d */
    public static void m18785d(String str) {
        m18784d(str, null);
    }

    /* renamed from: e */
    public static void m18783e(String str) {
        m18782e(str, null);
    }

    /* renamed from: f */
    public static void m18781f(String str) {
        m18780f(str, null);
    }

    /* renamed from: a */
    public static void m18790a(String str, Throwable th) {
        f55049b.log(Level.FINEST, str, th);
    }

    /* renamed from: b */
    public static void m18788b(String str, Throwable th) {
        f55049b.log(Level.FINE, str, th);
    }

    /* renamed from: c */
    public static void m18786c(String str, Throwable th) {
        f55049b.log(Level.CONFIG, str, th);
    }

    /* renamed from: d */
    public static void m18784d(String str, Throwable th) {
        f55049b.log(Level.INFO, str, th);
    }

    /* renamed from: e */
    public static void m18782e(String str, Throwable th) {
        f55049b.log(Level.WARNING, str, th);
    }

    /* renamed from: f */
    public static void m18780f(String str, Throwable th) {
        f55049b.log(Level.SEVERE, str, th);
    }

    /* renamed from: com.youdao.sdk.a.h$a */
    /* loaded from: classes5.dex */
    static final class C17317a extends Handler {

        /* renamed from: a */
        private static final Map<Level, Integer> f55051a = new HashMap(7);

        @Override // java.util.logging.Handler
        public void close() {
        }

        @Override // java.util.logging.Handler
        public void flush() {
        }

        private C17317a() {
        }

        static {
            f55051a.put(Level.FINEST, 2);
            f55051a.put(Level.FINER, 2);
            f55051a.put(Level.FINE, 2);
            f55051a.put(Level.CONFIG, 3);
            f55051a.put(Level.INFO, 4);
            f55051a.put(Level.WARNING, 5);
            f55051a.put(Level.SEVERE, 6);
        }

        @Override // java.util.logging.Handler
        public void publish(LogRecord logRecord) {
            Throwable thrown;
            if (isLoggable(logRecord)) {
                int intValue = f55051a.containsKey(logRecord.getLevel()) ? f55051a.get(logRecord.getLevel()).intValue() : 2;
                String str = logRecord.getMessage() + "\n";
                if (logRecord.getThrown() != null) {
                    str = str + Log.getStackTraceString(thrown);
                }
                Log.println(intValue, C17316h.f55048a, str);
            }
        }
    }
}
