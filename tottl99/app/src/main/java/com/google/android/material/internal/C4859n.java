package com.google.android.material.internal;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import androidx.appcompat.widget.C0231g0;
import p063c.p118i.p119a.p166b.C2531b;
import p063c.p118i.p119a.p166b.C2541l;

/* renamed from: com.google.android.material.internal.n */
/* loaded from: classes.dex */
public final class C4859n {

    /* renamed from: a */
    private static final int[] f18926a = {C2531b.f10905q};

    /* renamed from: b */
    private static final int[] f18927b = {C2531b.f10906r};

    /* renamed from: a */
    public static void m21710a(Context context) {
        m21714e(context, f18926a, "Theme.AppCompat");
    }

    /* renamed from: b */
    private static void m21711b(Context context, AttributeSet attributeSet, int i, int i2) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C2541l.f11569l9, i, i2);
        boolean z = obtainStyledAttributes.getBoolean(C2541l.f11591n9, false);
        obtainStyledAttributes.recycle();
        if (z) {
            TypedValue typedValue = new TypedValue();
            if (!context.getTheme().resolveAttribute(C2531b.f10913y, typedValue, true) || (typedValue.type == 18 && typedValue.data == 0)) {
                m21712c(context);
            }
        }
        m21710a(context);
    }

    /* renamed from: c */
    public static void m21712c(Context context) {
        m21714e(context, f18927b, "Theme.MaterialComponents");
    }

    /* renamed from: d */
    private static void m21713d(Context context, AttributeSet attributeSet, int[] iArr, int i, int i2, int... iArr2) {
        boolean z;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C2541l.f11569l9, i, i2);
        boolean z2 = false;
        if (!obtainStyledAttributes.getBoolean(C2541l.f11602o9, false)) {
            obtainStyledAttributes.recycle();
            return;
        }
        if (iArr2 == null || iArr2.length == 0) {
            if (obtainStyledAttributes.getResourceId(C2541l.f11580m9, -1) != -1) {
                z2 = true;
            }
            z = z2;
        } else {
            z = m21715f(context, attributeSet, iArr, i, i2, iArr2);
        }
        obtainStyledAttributes.recycle();
        if (!z) {
            throw new IllegalArgumentException("This component requires that you specify a valid TextAppearance attribute. Update your app theme to inherit from Theme.MaterialComponents (or a descendant).");
        }
    }

    /* renamed from: e */
    private static void m21714e(Context context, int[] iArr, String str) {
        if (m21716g(context, iArr)) {
            return;
        }
        throw new IllegalArgumentException("The style on this component requires your app theme to be " + str + " (or a descendant).");
    }

    /* renamed from: f */
    private static boolean m21715f(Context context, AttributeSet attributeSet, int[] iArr, int i, int i2, int... iArr2) {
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
    private static boolean m21716g(Context context, int[] iArr) {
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
    public static TypedArray m21717h(Context context, AttributeSet attributeSet, int[] iArr, int i, int i2, int... iArr2) {
        m21711b(context, attributeSet, i, i2);
        m21713d(context, attributeSet, iArr, i, i2, iArr2);
        return context.obtainStyledAttributes(attributeSet, iArr, i, i2);
    }

    /* renamed from: i */
    public static C0231g0 m21718i(Context context, AttributeSet attributeSet, int[] iArr, int i, int i2, int... iArr2) {
        m21711b(context, attributeSet, i, i2);
        m21713d(context, attributeSet, iArr, i, i2, iArr2);
        return C0231g0.m1193v(context, attributeSet, iArr, i, i2);
    }
}
