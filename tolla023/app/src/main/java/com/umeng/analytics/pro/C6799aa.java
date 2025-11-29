package com.umeng.analytics.pro;

import android.content.Context;
import android.os.Looper;

/* renamed from: com.umeng.analytics.pro.aa */
/* loaded from: classes2.dex */
public class C6799aa {

    /* renamed from: a */
    private static AbstractC6945z f26835a = null;

    /* renamed from: b */
    private static boolean f26836b = false;

    /* renamed from: a */
    public static synchronized String m4144a(Context context) {
        synchronized (C6799aa.class) {
            try {
                if (context == null) {
                    throw new RuntimeException("Context is null");
                }
                if (Looper.myLooper() == Looper.getMainLooper()) {
                    throw new IllegalStateException("Cannot be called from the main thread");
                }
                m4143b(context);
                AbstractC6945z abstractC6945z = f26835a;
                if (abstractC6945z != null) {
                    try {
                        return abstractC6945z.mo3596a(context);
                    } catch (Exception unused) {
                    }
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: b */
    private static void m4143b(Context context) {
        if (f26835a != null || f26836b) {
            return;
        }
        synchronized (C6799aa.class) {
            if (f26835a == null && !f26836b) {
                f26835a = C6802ac.m4133a(context);
                f26836b = true;
            }
        }
    }
}
