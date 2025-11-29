package com.monter.scrollpiker;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.TypedValue;

/* compiled from: Utils.java */
/* loaded from: classes2.dex */
class g {

    /* renamed from: a  reason: collision with root package name */
    private static final Object f8214a = new Object();

    /* renamed from: b  reason: collision with root package name */
    private static TypedValue f8215b;

    g() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static <T> T a(T t, String str) {
        if (t != null) {
            return t;
        }
        throw new NullPointerException(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int b(Context context, int i) {
        return (int) TypedValue.applyDimension(1, i, context.getResources().getDisplayMetrics());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int c(Context context, int i) {
        return (int) TypedValue.applyDimension(2, i, context.getResources().getDisplayMetrics());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Drawable a(Context context, int i) {
        int i2;
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 21) {
            return context.getDrawable(i);
        }
        if (i3 >= 16) {
            return context.getResources().getDrawable(i);
        }
        synchronized (f8214a) {
            if (f8215b == null) {
                f8215b = new TypedValue();
            }
            context.getResources().getValue(i, f8215b, true);
            i2 = f8215b.resourceId;
        }
        return context.getResources().getDrawable(i2);
    }
}
