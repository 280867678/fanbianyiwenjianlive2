package com.asha.vrlib.common;

import android.os.Handler;
import android.os.Looper;

/* renamed from: com.asha.vrlib.common.d */
/* loaded from: classes2.dex */
public class C3325d {

    /* renamed from: a */
    private static Handler f9919a;

    /* renamed from: a */
    public static void m60872a() {
        if (f9919a == null) {
            f9919a = new Handler(Looper.getMainLooper());
        }
    }

    /* renamed from: b */
    public static Handler m60871b() {
        return f9919a;
    }
}
