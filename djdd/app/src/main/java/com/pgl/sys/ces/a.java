package com.pgl.sys.ces;

import android.content.Context;

/* loaded from: classes.dex */
public final class a {
    static {
        try {
            System.loadLibrary("nms");
        } catch (UnsatisfiedLinkError unused) {
        }
    }

    public static native Object meta(int i2, Context context, Object obj);

    public static Object njss(int i2, Object obj) {
        try {
            return b.a().a(i2, obj);
        } catch (Throwable unused) {
            return null;
        }
    }
}
