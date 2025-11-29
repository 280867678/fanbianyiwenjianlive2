package org.seamless.util;

/* renamed from: org.seamless.util.b */
/* loaded from: classes.dex */
public class C21467b {
    /* renamed from: a */
    public static Throwable m1325a(Throwable th) throws IllegalArgumentException {
        if (th != null) {
            Throwable th2 = th;
            while (th != null) {
                th2 = th;
                th = th.getCause();
            }
            return th2;
        }
        throw new IllegalArgumentException("Cannot unwrap null throwable");
    }
}
