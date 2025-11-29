package com.google.android.material.internal;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.DrawableContainer;
import android.util.Log;
import androidx.annotation.RestrictTo;
import java.lang.reflect.Method;

/* compiled from: DrawableUtils.java */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: classes.dex */
public class e {

    /* renamed from: a  reason: collision with root package name */
    private static final String f6912a = "DrawableUtils";

    /* renamed from: b  reason: collision with root package name */
    private static Method f6913b;

    /* renamed from: c  reason: collision with root package name */
    private static boolean f6914c;

    private e() {
    }

    public static boolean a(DrawableContainer drawableContainer, Drawable.ConstantState constantState) {
        return b(drawableContainer, constantState);
    }

    private static boolean b(DrawableContainer drawableContainer, Drawable.ConstantState constantState) {
        if (!f6914c) {
            try {
                f6913b = DrawableContainer.class.getDeclaredMethod("setConstantState", DrawableContainer.DrawableContainerState.class);
                f6913b.setAccessible(true);
            } catch (NoSuchMethodException unused) {
                Log.e(f6912a, "Could not fetch setConstantState(). Oh well.");
            }
            f6914c = true;
        }
        Method method = f6913b;
        if (method != null) {
            try {
                method.invoke(drawableContainer, constantState);
                return true;
            } catch (Exception unused2) {
                Log.e(f6912a, "Could not invoke setConstantState(). Oh well.");
            }
        }
        return false;
    }
}
