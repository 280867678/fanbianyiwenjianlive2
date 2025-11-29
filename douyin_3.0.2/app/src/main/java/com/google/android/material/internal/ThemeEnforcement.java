package com.google.android.material.internal;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.annotation.AttrRes;
import androidx.annotation.RestrictTo;
import androidx.annotation.StyleRes;
import androidx.annotation.StyleableRes;
import androidx.appcompat.widget.TintTypedArray;
import com.google.android.material.C3846R;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: com.google.android.material.internal.k */
/* loaded from: classes.dex */
public final class ThemeEnforcement {

    /* renamed from: b */
    private static final String f22508b = "Theme.AppCompat";

    /* renamed from: d */
    private static final String f22510d = "Theme.MaterialComponents";

    /* renamed from: a */
    private static final int[] f22507a = {C3846R.attr.colorPrimary};

    /* renamed from: c */
    private static final int[] f22509c = {C3846R.attr.colorSecondary};

    private ThemeEnforcement() {
    }

    /* renamed from: a */
    public static TypedArray m14635a(Context context, AttributeSet attributeSet, @StyleableRes int[] iArr, @AttrRes int i, @StyleRes int i2, @StyleableRes int... iArr2) {
        m14636a(context, attributeSet, i, i2);
        m14629c(context, attributeSet, iArr, i, i2, iArr2);
        return context.obtainStyledAttributes(attributeSet, iArr, i, i2);
    }

    /* renamed from: b */
    public static TintTypedArray m14631b(Context context, AttributeSet attributeSet, @StyleableRes int[] iArr, @AttrRes int i, @StyleRes int i2, @StyleableRes int... iArr2) {
        m14636a(context, attributeSet, i, i2);
        m14629c(context, attributeSet, iArr, i, i2, iArr2);
        return TintTypedArray.m37787a(context, attributeSet, iArr, i, i2);
    }

    /* renamed from: a */
    private static void m14636a(Context context, AttributeSet attributeSet, @AttrRes int i, @StyleRes int i2) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C3846R.styleable.ThemeEnforcement, i, i2);
        boolean z = obtainStyledAttributes.getBoolean(C3846R.styleable.ThemeEnforcement_enforceMaterialTheme, false);
        obtainStyledAttributes.recycle();
        if (z) {
            m14632b(context);
        }
        m14637a(context);
    }

    /* renamed from: c */
    private static void m14629c(Context context, AttributeSet attributeSet, @StyleableRes int[] iArr, @AttrRes int i, @StyleRes int i2, @StyleableRes int... iArr2) {
        boolean z;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C3846R.styleable.ThemeEnforcement, i, i2);
        if (!obtainStyledAttributes.getBoolean(C3846R.styleable.ThemeEnforcement_enforceTextAppearance, false)) {
            obtainStyledAttributes.recycle();
            return;
        }
        if (iArr2 == null || iArr2.length == 0) {
            z = obtainStyledAttributes.getResourceId(C3846R.styleable.ThemeEnforcement_android_textAppearance, -1) != -1;
        } else {
            z = m14627d(context, attributeSet, iArr, i, i2, iArr2);
        }
        obtainStyledAttributes.recycle();
        if (!z) {
            throw new IllegalArgumentException("This component requires that you specify a valid TextAppearance attribute. Update your app theme to inherit from Theme.MaterialComponents (or a descendant).");
        }
    }

    /* renamed from: d */
    private static boolean m14627d(Context context, AttributeSet attributeSet, @StyleableRes int[] iArr, @AttrRes int i, @StyleRes int i2, @StyleableRes int... iArr2) {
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

    /* renamed from: a */
    public static void m14637a(Context context) {
        m14633a(context, f22507a, f22508b);
    }

    /* renamed from: b */
    public static void m14632b(Context context) {
        m14633a(context, f22509c, f22510d);
    }

    /* renamed from: c */
    public static boolean m14630c(Context context) {
        return m14634a(context, f22507a);
    }

    /* renamed from: d */
    public static boolean m14628d(Context context) {
        return m14634a(context, f22509c);
    }

    /* renamed from: a */
    private static boolean m14634a(Context context, int[] iArr) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(iArr);
        boolean hasValue = obtainStyledAttributes.hasValue(0);
        obtainStyledAttributes.recycle();
        return hasValue;
    }

    /* renamed from: a */
    private static void m14633a(Context context, int[] iArr, String str) {
        if (!m14634a(context, iArr)) {
            throw new IllegalArgumentException("The style on this component requires your app theme to be " + str + " (or a descendant).");
        }
    }
}
