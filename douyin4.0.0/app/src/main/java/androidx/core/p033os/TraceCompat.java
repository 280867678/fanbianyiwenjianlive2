package androidx.core.p033os;

import android.os.Build;
import android.os.Trace;
import android.util.Log;
import androidx.annotation.NonNull;
import java.lang.reflect.Method;

/* renamed from: androidx.core.os.n */
/* loaded from: classes.dex */
public final class TraceCompat {

    /* renamed from: a */
    private static final String f4932a = "TraceCompat";

    /* renamed from: b */
    private static long f4933b;

    /* renamed from: c */
    private static Method f4934c;

    /* renamed from: d */
    private static Method f4935d;

    /* renamed from: e */
    private static Method f4936e;

    /* renamed from: f */
    private static Method f4937f;

    static {
        if (Build.VERSION.SDK_INT >= 18 && Build.VERSION.SDK_INT < 29) {
            try {
                f4933b = Trace.class.getField("TRACE_TAG_APP").getLong(null);
                f4934c = Trace.class.getMethod("isTagEnabled", Long.TYPE);
                f4935d = Trace.class.getMethod("asyncTraceBegin", Long.TYPE, String.class, Integer.TYPE);
                f4936e = Trace.class.getMethod("asyncTraceEnd", Long.TYPE, String.class, Integer.TYPE);
                f4937f = Trace.class.getMethod("traceCounter", Long.TYPE, String.class, Integer.TYPE);
            } catch (Exception e) {
                Log.i(f4932a, "Unable to initialize via reflection.", e);
            }
        }
    }

    /* renamed from: a */
    public static boolean m39258a() {
        if (Build.VERSION.SDK_INT >= 29) {
            return Trace.isEnabled();
        }
        if (Build.VERSION.SDK_INT >= 18) {
            try {
                return ((Boolean) f4934c.invoke(null, Long.valueOf(f4933b))).booleanValue();
            } catch (Exception unused) {
                Log.v(f4932a, "Unable to invoke isTagEnabled() via reflection.");
            }
        }
        return false;
    }

    /* renamed from: a */
    public static void m39257a(@NonNull String str) {
        if (Build.VERSION.SDK_INT >= 18) {
            Trace.beginSection(str);
        }
    }

    /* renamed from: b */
    public static void m39255b() {
        if (Build.VERSION.SDK_INT >= 18) {
            Trace.endSection();
        }
    }

    /* renamed from: a */
    public static void m39256a(@NonNull String str, int i) {
        if (Build.VERSION.SDK_INT >= 29) {
            Trace.beginAsyncSection(str, i);
        } else if (Build.VERSION.SDK_INT >= 18) {
            try {
                f4935d.invoke(null, Long.valueOf(f4933b), str, Integer.valueOf(i));
            } catch (Exception unused) {
                Log.v(f4932a, "Unable to invoke asyncTraceBegin() via reflection.");
            }
        }
    }

    /* renamed from: b */
    public static void m39254b(@NonNull String str, int i) {
        if (Build.VERSION.SDK_INT >= 29) {
            Trace.endAsyncSection(str, i);
        } else if (Build.VERSION.SDK_INT >= 18) {
            try {
                f4936e.invoke(null, Long.valueOf(f4933b), str, Integer.valueOf(i));
            } catch (Exception unused) {
                Log.v(f4932a, "Unable to invoke endAsyncSection() via reflection.");
            }
        }
    }

    /* renamed from: c */
    public static void m39253c(@NonNull String str, int i) {
        if (Build.VERSION.SDK_INT >= 29) {
            Trace.setCounter(str, i);
        } else if (Build.VERSION.SDK_INT >= 18) {
            try {
                f4937f.invoke(null, Long.valueOf(f4933b), str, Integer.valueOf(i));
            } catch (Exception unused) {
                Log.v(f4932a, "Unable to invoke traceCounter() via reflection.");
            }
        }
    }

    private TraceCompat() {
    }
}
