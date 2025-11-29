package defpackage;

import java.io.Closeable;
import kotlin.b;

/* compiled from: Closeable.kt */
/* renamed from: ut  reason: default package */
/* loaded from: classes2.dex */
public final class ut {
    public static final void a(Closeable closeable, Throwable th) {
        if (closeable != null) {
            if (th == null) {
                closeable.close();
                return;
            }
            try {
                closeable.close();
            } catch (Throwable th2) {
                b.a(th, th2);
            }
        }
    }
}
