package com.umeng.analytics.pro;

import android.content.Context;
import android.os.Looper;

/* compiled from: OpenDeviceId.java */
/* loaded from: classes6.dex */
public class aa {

    /* renamed from: a  reason: collision with root package name */
    private static z f4946a;

    /* renamed from: b  reason: collision with root package name */
    private static boolean f4947b;

    public static synchronized String a(Context context) {
        synchronized (aa.class) {
            try {
                if (context == null) {
                    throw new RuntimeException("Context is null");
                }
                if (Looper.myLooper() == Looper.getMainLooper()) {
                    throw new IllegalStateException("Cannot be called from the main thread");
                }
                b(context);
                z zVar = f4946a;
                if (zVar != null) {
                    try {
                        return zVar.a(context);
                    } catch (Exception unused) {
                    }
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static void b(Context context) {
        if (f4946a != null || f4947b) {
            return;
        }
        synchronized (aa.class) {
            if (f4946a == null && !f4947b) {
                f4946a = ac.a(context);
                f4947b = true;
            }
        }
    }
}
