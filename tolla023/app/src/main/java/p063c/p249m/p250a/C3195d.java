package p063c.p249m.p250a;

import android.os.Looper;

/* renamed from: c.m.a.d */
/* loaded from: classes.dex */
public final class C3195d {

    /* renamed from: a */
    private static volatile ExecutorC3192c f13250a;

    /* renamed from: a */
    public static ExecutorC3192c m15894a() {
        if (f13250a == null) {
            synchronized (C3195d.class) {
                if (f13250a == null) {
                    f13250a = new ExecutorC3192c(Looper.getMainLooper());
                }
            }
        }
        return f13250a;
    }
}
