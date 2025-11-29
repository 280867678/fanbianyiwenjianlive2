package com.monter.scrollpiker;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.TypedValue;

/* compiled from: Utils.java */
/* renamed from: com.monter.scrollpiker.g */
/* loaded from: classes2.dex */
class C5094g {

    /* renamed from: a */
    private static final Object f28595a = new Object();

    /* renamed from: b */
    private static TypedValue f28596b;

    C5094g() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static <T> T m12336a(T t, String str) {
        if (t != null) {
            return t;
        }
        throw new NullPointerException(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static int m12337a(Context context, int i) {
        return (int) TypedValue.applyDimension(2, i, context.getResources().getDisplayMetrics());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static int m12335b(Context context, int i) {
        return (int) TypedValue.applyDimension(1, i, context.getResources().getDisplayMetrics());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public static Drawable m12334c(Context context, int i) {
        int i2;
        if (Build.VERSION.SDK_INT >= 21) {
            return context.getDrawable(i);
        }
        if (Build.VERSION.SDK_INT >= 16) {
            return context.getResources().getDrawable(i);
        }
        synchronized (f28595a) {
            if (f28596b == null) {
                f28596b = new TypedValue();
            }
            context.getResources().getValue(i, f28596b, true);
            i2 = f28596b.resourceId;
        }
        return context.getResources().getDrawable(i2);
    }
}
