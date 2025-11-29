package com.jakewharton.rxbinding2.internal;

import android.os.Looper;
import android.support.annotation.RestrictTo;
import io.reactivex.AbstractC17742ag;
import io.reactivex.disposables.C17790c;

@RestrictTo(m72232a = {RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: com.jakewharton.rxbinding2.internal.c */
/* loaded from: classes4.dex */
public final class C7951c {
    /* renamed from: a */
    public static void m43715a(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }

    /* renamed from: a */
    public static boolean m43716a(AbstractC17742ag<?> agVar) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return true;
        }
        agVar.onSubscribe(C17790c.m17128a());
        agVar.onError(new IllegalStateException("Expected to be called on the main thread but was " + Thread.currentThread().getName()));
        return false;
    }

    private C7951c() {
        throw new AssertionError("No instances.");
    }
}
