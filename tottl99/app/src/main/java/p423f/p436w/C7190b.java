package p423f.p436w;

import java.io.Closeable;
import p423f.C7061b;

/* renamed from: f.w.b */
/* loaded from: classes2.dex */
public final class C7190b {
    /* renamed from: a */
    public static final void m30588a(Closeable closeable, Throwable th) {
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
            C7061b.m30233a(th, th2);
        }
    }
}
