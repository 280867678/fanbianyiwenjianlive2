package kotlin.p117io;

import kotlin.Exceptions;

/* renamed from: kotlin.io.CloseableKt */
public final class Closeable {
    public static final void closeFinally(java.io.Closeable closeable, Throwable th) {
        if (closeable != null) {
            if (th == null) {
                closeable.close();
                return;
            }
            try {
                closeable.close();
            } catch (Throwable th2) {
                Exceptions.addSuppressed(th, th2);
            }
        }
    }
}
