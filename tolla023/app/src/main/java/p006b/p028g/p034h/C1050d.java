package p006b.p028g.p034h;

import android.os.Build;
import android.os.Trace;
import android.util.Log;
import java.lang.reflect.Method;

/* renamed from: b.g.h.d */
/* loaded from: classes.dex */
public final class C1050d {

    /* renamed from: a */
    private static long f5525a;

    /* renamed from: b */
    private static Method f5526b;

    /* renamed from: c */
    private static Method f5527c;

    /* renamed from: d */
    private static Method f5528d;

    /* renamed from: e */
    private static Method f5529e;

    static {
        int i = Build.VERSION.SDK_INT;
        if (i < 18 || i >= 29) {
            return;
        }
        try {
            f5525a = Trace.class.getField("TRACE_TAG_APP").getLong(null);
            Class cls = Long.TYPE;
            f5526b = Trace.class.getMethod("isTagEnabled", cls);
            Class cls2 = Integer.TYPE;
            f5527c = Trace.class.getMethod("asyncTraceBegin", cls, String.class, cls2);
            f5528d = Trace.class.getMethod("asyncTraceEnd", cls, String.class, cls2);
            f5529e = Trace.class.getMethod("traceCounter", cls, String.class, cls2);
        } catch (Exception e) {
            Log.i("TraceCompat", "Unable to initialize via reflection.", e);
        }
    }

    /* renamed from: a */
    public static void m22982a(String str) {
        if (Build.VERSION.SDK_INT >= 18) {
            Trace.beginSection(str);
        }
    }

    /* renamed from: b */
    public static void m22981b() {
        if (Build.VERSION.SDK_INT >= 18) {
            Trace.endSection();
        }
    }
}
