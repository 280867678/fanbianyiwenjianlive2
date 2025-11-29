package com.umeng.analytics.pro;

import android.content.Context;
import android.os.Looper;

/* renamed from: com.umeng.analytics.pro.aa */
/* loaded from: classes.dex */
public class C6430aa {

    /* renamed from: a */
    private static AbstractC6576z f23916a = null;

    /* renamed from: b */
    private static boolean f23917b = false;

    /* renamed from: a */
    public static synchronized String m28098a(Context context) {
        synchronized (C6430aa.class) {
            try {
                if (context == null) {
                    throw new RuntimeException("Context is null");
                }
                if (Looper.myLooper() == Looper.getMainLooper()) {
                    throw new IllegalStateException("Cannot be called from the main thread");
                }
                m28099b(context);
                AbstractC6576z abstractC6576z = f23916a;
                if (abstractC6576z != null) {
                    try {
                        return abstractC6576z.mo23512a(context);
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
    private static void m28099b(Context context) {
        if (f23916a != null || f23917b) {
            return;
        }
        synchronized (C6430aa.class) {
            if (f23916a == null && !f23917b) {
                f23916a = C6433ac.m28109a(context);
                f23917b = true;
            }
        }
    }
}
