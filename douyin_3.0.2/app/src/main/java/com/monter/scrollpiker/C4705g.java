package com.monter.scrollpiker;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.TypedValue;

/* compiled from: Utils.java */
/* renamed from: com.monter.scrollpiker.g */
/* loaded from: classes2.dex */
class C4705g {

    /* renamed from: a */
    private static final Object f26399a = new Object();

    /* renamed from: b */
    private static TypedValue f26400b;

    C4705g() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static <T> T m9926a(T t, String str) {
        if (t != null) {
            return t;
        }
        throw new NullPointerException(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static int m9927a(Context context, int i) {
        return (int) TypedValue.applyDimension(2, i, context.getResources().getDisplayMetrics());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static int m9925b(Context context, int i) {
        return (int) TypedValue.applyDimension(1, i, context.getResources().getDisplayMetrics());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public static Drawable m9924c(Context context, int i) {
        int i2;
        if (Build.VERSION.SDK_INT >= 21) {
            return context.getDrawable(i);
        }
        if (Build.VERSION.SDK_INT >= 16) {
            return context.getResources().getDrawable(i);
        }
        synchronized (f26399a) {
            if (f26400b == null) {
                f26400b = new TypedValue();
            }
            context.getResources().getValue(i, f26400b, true);
            i2 = f26400b.resourceId;
        }
        return context.getResources().getDrawable(i2);
    }
}
