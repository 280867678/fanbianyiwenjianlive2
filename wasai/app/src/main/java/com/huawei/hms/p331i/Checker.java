package com.huawei.hms.p331i;

import android.os.Handler;
import android.os.Looper;

/* renamed from: com.huawei.hms.i.a */
/* loaded from: classes.dex */
public final class Checker {
    /* renamed from: a */
    public static <T> T m8318a(T t, String str) {
        if (t != null) {
            return t;
        }
        throw new NullPointerException(String.valueOf(str));
    }

    /* renamed from: b */
    public static <T> T m8317b(T t, String str) {
        if (t != null) {
            return t;
        }
        throw new NullPointerException(String.valueOf(str));
    }

    /* renamed from: a */
    public static void m8320a(Handler handler) {
        m8319a(handler, "Must be called on the handler thread");
    }

    /* renamed from: a */
    public static void m8319a(Handler handler, String str) {
        if (Looper.myLooper() != handler.getLooper()) {
            throw new IllegalStateException(str);
        }
    }
}
