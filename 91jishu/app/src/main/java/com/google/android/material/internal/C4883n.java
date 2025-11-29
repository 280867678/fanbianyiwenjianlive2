package com.google.android.material.internal;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import androidx.appcompat.widget.C0242g0;
import p063c.p118i.p119a.p166b.C2549b;
import p063c.p118i.p119a.p166b.C2559l;

/* renamed from: com.google.android.material.internal.n */
/* loaded from: classes.dex */
public final class C4883n {

    /* renamed from: a */
    private static final int[] f18939a = {C2549b.f10911q};

    /* renamed from: b */
    private static final int[] f18940b = {C2549b.f10912r};

    /* renamed from: a */
    public static void m9311a(Context context) {
        m9307e(context, f18939a, "Theme.AppCompat");
    }

    /* renamed from: b */
    private static void m9310b(Context context, AttributeSet attributeSet, int i, int i2) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C2559l.f11575l9, i, i2);
        boolean z = obtainStyledAttributes.getBoolean(C2559l.f11597n9, false);
        obtainStyledAttributes.recycle();
        if (z) {
            TypedValue typedValue = new TypedValue();
            if (!context.getTheme().resolveAttribute(C2549b.f10919y, typedValue, true) || (typedValue.type == 18 && typedValue.data == 0)) {
                m9309c(context);
            }
        }
        m9311a(context);
    }

    /* renamed from: c */
    public static void m9309c(Context context) {
        m9307e(context, f18940b, "Theme.MaterialComponents");
    }

    /* renamed from: d */
    private static void m9308d(Context context, AttributeSet attributeSet, int[] iArr, int i, int i2, int... iArr2) {
        boolean z;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C2559l.f11575l9, i, i2);
        boolean z2 = false;
        if (!obtainStyledAttributes.getBoolean(C2559l.f11608o9, false)) {
            obtainStyledAttributes.recycle();
            return;
        }
        if (iArr2 == null || iArr2.length == 0) {
            if (obtainStyledAttributes.getResourceId(C2559l.f11586m9, -1) != -1) {
                z2 = true;
            }
            z = z2;
        } else {
            z = m9306f(context, attributeSet, iArr, i, i2, iArr2);
        }
        obtainStyledAttributes.recycle();
        if (!z) {
            throw new IllegalArgumentException("This component requires that you specify a valid TextAppearance attribute. Update your app theme to inherit from Theme.MaterialComponents (or a descendant).");
        }
    }

    /* renamed from: e */
    private static void m9307e(Context context, int[] iArr, String str) {
        if (m9305g(context, iArr)) {
            return;
        }
        throw new IllegalArgumentException("The style on this component requires your app theme to be " + str + " (or a descendant).");
    }

    /* renamed from: f */
    private static boolean m9306f(Context context, AttributeSet attributeSet, int[] iArr, int i, int i2, int... iArr2) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i, i2);
        for (int i3 : iArr2) {
            if (obtainStyledAttributes.getResourceId(i3, -1) == -1) {
                obtainStyledAttributes.recycle();
                return false;
            }
        }
        obtainStyledAttributes.recycle();
        return true;
    }

    /* renamed from: g */
    private static boolean m9305g(Context context, int[] iArr) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(iArr);
        for (int i = 0; i < iArr.length; i++) {
            if (!obtainStyledAttributes.hasValue(i)) {
                obtainStyledAttributes.recycle();
                return false;
            }
        }
        obtainStyledAttributes.recycle();
        return true;
    }

    /* renamed from: h */
    public static TypedArray m9304h(Context context, AttributeSet attributeSet, int[] iArr, int i, int i2, int... iArr2) {
        m9310b(context, attributeSet, i, i2);
        m9308d(context, attributeSet, iArr, i, i2, iArr2);
        return context.obtainStyledAttributes(attributeSet, iArr, i, i2);
    }

    /* renamed from: i */
    public static C0242g0 m9303i(Context context, AttributeSet attributeSet, int[] iArr, int i, int i2, int... iArr2) {
        m9310b(context, attributeSet, i, i2);
        m9308d(context, attributeSet, iArr, i, i2, iArr2);
        return C0242g0.m25700v(context, attributeSet, iArr, i, i2);
    }
}
