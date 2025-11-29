package p067e.slzhibo.library.utils;

import java.io.Closeable;

/* renamed from: e.t.a.i.n */
/* loaded from: classes2.dex */
public class IOUtils {
    /* renamed from: a */
    public static void m1185a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }
}
