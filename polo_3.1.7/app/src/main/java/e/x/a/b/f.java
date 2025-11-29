package e.x.a.b;

import android.util.Log;
import com.tencent.qcloud.core.util.IOUtils;
import java.util.HashMap;
import java.util.Map;
import java.util.logging.Handler;
import java.util.logging.Level;
import java.util.logging.LogManager;
import java.util.logging.LogRecord;
import java.util.logging.Logger;

/* loaded from: classes2.dex */
public class f {

    /* renamed from: a  reason: collision with root package name */
    public static final Logger f14258a = Logger.getLogger("com.youdao");

    /* renamed from: b  reason: collision with root package name */
    public static final a f14259b = new a();

    /* loaded from: classes2.dex */
    public static final class a extends Handler {

        /* renamed from: a  reason: collision with root package name */
        public static final Map<Level, Integer> f14260a = new HashMap(7);

        static {
            f14260a.put(Level.FINEST, 2);
            f14260a.put(Level.FINER, 2);
            f14260a.put(Level.FINE, 2);
            f14260a.put(Level.CONFIG, 3);
            f14260a.put(Level.INFO, 4);
            f14260a.put(Level.WARNING, 5);
            f14260a.put(Level.SEVERE, 6);
        }

        public a() {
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
                int intValue = f14260a.containsKey(logRecord.getLevel()) ? f14260a.get(logRecord.getLevel()).intValue() : 2;
                String str = logRecord.getMessage() + IOUtils.LINE_SEPARATOR_UNIX;
                if (logRecord.getThrown() != null) {
                    str = str + Log.getStackTraceString(thrown);
                }
                Log.println(intValue, "YouDao", str);
            }
        }
    }

    static {
        LogManager.getLogManager().addLogger(f14258a);
        f14258a.addHandler(f14259b);
        f14258a.setLevel(Level.FINE);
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
        f14258a.log(Level.CONFIG, str, th);
    }

    public static void b(String str, Throwable th) {
        f14258a.log(Level.SEVERE, str, th);
    }

    public static void c(String str, Throwable th) {
        f14258a.log(Level.WARNING, str, th);
    }
}
