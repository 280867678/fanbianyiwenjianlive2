package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.util.AttributeSet;
import android.util.TypedValue;
import androidx.core.graphics.ColorUtils;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: androidx.appcompat.widget.aa */
/* loaded from: classes.dex */
public class ThemeUtils {

    /* renamed from: i */
    private static final ThreadLocal<TypedValue> f1460i = new ThreadLocal<>();

    /* renamed from: a */
    static final int[] f1452a = {-16842910};

    /* renamed from: b */
    static final int[] f1453b = {16842908};

    /* renamed from: c */
    static final int[] f1454c = {16843518};

    /* renamed from: d */
    static final int[] f1455d = {16842919};

    /* renamed from: e */
    static final int[] f1456e = {16842912};

    /* renamed from: f */
    static final int[] f1457f = {16842913};

    /* renamed from: g */
    static final int[] f1458g = {-16842919, -16842908};

    /* renamed from: h */
    static final int[] f1459h = new int[0];

    /* renamed from: j */
    private static final int[] f1461j = new int[1];

    /* renamed from: a */
    public static ColorStateList m37811a(int i, int i2) {
        return new ColorStateList(new int[][]{f1452a, f1459h}, new int[]{i2, i});
    }

    /* renamed from: a */
    public static int m37810a(Context context, int i) {
        int[] iArr = f1461j;
        iArr[0] = i;
        TintTypedArray a = TintTypedArray.m37788a(context, (AttributeSet) null, iArr);
        try {
            return a.m37783b(0, 0);
        } finally {
            a.m37776e();
        }
    }

    /* renamed from: b */
    public static ColorStateList m37808b(Context context, int i) {
        int[] iArr = f1461j;
        iArr[0] = i;
        TintTypedArray a = TintTypedArray.m37788a(context, (AttributeSet) null, iArr);
        try {
            return a.m37770g(0);
        } finally {
            a.m37776e();
        }
    }

    /* renamed from: c */
    public static int m37807c(Context context, int i) {
        ColorStateList b = m37808b(context, i);
        if (b != null && b.isStateful()) {
            return b.getColorForState(f1452a, b.getDefaultColor());
        }
        TypedValue a = m37812a();
        context.getTheme().resolveAttribute(16842803, a, true);
        return m37809a(context, i, a.getFloat());
    }

    /* renamed from: a */
    private static TypedValue m37812a() {
        TypedValue typedValue = f1460i.get();
        if (typedValue != null) {
            return typedValue;
        }
        TypedValue typedValue2 = new TypedValue();
        f1460i.set(typedValue2);
        return typedValue2;
    }

    /* renamed from: a */
    static int m37809a(Context context, int i, float f) {
        int a = m37810a(context, i);
        return ColorUtils.m35743c(a, Math.round(Color.alpha(a) * f));
    }

    private ThemeUtils() {
    }
}
