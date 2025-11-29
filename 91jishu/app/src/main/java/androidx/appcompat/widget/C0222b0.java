package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import p006b.p007a.C0872j;
import p006b.p028g.p029d.C1017a;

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
    public static void m25798a(View view, Context context) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(C0872j.f4419B0);
        try {
            if (!obtainStyledAttributes.hasValue(C0872j.f4444G0)) {
                Log.e("ThemeUtils", "View " + view.getClass() + " is an AppCompat widget that can only be used with a Theme.AppCompat theme (or descendant).");
            }
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    /* renamed from: b */
    public static int m25797b(Context context, int i) {
        ColorStateList m25794e = m25794e(context, i);
        if (m25794e == null || !m25794e.isStateful()) {
            TypedValue m25793f = m25793f();
            context.getTheme().resolveAttribute(16842803, m25793f, true);
            return m25795d(context, i, m25793f.getFloat());
        }
        return m25794e.getColorForState(f1084b, m25794e.getDefaultColor());
    }

    /* renamed from: c */
    public static int m25796c(Context context, int i) {
        int[] iArr = f1092j;
        iArr[0] = i;
        C0242g0 m25701u = C0242g0.m25701u(context, null, iArr);
        try {
            return m25701u.m25720b(0, 0);
        } finally {
            m25701u.m25699w();
        }
    }

    /* renamed from: d */
    static int m25795d(Context context, int i, float f) {
        int m25796c = m25796c(context, i);
        return C1017a.m22022e(m25796c, Math.round(Color.alpha(m25796c) * f));
    }

    /* renamed from: e */
    public static ColorStateList m25794e(Context context, int i) {
        int[] iArr = f1092j;
        iArr[0] = i;
        C0242g0 m25701u = C0242g0.m25701u(context, null, iArr);
        try {
            return m25701u.m25719c(0);
        } finally {
            m25701u.m25699w();
        }
    }

    /* renamed from: f */
    private static TypedValue m25793f() {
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
