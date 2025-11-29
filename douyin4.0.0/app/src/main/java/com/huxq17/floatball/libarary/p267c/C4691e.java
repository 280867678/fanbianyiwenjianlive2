package com.huxq17.floatball.libarary.p267c;

import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;

/* compiled from: Util.java */
/* renamed from: com.huxq17.floatball.libarary.c.e */
/* loaded from: classes2.dex */
public class C4691e {
    /* renamed from: a */
    public static void m14743a(View view, Drawable drawable) {
        if (Build.VERSION.SDK_INT >= 16) {
            view.setBackground(drawable);
        } else {
            view.setBackgroundDrawable(drawable);
        }
    }

    /* renamed from: a */
    public static boolean m14744a() {
        return m14742b().contains("oneplus");
    }

    /* renamed from: b */
    public static String m14742b() {
        return Build.MANUFACTURER.toLowerCase();
    }
}
