package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import p006b.p007a.C0854j;
import p006b.p028g.p029d.C0999a;

/* renamed from: androidx.appcompat.widget.b0 */
/* loaded from: classes.dex */
public class C0211b0 {

    /* renamed from: a */
    private static final ThreadLocal<TypedValue> f1083a = new ThreadLocal<>();

    /* renamed from: b */
    static final int[] f1084b = {-16842910};

    /* renamed from: c */
    static final int[] f1085c = {16842908};

    /* renamed from: d */
    static final int[] f1086d = {16843518};

    /* renamed from: e */
    static final int[] f1087e = {16842919};

    /* renamed from: f */
    static final int[] f1088f = {16842912};

    /* renamed from: g */
    static final int[] f1089g = {16842913};

    /* renamed from: h */
    static final int[] f1090h = {-16842919, -16842908};

    /* renamed from: i */
    static final int[] f1091i = new int[0];

    /* renamed from: j */
    private static final int[] f1092j = new int[1];

    /* renamed from: a */
    public static void m1097a(View view, Context context) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(C0854j.f4413B0);
        try {
            if (!obtainStyledAttributes.hasValue(C0854j.f4438G0)) {
                Log.e("ThemeUtils", "View " + view.getClass() + " is an AppCompat widget that can only be used with a Theme.AppCompat theme (or descendant).");
            }
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    /* renamed from: b */
    public static int m1098b(Context context, int i) {
        ColorStateList m1101e = m1101e(context, i);
        if (m1101e == null || !m1101e.isStateful()) {
            TypedValue m1102f = m1102f();
            context.getTheme().resolveAttribute(16842803, m1102f, true);
            return m1100d(context, i, m1102f.getFloat());
        }
        return m1101e.getColorForState(f1084b, m1101e.getDefaultColor());
    }

    /* renamed from: c */
    public static int m1099c(Context context, int i) {
        int[] iArr = f1092j;
        iArr[0] = i;
        C0231g0 m1192u = C0231g0.m1192u(context, null, iArr);
        try {
            return m1192u.mo1701b(0, 0);
        } finally {
            m1192u.mo1719w();
        }
    }

    /* renamed from: d */
    static int m1100d(Context context, int i, float f) {
        int m1099c = m1099c(context, i);
        return C0999a.m5763e(m1099c, Math.round(Color.alpha(m1099c) * f));
    }

    /* renamed from: e */
    public static ColorStateList m1101e(Context context, int i) {
        int[] iArr = f1092j;
        iArr[0] = i;
        C0231g0 m1192u = C0231g0.m1192u(context, null, iArr);
        try {
            return m1192u.mo1702c(0);
        } finally {
            m1192u.mo1719w();
        }
    }

    /* renamed from: f */
    private static TypedValue m1102f() {
        ThreadLocal<TypedValue> threadLocal = f1083a;
        TypedValue typedValue = threadLocal.get();
        if (typedValue == null) {
            TypedValue typedValue2 = new TypedValue();
            threadLocal.set(typedValue2);
            return typedValue2;
        }
        return typedValue;
    }
}
