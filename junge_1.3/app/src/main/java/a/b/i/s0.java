package a.b.i;

import a.h.d.a;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.util.AttributeSet;
import android.util.TypedValue;

/* loaded from: classes.dex */
public class s0 {

    /* renamed from: a  reason: collision with root package name */
    public static final ThreadLocal<TypedValue> f449a = new ThreadLocal<>();

    /* renamed from: b  reason: collision with root package name */
    public static final int[] f450b = {-16842910};

    /* renamed from: c  reason: collision with root package name */
    public static final int[] f451c = {16842908};

    /* renamed from: d  reason: collision with root package name */
    public static final int[] f452d = {16842919};

    /* renamed from: e  reason: collision with root package name */
    public static final int[] f453e = {16842912};

    /* renamed from: f  reason: collision with root package name */
    public static final int[] f454f = new int[0];

    /* renamed from: g  reason: collision with root package name */
    public static final int[] f455g = new int[1];

    public static int a(Context context, int i) {
        ColorStateList c2 = c(context, i);
        if (c2 != null && c2.isStateful()) {
            return c2.getColorForState(f450b, c2.getDefaultColor());
        }
        ThreadLocal<TypedValue> threadLocal = f449a;
        TypedValue typedValue = threadLocal.get();
        if (typedValue == null) {
            typedValue = new TypedValue();
            threadLocal.set(typedValue);
        }
        context.getTheme().resolveAttribute(16842803, typedValue, true);
        float f2 = typedValue.getFloat();
        int b2 = b(context, i);
        return a.c(b2, Math.round(Color.alpha(b2) * f2));
    }

    public static int b(Context context, int i) {
        int[] iArr = f455g;
        iArr[0] = i;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes((AttributeSet) null, iArr);
        try {
            return obtainStyledAttributes.getColor(0, 0);
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    public static ColorStateList c(Context context, int i) {
        ColorStateList colorStateList;
        int resourceId;
        int[] iArr = f455g;
        iArr[0] = i;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes((AttributeSet) null, iArr);
        try {
            if (!obtainStyledAttributes.hasValue(0) || (resourceId = obtainStyledAttributes.getResourceId(0, 0)) == 0 || (colorStateList = a.b.d.a.a.a(context, resourceId)) == null) {
                colorStateList = obtainStyledAttributes.getColorStateList(0);
            }
            return colorStateList;
        } finally {
            obtainStyledAttributes.recycle();
        }
    }
}
