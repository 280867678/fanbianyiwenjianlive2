package p509g.p513h;

import p509g.C6221a;

/* renamed from: g.h.a */
/* loaded from: classes2.dex */
public final class Closeable {
    /* renamed from: a */
    public static final void m385a(java.io.Closeable closeable, Throwable th) {
        if (closeable != null) {
            if (th == null) {
                closeable.close();
                return;
            }
            try {
                closeable.close();
            } catch (Throwable th2) {
                C6221a.m439a(th, th2);
            }
        }
    }
}
