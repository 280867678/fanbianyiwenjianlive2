package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import p006b.p007a.C0880j;
import p006b.p028g.p029d.C1025a;

/* renamed from: androidx.appcompat.widget.b0 */
/* loaded from: classes.dex */
public class C0222b0 {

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
    public static void m26833a(View view, Context context) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(C0880j.f4404B0);
        try {
            if (!obtainStyledAttributes.hasValue(C0880j.f4429G0)) {
                Log.e("ThemeUtils", "View " + view.getClass() + " is an AppCompat widget that can only be used with a Theme.AppCompat theme (or descendant).");
            }
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    /* renamed from: b */
    public static int m26832b(Context context, int i) {
        ColorStateList m26829e = m26829e(context, i);
        if (m26829e == null || !m26829e.isStateful()) {
            TypedValue m26828f = m26828f();
            context.getTheme().resolveAttribute(16842803, m26828f, true);
            return m26830d(context, i, m26828f.getFloat());
        }
        return m26829e.getColorForState(f1084b, m26829e.getDefaultColor());
    }

    /* renamed from: c */
    public static int m26831c(Context context, int i) {
        int[] iArr = f1092j;
        iArr[0] = i;
        C0242g0 m26736u = C0242g0.m26736u(context, null, iArr);
        try {
            return m26736u.m26755b(0, 0);
        } finally {
            m26736u.m26734w();
        }
    }

    /* renamed from: d */
    static int m26830d(Context context, int i, float f) {
        int m26831c = m26831c(context, i);
        return C1025a.m23067e(m26831c, Math.round(Color.alpha(m26831c) * f));
    }

    /* renamed from: e */
    public static ColorStateList m26829e(Context context, int i) {
        int[] iArr = f1092j;
        iArr[0] = i;
        C0242g0 m26736u = C0242g0.m26736u(context, null, iArr);
        try {
            return m26736u.m26754c(0);
        } finally {
            m26736u.m26734w();
        }
    }

    /* renamed from: f */
    private static TypedValue m26828f() {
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
