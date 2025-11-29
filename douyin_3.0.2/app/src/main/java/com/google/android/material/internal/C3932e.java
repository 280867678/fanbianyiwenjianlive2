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
public class C3932e {

    /* renamed from: a */
    private static final String f22459a = "DrawableUtils";

    /* renamed from: b */
    private static Method f22460b;

    /* renamed from: c */
    private static boolean f22461c;

    private C3932e() {
    }

    /* renamed from: a */
    public static boolean m14696a(DrawableContainer drawableContainer, Drawable.ConstantState constantState) {
        return m14695b(drawableContainer, constantState);
    }

    /* renamed from: b */
    private static boolean m14695b(DrawableContainer drawableContainer, Drawable.ConstantState constantState) {
        if (!f22461c) {
            try {
                f22460b = DrawableContainer.class.getDeclaredMethod("setConstantState", DrawableContainer.DrawableContainerState.class);
                f22460b.setAccessible(true);
            } catch (NoSuchMethodException unused) {
                Log.e(f22459a, "Could not fetch setConstantState(). Oh well.");
            }
            f22461c = true;
        }
        Method method = f22460b;
        if (method != null) {
            try {
                method.invoke(drawableContainer, constantState);
                return true;
            } catch (Exception unused2) {
                Log.e(f22459a, "Could not invoke setConstantState(). Oh well.");
            }
        }
        return false;
    }
}
