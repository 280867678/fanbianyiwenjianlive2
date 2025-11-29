package android.support.design.internal;

import android.content.Context;
import android.content.res.TypedArray;
import android.support.design.C0101a;
import android.util.AttributeSet;

/* renamed from: android.support.design.internal.b */
/* loaded from: classes.dex */
public final class ThemeEnforcement {

    /* renamed from: a */
    private static final int[] f1009a = {C0101a.C0103b.colorPrimary};

    /* renamed from: b */
    private static final int[] f1010b = {C0101a.C0103b.colorSecondary};

    /* renamed from: a */
    public static TypedArray m25469a(Context context, AttributeSet attributeSet, int[] iArr, int i, int i2, int... iArr2) {
        m25470a(context, attributeSet, i, i2);
        m25465b(context, attributeSet, iArr, i, i2, iArr2);
        return context.obtainStyledAttributes(attributeSet, iArr, i, i2);
    }

    /* renamed from: a */
    private static void m25470a(Context context, AttributeSet attributeSet, int i, int i2) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0101a.C0110i.ThemeEnforcement, i, i2);
        boolean z = obtainStyledAttributes.getBoolean(C0101a.C0110i.ThemeEnforcement_enforceMaterialTheme, false);
        obtainStyledAttributes.recycle();
        if (z) {
            m25466b(context);
        }
        m25471a(context);
    }

    /* renamed from: b */
    private static void m25465b(Context context, AttributeSet attributeSet, int[] iArr, int i, int i2, int... iArr2) {
        boolean z;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0101a.C0110i.ThemeEnforcement, i, i2);
        if (!obtainStyledAttributes.getBoolean(C0101a.C0110i.ThemeEnforcement_enforceTextAppearance, false)) {
            obtainStyledAttributes.recycle();
            return;
        }
        if (iArr2 == null || iArr2.length == 0) {
            z = obtainStyledAttributes.getResourceId(C0101a.C0110i.ThemeEnforcement_android_textAppearance, -1) != -1;
        } else {
            z = m25464c(context, attributeSet, iArr, i, i2, iArr2);
        }
        obtainStyledAttributes.recycle();
        if (!z) {
            throw new IllegalArgumentException("This component requires that you specify a valid TextAppearance attribute. Update your app theme to inherit from Theme.MaterialComponents (or a descendant).");
        }
    }

    /* renamed from: c */
    private static boolean m25464c(Context context, AttributeSet attributeSet, int[] iArr, int i, int i2, int... iArr2) {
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
    public static void m25471a(Context context) {
        m25467a(context, f1009a, "Theme.AppCompat");
    }

    /* renamed from: b */
    public static void m25466b(Context context) {
        m25467a(context, f1010b, "Theme.MaterialComponents");
    }

    /* renamed from: a */
    private static boolean m25468a(Context context, int[] iArr) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(iArr);
        boolean hasValue = obtainStyledAttributes.hasValue(0);
        obtainStyledAttributes.recycle();
        return hasValue;
    }

    /* renamed from: a */
    private static void m25467a(Context context, int[] iArr, String str) {
        if (!m25468a(context, iArr)) {
            throw new IllegalArgumentException("The style on this component requires your app theme to be " + str + " (or a descendant).");
        }
    }
}
