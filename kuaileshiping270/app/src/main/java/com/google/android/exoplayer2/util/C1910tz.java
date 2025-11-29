package com.google.android.exoplayer2.util;

import java.util.List;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: com.google.android.exoplayer2.util.tz */
/* loaded from: classes5.dex */
public final class C1910tz {
    public static final List<CoroutineExceptionHandler> OooO00o = C1266by.OooO(C2127zx.OooO0OO(ServiceLoader.OooO00o()));

    public static final void OooO00o(AbstractC1582ku kuVar, Throwable th) {
        for (CoroutineExceptionHandler coroutineExceptionHandler : OooO00o) {
            try {
                coroutineExceptionHandler.handleException(kuVar, th);
            } catch (Throwable th2) {
                Thread currentThread = Thread.currentThread();
                currentThread.getUncaughtExceptionHandler().uncaughtException(currentThread, C1946uz.OooO0O0(th, th2));
            }
        }
        Thread currentThread2 = Thread.currentThread();
        currentThread2.getUncaughtExceptionHandler().uncaughtException(currentThread2, th);
    }
}
