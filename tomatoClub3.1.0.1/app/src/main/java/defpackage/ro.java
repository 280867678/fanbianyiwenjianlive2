package defpackage;

import android.util.Log;
import java.util.HashMap;
import java.util.Map;
import java.util.logging.Handler;
import java.util.logging.Level;
import java.util.logging.LogManager;
import java.util.logging.LogRecord;
import java.util.logging.Logger;

/* renamed from: ro  reason: default package */
/* loaded from: classes2.dex */
public class ro {
    private static final Logger a = Logger.getLogger("com.youdao");
    private static final a b = new a();

    /* renamed from: ro$a */
    /* loaded from: classes2.dex */
    static final class a extends Handler {
        private static final Map<Level, Integer> a = new HashMap(7);

        static {
            a.put(Level.FINEST, 2);
            a.put(Level.FINER, 2);
            a.put(Level.FINE, 2);
            a.put(Level.CONFIG, 3);
            a.put(Level.INFO, 4);
            a.put(Level.WARNING, 5);
            a.put(Level.SEVERE, 6);
        }

        private a() {
        }

        @Override // java.util.logging.Handler
        public void close() {
        }

        @Override // java.util.logging.Handler
        public void flush() {
        }

        @Override // java.util.logging.Handler
        public void publish(LogRecord logRecord) {
            Throwable thrown;
            if (isLoggable(logRecord)) {
                int intValue = a.containsKey(logRecord.getLevel()) ? a.get(logRecord.getLevel()).intValue() : 2;
                String str = logRecord.getMessage() + "\n";
                if (logRecord.getThrown() != null) {
                    str = str + Log.getStackTraceString(thrown);
                }
                Log.println(intValue, "YouDao", str);
            }
        }
    }

    static {
        LogManager.getLogManager().addLogger(a);
        a.addHandler(b);
        a.setLevel(Level.FINE);
    }

    public static void a(String str) {
        a(str, null);
    }

    public static void b(String str) {
        b(str, null);
    }

    public static void c(String str) {
        c(str, null);
    }

    public static void a(String str, Throwable th) {
        a.log(Level.CONFIG, str, th);
    }

    public static void b(String str, Throwable th) {
        a.log(Level.SEVERE, str, th);
    }

    public static void c(String str, Throwable th) {
        a.log(Level.WARNING, str, th);
    }
}
