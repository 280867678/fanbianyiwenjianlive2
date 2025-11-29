package p426f.p439w;

import java.io.Closeable;
import p426f.C7430b;

/* renamed from: f.w.b */
/* loaded from: classes2.dex */
public final class C7559b {
    /* renamed from: a */
    public static final void m2004a(Closeable closeable, Throwable th) {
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
            C7430b.m2353a(th, th2);
        }
    }
}
