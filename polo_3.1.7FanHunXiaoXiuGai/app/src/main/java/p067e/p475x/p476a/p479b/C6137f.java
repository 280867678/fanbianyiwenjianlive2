package p067e.p475x.p476a.p479b;

import android.util.Log;
import com.tencent.qcloud.core.util.IOUtils;
import java.util.HashMap;
import java.util.Map;
import java.util.logging.Handler;
import java.util.logging.Level;
import java.util.logging.LogManager;
import java.util.logging.LogRecord;
import java.util.logging.Logger;

/* renamed from: e.x.a.b.f */
/* loaded from: classes2.dex */
public class C6137f {

    /* renamed from: a */
    public static final Logger f20521a = Logger.getLogger("com.youdao");

    /* renamed from: b */
    public static final C6138a f20522b = new C6138a();

    /* renamed from: e.x.a.b.f$a */
    /* loaded from: classes2.dex */
    public static final class C6138a extends Handler {

        /* renamed from: a */
        public static final Map<Level, Integer> f20523a = new HashMap(7);

        static {
            f20523a.put(Level.FINEST, 2);
            f20523a.put(Level.FINER, 2);
            f20523a.put(Level.FINE, 2);
            f20523a.put(Level.CONFIG, 3);
            f20523a.put(Level.INFO, 4);
            f20523a.put(Level.WARNING, 5);
            f20523a.put(Level.SEVERE, 6);
        }

        public C6138a() {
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
                int intValue = f20523a.containsKey(logRecord.getLevel()) ? f20523a.get(logRecord.getLevel()).intValue() : 2;
                String str = logRecord.getMessage() + IOUtils.LINE_SEPARATOR_UNIX;
                if (logRecord.getThrown() != null) {
                    str = str + Log.getStackTraceString(thrown);
                }
                Log.println(intValue, "YouDao", str);
            }
        }
    }

    static {
        LogManager.getLogManager().addLogger(f20521a);
        f20521a.addHandler(f20522b);
        f20521a.setLevel(Level.FINE);
    }

    /* renamed from: a */
    public static void m728a(String str) {
        m727a(str, null);
    }

    /* renamed from: b */
    public static void m726b(String str) {
        m725b(str, null);
    }

    /* renamed from: c */
    public static void m724c(String str) {
        m723c(str, null);
    }

    /* renamed from: a */
    public static void m727a(String str, Throwable th) {
        f20521a.log(Level.CONFIG, str, th);
    }

    /* renamed from: b */
    public static void m725b(String str, Throwable th) {
        f20521a.log(Level.SEVERE, str, th);
    }

    /* renamed from: c */
    public static void m723c(String str, Throwable th) {
        f20521a.log(Level.WARNING, str, th);
    }
}
