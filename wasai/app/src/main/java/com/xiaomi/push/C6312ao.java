package com.xiaomi.push;

import android.os.Looper;

/* renamed from: com.xiaomi.push.ao */
/* loaded from: classes2.dex */
public class C6312ao {
    /* renamed from: a */
    public static void m2661a() {
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            throw new RuntimeException("can't do this on ui thread");
        }
    }
}
