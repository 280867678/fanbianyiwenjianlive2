package androidx.tracing;

import android.annotation.SuppressLint;
import android.os.Build;
import android.util.Log;
import androidx.annotation.NonNull;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
public final class Trace {

    /* renamed from: a */
    public static long f5917a;

    /* renamed from: b */
    public static Method f5918b;

    /* renamed from: a */
    public static void m36658a(@NonNull String str) {
        if (Build.VERSION.SDK_INT >= 18) {
            TraceApi18Impl.m36653a(str);
        }
    }

    @SuppressLint({"NewApi"})
    /* renamed from: b */
    public static boolean m36656b() {
        try {
            if (f5918b == null) {
                return android.os.Trace.isEnabled();
            }
        } catch (NoClassDefFoundError | NoSuchMethodError unused) {
        }
        return m36655c();
    }

    /* renamed from: c */
    public static boolean m36655c() {
        if (Build.VERSION.SDK_INT >= 18) {
            try {
                if (f5918b == null) {
                    f5917a = android.os.Trace.class.getField("TRACE_TAG_APP").getLong(null);
                    f5918b = android.os.Trace.class.getMethod("isTagEnabled", Long.TYPE);
                }
                return ((Boolean) f5918b.invoke(null, Long.valueOf(f5917a))).booleanValue();
            } catch (Exception e) {
                m36657a("isTagEnabled", e);
            }
        }
        return false;
    }

    /* renamed from: a */
    public static void m36659a() {
        if (Build.VERSION.SDK_INT >= 18) {
            TraceApi18Impl.m36654a();
        }
    }

    /* renamed from: a */
    public static void m36657a(@NonNull String str, @NonNull Exception exc) {
        if (exc instanceof InvocationTargetException) {
            Throwable cause = exc.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            throw new RuntimeException(cause);
        }
        Log.v("Trace", "Unable to call " + str + " via reflection", exc);
    }
}
