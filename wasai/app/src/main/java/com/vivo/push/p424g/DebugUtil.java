package com.vivo.push.p424g;

import android.os.Looper;
import android.util.Log;

/* renamed from: com.vivo.push.g.l */
/* loaded from: classes2.dex */
public final class DebugUtil {
    /* renamed from: a */
    public static void m5167a(String str) {
        if (C4598s.m5135a() && Looper.myLooper() == Looper.getMainLooper()) {
            Log.w("DebugUtil", "Operation: " + str + " in main thread!", new Throwable());
        }
    }
}
