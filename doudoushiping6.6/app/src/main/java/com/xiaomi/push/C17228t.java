package com.xiaomi.push;

import android.os.Looper;

/* renamed from: com.xiaomi.push.t */
/* loaded from: classes5.dex */
public class C17228t {
    /* renamed from: a */
    public static void m19074a() {
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            throw new RuntimeException("can't do this on ui thread");
        }
    }
}
