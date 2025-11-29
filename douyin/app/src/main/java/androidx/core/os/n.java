package androidx.core.os;

import android.os.Build;
import android.os.Trace;
import android.util.Log;
import androidx.annotation.NonNull;
import java.lang.reflect.Method;

/* compiled from: TraceCompat.java */
/* loaded from: classes.dex */
public final class n {

    /* renamed from: a  reason: collision with root package name */
    private static final String f1005a = "TraceCompat";

    /* renamed from: b  reason: collision with root package name */
    private static long f1006b;

    /* renamed from: c  reason: collision with root package name */
    private static Method f1007c;

    /* renamed from: d  reason: collision with root package name */
    private static Method f1008d;
    private static Method e;
    private static Method f;

    static {
        int i = Build.VERSION.SDK_INT;
        if (i >= 18 && i < 29) {
            try {
                f1006b = Trace.class.getField("TRACE_TAG_APP").getLong(null);
                f1007c = Trace.class.getMethod("isTagEnabled", Long.TYPE);
                f1008d = Trace.class.getMethod("asyncTraceBegin", Long.TYPE, String.class, Integer.TYPE);
                e = Trace.class.getMethod("asyncTraceEnd", Long.TYPE, String.class, Integer.TYPE);
                f = Trace.class.getMethod("traceCounter", Long.TYPE, String.class, Integer.TYPE);
            } catch (Exception e2) {
                Log.i(f1005a, "Unable to initialize via reflection.", e2);
            }
        }
    }

    private n() {
    }

    public static void a(@NonNull String str) {
        if (Build.VERSION.SDK_INT >= 18) {
            Trace.beginSection(str);
        }
    }

    public static boolean b() {
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            return Trace.isEnabled();
        }
        if (i >= 18) {
            try {
                return ((Boolean) f1007c.invoke(null, Long.valueOf(f1006b))).booleanValue();
            } catch (Exception unused) {
                Log.v(f1005a, "Unable to invoke isTagEnabled() via reflection.");
            }
        }
        return false;
    }

    public static void c(@NonNull String str, int i) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 29) {
            Trace.setCounter(str, i);
        } else if (i2 >= 18) {
            try {
                f.invoke(null, Long.valueOf(f1006b), str, Integer.valueOf(i));
            } catch (Exception unused) {
                Log.v(f1005a, "Unable to invoke traceCounter() via reflection.");
            }
        }
    }

    public static void a() {
        if (Build.VERSION.SDK_INT >= 18) {
            Trace.endSection();
        }
    }

    public static void a(@NonNull String str, int i) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 29) {
            Trace.beginAsyncSection(str, i);
        } else if (i2 >= 18) {
            try {
                f1008d.invoke(null, Long.valueOf(f1006b), str, Integer.valueOf(i));
            } catch (Exception unused) {
                Log.v(f1005a, "Unable to invoke asyncTraceBegin() via reflection.");
            }
        }
    }

    public static void b(@NonNull String str, int i) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 29) {
            Trace.endAsyncSection(str, i);
        } else if (i2 >= 18) {
            try {
                e.invoke(null, Long.valueOf(f1006b), str, Integer.valueOf(i));
            } catch (Exception unused) {
                Log.v(f1005a, "Unable to invoke endAsyncSection() via reflection.");
            }
        }
    }
}
