package cd;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.support.p019v4.graphics.ColorUtils;
import android.util.AttributeSet;
import android.util.TypedValue;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: cd.̖̙̖̖̖̙  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22550 {

    /* renamed from: ̗̙̖̙̖̖̖  reason: not valid java name and contains not printable characters */
    private static final ThreadLocal<TypedValue> f68391 = new ThreadLocal<>();

    /* renamed from: ̖̙̖̙̖̗̗  reason: not valid java name and contains not printable characters */
    static final int[] f68388 = {-16842910};
    static final int[] FOCUSED_STATE_SET = {16842908};

    /* renamed from: ̖̙̖̙̙̖̗  reason: not valid java name and contains not printable characters */
    static final int[] f68389 = {16843518};
    static final int[] PRESSED_STATE_SET = {16842919};

    /* renamed from: ̖̙̖̖̖̖̗  reason: not valid java name and contains not printable characters */
    static final int[] f68387 = {16842912};
    static final int[] SELECTED_STATE_SET = {16842913};

    /* renamed from: ̙̙̙̙̙̙̙  reason: not valid java name and contains not printable characters */
    static final int[] f68392 = {-16842919, -16842908};
    static final int[] EMPTY_STATE_SET = new int[0];

    /* renamed from: ̖̙̙̖̖̖̖  reason: not valid java name and contains not printable characters */
    private static final int[] f68390 = new int[1];

    C22550() {
    }

    /* renamed from: ̗̖̗̙  reason: not valid java name and contains not printable characters */
    public static ColorStateList m72925(int i, int i2) {
        return new ColorStateList(new int[][]{f68388, EMPTY_STATE_SET}, new int[]{i2, i});
    }

    /* renamed from: ̗̖̖  reason: not valid java name and contains not printable characters */
    public static int m72924(Context context, int i) {
        int[] iArr = f68390;
        iArr[0] = i;
        C22558 r2 = C22558.m69314(context, (AttributeSet) null, iArr);
        try {
            return r2.getColor(0, 0);
        } finally {
            r2.recycle();
        }
    }

    /* renamed from: ̗̙̗  reason: not valid java name and contains not printable characters */
    public static ColorStateList m72927(Context context, int i) {
        int[] iArr = f68390;
        iArr[0] = i;
        C22558 r2 = C22558.m69314(context, (AttributeSet) null, iArr);
        try {
            return r2.getColorStateList(0);
        } finally {
            r2.recycle();
        }
    }

    /* renamed from: ̗̗̙  reason: not valid java name and contains not printable characters */
    public static int m72926(Context context, int i) {
        ColorStateList colorStateList = m72927(context, i);
        if (colorStateList != null && colorStateList.isStateful()) {
            return colorStateList.getColorForState(f68388, colorStateList.getDefaultColor());
        }
        TypedValue typedValue = m72923();
        context.getTheme().resolveAttribute(16842803, typedValue, true);
        return m69317(context, i, typedValue.getFloat());
    }

    /* renamed from: ̖̖̗̗̖  reason: not valid java name and contains not printable characters */
    private static TypedValue m72923() {
        TypedValue typedValue = f68391.get();
        if (typedValue != null) {
            return typedValue;
        }
        TypedValue typedValue2 = new TypedValue();
        f68391.set(typedValue2);
        return typedValue2;
    }

    /* renamed from: ̗ */
    static int m69317(Context context, int i, float f) {
        int i2 = m72924(context, i);
        return ColorUtils.setAlphaComponent(i2, Math.round(Color.alpha(i2) * f));
    }
}
