package tencent.p488p;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import tencent.p241h0.ColorUtils;
import tencent.p271i.C2348b;
import tencent.p333k.AppCompatResources;

/* renamed from: tencent.p.f0 */
/* loaded from: classes.dex */
public class ThemeUtils {

    /* renamed from: a */
    public static final ThreadLocal<TypedValue> f16702a = new ThreadLocal<>();

    /* renamed from: b */
    public static final int[] f16703b = {-16842910};

    /* renamed from: c */
    public static final int[] f16704c = {16842908};

    /* renamed from: d */
    public static final int[] f16705d = {16842919};

    /* renamed from: e */
    public static final int[] f16706e = {16842912};

    /* renamed from: f */
    public static final int[] f16707f = new int[0];

    /* renamed from: g */
    public static final int[] f16708g = new int[1];

    /* renamed from: a */
    public static void m5197a(View view, Context context) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(C2348b.f10450k);
        try {
            if (!obtainStyledAttributes.hasValue(117)) {
                Log.e("ThemeUtils", "View " + view.getClass() + " is an AppCompat widget that can only be used with a Theme.AppCompat theme (or descendant).");
            }
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    /* renamed from: b */
    public static int m5196b(Context context, int i) {
        ColorStateList d = m5194d(context, i);
        if (d != null && d.isStateful()) {
            return d.getColorForState(f16703b, d.getDefaultColor());
        }
        ThreadLocal<TypedValue> threadLocal = f16702a;
        TypedValue typedValue = threadLocal.get();
        if (typedValue == null) {
            typedValue = new TypedValue();
            threadLocal.set(typedValue);
        }
        context.getTheme().resolveAttribute(16842803, typedValue, true);
        float f = typedValue.getFloat();
        int c = m5195c(context, i);
        return ColorUtils.m8382c(c, Math.round(Color.alpha(c) * f));
    }

    /* renamed from: c */
    public static int m5195c(Context context, int i) {
        int[] iArr = f16708g;
        iArr[0] = i;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes((AttributeSet) null, iArr);
        try {
            return obtainStyledAttributes.getColor(0, 0);
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    /* renamed from: d */
    public static ColorStateList m5194d(Context context, int i) {
        ColorStateList colorStateList;
        int resourceId;
        int[] iArr = f16708g;
        iArr[0] = i;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes((AttributeSet) null, iArr);
        try {
            if (obtainStyledAttributes.hasValue(0) && (resourceId = obtainStyledAttributes.getResourceId(0, 0)) != 0) {
                ThreadLocal<TypedValue> threadLocal = AppCompatResources.f12326a;
                colorStateList = context.getColorStateList(resourceId);
                if (colorStateList != null) {
                    return colorStateList;
                }
            }
            colorStateList = obtainStyledAttributes.getColorStateList(0);
            return colorStateList;
        } finally {
            obtainStyledAttributes.recycle();
        }
    }
}
