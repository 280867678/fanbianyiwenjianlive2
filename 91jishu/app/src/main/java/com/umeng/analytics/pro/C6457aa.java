package com.umeng.analytics.pro;

import android.content.Context;
import android.os.Looper;

/* renamed from: com.umeng.analytics.pro.aa */
/* loaded from: classes.dex */
public class C6457aa {

    /* renamed from: a */
    private static AbstractC6603z f26077a = null;

    /* renamed from: b */
    private static boolean f26078b = false;

    /* renamed from: a */
    public static synchronized String m4015a(Context context) {
        synchronized (C6457aa.class) {
            try {
                if (context == null) {
                    throw new RuntimeException("Context is null");
                }
                if (Looper.myLooper() == Looper.getMainLooper()) {
                    throw new IllegalStateException("Cannot be called from the main thread");
                }
                m4014b(context);
                AbstractC6603z abstractC6603z = f26077a;
                if (abstractC6603z != null) {
                    try {
                        return abstractC6603z.mo3467a(context);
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
    private static void m4014b(Context context) {
        if (f26077a != null || f26078b) {
            return;
        }
        synchronized (C6457aa.class) {
            if (f26077a == null && !f26078b) {
                f26077a = C6460ac.m4004a(context);
                f26078b = true;
            }
        }
    }
}
