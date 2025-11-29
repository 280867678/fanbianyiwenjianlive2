package com.google.android.material.internal;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.annotation.AttrRes;
import androidx.annotation.RestrictTo;
import androidx.annotation.StyleRes;
import androidx.annotation.StyleableRes;
import androidx.appcompat.widget.TintTypedArray;
import com.google.android.material.C4209R;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: com.google.android.material.internal.k */
/* loaded from: classes.dex */
public final class ThemeEnforcement {

    /* renamed from: b */
    private static final String f24534b = "Theme.AppCompat";

    /* renamed from: d */
    private static final String f24536d = "Theme.MaterialComponents";

    /* renamed from: a */
    private static final int[] f24533a = {C4209R.attr.colorPrimary};

    /* renamed from: c */
    private static final int[] f24535c = {C4209R.attr.colorSecondary};

    private ThemeEnforcement() {
    }

    /* renamed from: a */
    public static TypedArray m17220a(Context context, AttributeSet attributeSet, @StyleableRes int[] iArr, @AttrRes int i, @StyleRes int i2, @StyleableRes int... iArr2) {
        m17221a(context, attributeSet, i, i2);
        m17214c(context, attributeSet, iArr, i, i2, iArr2);
        return context.obtainStyledAttributes(attributeSet, iArr, i, i2);
    }

    /* renamed from: b */
    public static TintTypedArray m17216b(Context context, AttributeSet attributeSet, @StyleableRes int[] iArr, @AttrRes int i, @StyleRes int i2, @StyleableRes int... iArr2) {
        m17221a(context, attributeSet, i, i2);
        m17214c(context, attributeSet, iArr, i, i2, iArr2);
        return TintTypedArray.m42708a(context, attributeSet, iArr, i, i2);
    }

    /* renamed from: a */
    private static void m17221a(Context context, AttributeSet attributeSet, @AttrRes int i, @StyleRes int i2) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4209R.styleable.ThemeEnforcement, i, i2);
        boolean z = obtainStyledAttributes.getBoolean(C4209R.styleable.ThemeEnforcement_enforceMaterialTheme, false);
        obtainStyledAttributes.recycle();
        if (z) {
            m17217b(context);
        }
        m17222a(context);
    }

    /* renamed from: c */
    private static void m17214c(Context context, AttributeSet attributeSet, @StyleableRes int[] iArr, @AttrRes int i, @StyleRes int i2, @StyleableRes int... iArr2) {
        boolean z;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4209R.styleable.ThemeEnforcement, i, i2);
        if (!obtainStyledAttributes.getBoolean(C4209R.styleable.ThemeEnforcement_enforceTextAppearance, false)) {
            obtainStyledAttributes.recycle();
            return;
        }
        if (iArr2 == null || iArr2.length == 0) {
            z = obtainStyledAttributes.getResourceId(C4209R.styleable.ThemeEnforcement_android_textAppearance, -1) != -1;
        } else {
            z = m17212d(context, attributeSet, iArr, i, i2, iArr2);
        }
        obtainStyledAttributes.recycle();
        if (!z) {
            throw new IllegalArgumentException("This component requires that you specify a valid TextAppearance attribute. Update your app theme to inherit from Theme.MaterialComponents (or a descendant).");
        }
    }

    /* renamed from: d */
    private static boolean m17212d(Context context, AttributeSet attributeSet, @StyleableRes int[] iArr, @AttrRes int i, @StyleRes int i2, @StyleableRes int... iArr2) {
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
    public static void m17222a(Context context) {
        m17218a(context, f24533a, f24534b);
    }

    /* renamed from: b */
    public static void m17217b(Context context) {
        m17218a(context, f24535c, f24536d);
    }

    /* renamed from: c */
    public static boolean m17215c(Context context) {
        return m17219a(context, f24533a);
    }

    /* renamed from: d */
    public static boolean m17213d(Context context) {
        return m17219a(context, f24535c);
    }

    /* renamed from: a */
    private static boolean m17219a(Context context, int[] iArr) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(iArr);
        boolean hasValue = obtainStyledAttributes.hasValue(0);
        obtainStyledAttributes.recycle();
        return hasValue;
    }

    /* renamed from: a */
    private static void m17218a(Context context, int[] iArr, String str) {
        if (!m17219a(context, iArr)) {
            throw new IllegalArgumentException("The style on this component requires your app theme to be " + str + " (or a descendant).");
        }
    }
}
