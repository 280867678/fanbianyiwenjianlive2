package com.google.android.exoplayer2.util;

import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: com.google.android.exoplayer2.util.uz */
/* loaded from: classes5.dex */
public final class C1946uz {
    public static final void OooO00o(AbstractC1582ku kuVar, Throwable th) {
        try {
            CoroutineExceptionHandler coroutineExceptionHandler = (CoroutineExceptionHandler) kuVar.get(CoroutineExceptionHandler.OooO0O0);
            if (coroutineExceptionHandler != null) {
                coroutineExceptionHandler.handleException(kuVar, th);
            } else {
                C1910tz.OooO00o(kuVar, th);
            }
        } catch (Throwable th2) {
            C1910tz.OooO00o(kuVar, OooO0O0(th, th2));
        }
    }

    public static final Throwable OooO0O0(Throwable th, Throwable th2) {
        if (th == th2) {
            return th;
        }
        RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
        C1509is.OooO00o(runtimeException, th);
        return runtimeException;
    }
}
