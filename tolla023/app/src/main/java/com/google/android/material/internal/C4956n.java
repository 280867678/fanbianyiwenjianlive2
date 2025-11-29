package com.google.android.material.internal;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import androidx.appcompat.widget.C0242g0;
import p063c.p120j.p121a.p168b.C2573b;
import p063c.p120j.p121a.p168b.C2583l;

/* renamed from: com.google.android.material.internal.n */
/* loaded from: classes.dex */
public final class C4956n {

    /* renamed from: a */
    private static final int[] f19112a = {C2573b.f10939q};

    /* renamed from: b */
    private static final int[] f19113b = {C2573b.f10940r};

    /* renamed from: a */
    public static void m10221a(Context context) {
        m10217e(context, f19112a, "Theme.AppCompat");
    }

    /* renamed from: b */
    private static void m10220b(Context context, AttributeSet attributeSet, int i, int i2) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C2583l.f11603l9, i, i2);
        boolean z = obtainStyledAttributes.getBoolean(C2583l.f11625n9, false);
        obtainStyledAttributes.recycle();
        if (z) {
            TypedValue typedValue = new TypedValue();
            if (!context.getTheme().resolveAttribute(C2573b.f10947y, typedValue, true) || (typedValue.type == 18 && typedValue.data == 0)) {
                m10219c(context);
            }
        }
        m10221a(context);
    }

    /* renamed from: c */
    public static void m10219c(Context context) {
        m10217e(context, f19113b, "Theme.MaterialComponents");
    }

    /* renamed from: d */
    private static void m10218d(Context context, AttributeSet attributeSet, int[] iArr, int i, int i2, int... iArr2) {
        boolean z;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C2583l.f11603l9, i, i2);
        boolean z2 = false;
        if (!obtainStyledAttributes.getBoolean(C2583l.f11636o9, false)) {
            obtainStyledAttributes.recycle();
            return;
        }
        if (iArr2 == null || iArr2.length == 0) {
            if (obtainStyledAttributes.getResourceId(C2583l.f11614m9, -1) != -1) {
                z2 = true;
            }
            z = z2;
        } else {
            z = m10216f(context, attributeSet, iArr, i, i2, iArr2);
        }
        obtainStyledAttributes.recycle();
        if (!z) {
            throw new IllegalArgumentException("This component requires that you specify a valid TextAppearance attribute. Update your app theme to inherit from Theme.MaterialComponents (or a descendant).");
        }
    }

    /* renamed from: e */
    private static void m10217e(Context context, int[] iArr, String str) {
        if (m10215g(context, iArr)) {
            return;
        }
        throw new IllegalArgumentException("The style on this component requires your app theme to be " + str + " (or a descendant).");
    }

    /* renamed from: f */
    private static boolean m10216f(Context context, AttributeSet attributeSet, int[] iArr, int i, int i2, int... iArr2) {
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
    private static boolean m10215g(Context context, int[] iArr) {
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
    public static TypedArray m10214h(Context context, AttributeSet attributeSet, int[] iArr, int i, int i2, int... iArr2) {
        m10220b(context, attributeSet, i, i2);
        m10218d(context, attributeSet, iArr, i, i2, iArr2);
        return context.obtainStyledAttributes(attributeSet, iArr, i, i2);
    }

    /* renamed from: i */
    public static C0242g0 m10213i(Context context, AttributeSet attributeSet, int[] iArr, int i, int i2, int... iArr2) {
        m10220b(context, attributeSet, i, i2);
        m10218d(context, attributeSet, iArr, i, i2, iArr2);
        return C0242g0.m26735v(context, attributeSet, iArr, i, i2);
    }
}
