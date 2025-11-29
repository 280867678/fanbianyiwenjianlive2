package p063c.p245l.p246a;

import android.os.Looper;

/* renamed from: c.l.a.d */
/* loaded from: classes.dex */
public final class C3148d {

    /* renamed from: a */
    private static volatile ExecutorC3145c f13189a;

    /* renamed from: a */
    public static ExecutorC3145c m14869a() {
        if (f13189a == null) {
            synchronized (C3148d.class) {
                if (f13189a == null) {
                    f13189a = new ExecutorC3145c(Looper.getMainLooper());
                }
            }
        }
        return f13189a;
    }
}
