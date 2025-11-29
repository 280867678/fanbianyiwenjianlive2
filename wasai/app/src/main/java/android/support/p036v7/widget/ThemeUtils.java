package android.support.p036v7.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.support.p025v4.graphics.ColorUtils;
import android.util.AttributeSet;
import android.util.TypedValue;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: android.support.v7.widget.bl */
/* loaded from: classes.dex */
public class ThemeUtils {

    /* renamed from: i */
    private static final ThreadLocal<TypedValue> f4120i = new ThreadLocal<>();

    /* renamed from: a */
    static final int[] f4112a = {-16842910};

    /* renamed from: b */
    static final int[] f4113b = {16842908};

    /* renamed from: c */
    static final int[] f4114c = {16843518};

    /* renamed from: d */
    static final int[] f4115d = {16842919};

    /* renamed from: e */
    static final int[] f4116e = {16842912};

    /* renamed from: f */
    static final int[] f4117f = {16842913};

    /* renamed from: g */
    static final int[] f4118g = {-16842919, -16842908};

    /* renamed from: h */
    static final int[] f4119h = new int[0];

    /* renamed from: j */
    private static final int[] f4121j = new int[1];

    /* renamed from: a */
    public static int m22022a(Context context, int i) {
        int[] iArr = f4121j;
        iArr[0] = i;
        TintTypedArray a = TintTypedArray.m22006a(context, (AttributeSet) null, iArr);
        try {
            return a.m22003b(0, 0);
        } finally {
            a.m22013a();
        }
    }

    /* renamed from: b */
    public static ColorStateList m22020b(Context context, int i) {
        int[] iArr = f4121j;
        iArr[0] = i;
        TintTypedArray a = TintTypedArray.m22006a(context, (AttributeSet) null, iArr);
        try {
            return a.m21998e(0);
        } finally {
            a.m22013a();
        }
    }

    /* renamed from: c */
    public static int m22019c(Context context, int i) {
        ColorStateList b = m22020b(context, i);
        if (b != null && b.isStateful()) {
            return b.getColorForState(f4112a, b.getDefaultColor());
        }
        TypedValue a = m22023a();
        context.getTheme().resolveAttribute(16842803, a, true);
        return m22021a(context, i, a.getFloat());
    }

    /* renamed from: a */
    private static TypedValue m22023a() {
        TypedValue typedValue = f4120i.get();
        if (typedValue != null) {
            return typedValue;
        }
        TypedValue typedValue2 = new TypedValue();
        f4120i.set(typedValue2);
        return typedValue2;
    }

    /* renamed from: a */
    static int m22021a(Context context, int i, float f) {
        int a = m22022a(context, i);
        return ColorUtils.m24231b(a, Math.round(Color.alpha(a) * f));
    }
}
