package d.c.c.c.m;

import java.io.Closeable;

/* compiled from: IoUtil.java */
/* loaded from: classes.dex */
public final class f {
    public static void a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Throwable unused) {
            }
        }
    }
}
