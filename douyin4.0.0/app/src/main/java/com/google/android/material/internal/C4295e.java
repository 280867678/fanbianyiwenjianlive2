package com.google.android.material.internal;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.DrawableContainer;
import android.util.Log;
import androidx.annotation.RestrictTo;
import java.lang.reflect.Method;

/* compiled from: DrawableUtils.java */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: com.google.android.material.internal.e */
/* loaded from: classes.dex */
public class C4295e {

    /* renamed from: a */
    private static final String f24485a = "DrawableUtils";

    /* renamed from: b */
    private static Method f24486b;

    /* renamed from: c */
    private static boolean f24487c;

    private C4295e() {
    }

    /* renamed from: a */
    public static boolean m17281a(DrawableContainer drawableContainer, Drawable.ConstantState constantState) {
        return m17280b(drawableContainer, constantState);
    }

    /* renamed from: b */
    private static boolean m17280b(DrawableContainer drawableContainer, Drawable.ConstantState constantState) {
        if (!f24487c) {
            try {
                f24486b = DrawableContainer.class.getDeclaredMethod("setConstantState", DrawableContainer.DrawableContainerState.class);
                f24486b.setAccessible(true);
            } catch (NoSuchMethodException unused) {
                Log.e(f24485a, "Could not fetch setConstantState(). Oh well.");
            }
            f24487c = true;
        }
        Method method = f24486b;
        if (method != null) {
            try {
                method.invoke(drawableContainer, constantState);
                return true;
            } catch (Exception unused2) {
                Log.e(f24485a, "Could not invoke setConstantState(). Oh well.");
            }
        }
        return false;
    }
}
