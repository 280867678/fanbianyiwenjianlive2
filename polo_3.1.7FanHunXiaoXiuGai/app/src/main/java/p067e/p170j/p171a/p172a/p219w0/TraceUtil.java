package p067e.p170j.p171a.p172a.p219w0;

import android.annotation.TargetApi;
import android.os.Trace;

/* renamed from: e.j.a.a.w0.g0 */
/* loaded from: classes.dex */
public final class TraceUtil {
    /* renamed from: a */
    public static void m6311a(String str) {
        if (C4643i0.f16423a >= 18) {
            m6309b(str);
        }
    }

    @TargetApi(18)
    /* renamed from: b */
    public static void m6309b(String str) {
        Trace.beginSection(str);
    }

    @TargetApi(18)
    /* renamed from: b */
    public static void m6310b() {
        Trace.endSection();
    }

    /* renamed from: a */
    public static void m6312a() {
        if (C4643i0.f16423a >= 18) {
            m6310b();
        }
    }
}
