package p063c.p245l.p246a;

import android.os.Looper;

/* renamed from: c.l.a.d */
/* loaded from: classes.dex */
public final class C3166d {

    /* renamed from: a */
    private static volatile ExecutorC3163c f13195a;

    /* renamed from: a */
    public static ExecutorC3163c m14907a() {
        if (f13195a == null) {
            synchronized (C3166d.class) {
                if (f13195a == null) {
                    f13195a = new ExecutorC3163c(Looper.getMainLooper());
                }
            }
        }
        return f13195a;
    }
}
