package e.t.a.i;

import java.io.Closeable;

/* compiled from: IOUtils.java */
/* loaded from: classes2.dex */
public class n {
    public static void a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }
}
