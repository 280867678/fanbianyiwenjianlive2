package p421f.p434w;

import java.io.Closeable;
import p421f.C7088b;

/* renamed from: f.w.b */
/* loaded from: classes2.dex */
public final class C7217b {
    /* renamed from: a */
    public static final void m1887a(Closeable closeable, Throwable th) {
        if (closeable == null) {
            return;
        }
        if (th == null) {
            closeable.close();
            return;
        }
        try {
            closeable.close();
        } catch (Throwable th2) {
            C7088b.m2224a(th, th2);
        }
    }
}
