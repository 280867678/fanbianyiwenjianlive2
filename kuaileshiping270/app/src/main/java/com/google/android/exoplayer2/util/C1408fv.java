package com.google.android.exoplayer2.util;

import java.io.Closeable;

/* renamed from: com.google.android.exoplayer2.util.fv */
/* loaded from: classes5.dex */
public final class C1408fv {
    public static final void OooO00o(Closeable closeable, Throwable th) {
        if (closeable != null) {
            if (th == null) {
                closeable.close();
                return;
            }
            try {
                closeable.close();
            } catch (Throwable th2) {
                C1509is.OooO00o(th, th2);
            }
        }
    }
}
