package androidx.core.p007os;

import android.os.Build;
import android.os.Trace;
import android.util.Log;
import androidx.annotation.NonNull;
import java.lang.reflect.Method;

@Deprecated
/* renamed from: androidx.core.os.TraceCompat */
/* loaded from: classes.dex */
public final class TraceCompat {

    /* renamed from: a */
    public static long f3387a;

    /* renamed from: b */
    public static Method f3388b;

    /* renamed from: c */
    public static Method f3389c;

    /* renamed from: d */
    public static Method f3390d;

    /* renamed from: e */
    public static Method f3391e;

    static {
        int i = Build.VERSION.SDK_INT;
        if (i >= 18 && i < 29) {
            try {
                f3387a = Trace.class.getField("TRACE_TAG_APP").getLong(null);
                f3388b = Trace.class.getMethod("isTagEnabled", Long.TYPE);
                f3389c = Trace.class.getMethod("asyncTraceBegin", Long.TYPE, String.class, Integer.TYPE);
                f3390d = Trace.class.getMethod("asyncTraceEnd", Long.TYPE, String.class, Integer.TYPE);
                f3391e = Trace.class.getMethod("traceCounter", Long.TYPE, String.class, Integer.TYPE);
            } catch (Exception e) {
                Log.i("TraceCompat", "Unable to initialize via reflection.", e);
            }
        }
    }

    /* renamed from: a */
    public static void m39886a(@NonNull String str) {
        if (Build.VERSION.SDK_INT >= 18) {
            Trace.beginSection(str);
        }
    }

    /* renamed from: a */
    public static void m39887a() {
        if (Build.VERSION.SDK_INT >= 18) {
            Trace.endSection();
        }
    }
}
