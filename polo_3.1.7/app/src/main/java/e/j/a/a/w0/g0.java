package e.j.a.a.w0;

import android.annotation.TargetApi;
import android.os.Trace;

/* compiled from: TraceUtil.java */
/* loaded from: classes.dex */
public final class g0 {
    public static void a(String str) {
        if (i0.f10860a >= 18) {
            b(str);
        }
    }

    @TargetApi(18)
    public static void b(String str) {
        Trace.beginSection(str);
    }

    @TargetApi(18)
    public static void b() {
        Trace.endSection();
    }

    public static void a() {
        if (i0.f10860a >= 18) {
            b();
        }
    }
}
