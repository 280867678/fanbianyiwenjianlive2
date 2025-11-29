package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.appcompat.C0060R;
import androidx.core.graphics.ColorUtils;

@RestrictTo({RestrictTo.Scope.LIBRARY})
/* renamed from: androidx.appcompat.widget.aa */
/* loaded from: classes.dex */
public class ThemeUtils {

    /* renamed from: i */
    private static final String f1453i = "ThemeUtils";

    /* renamed from: j */
    private static final ThreadLocal<TypedValue> f1454j = new ThreadLocal<>();

    /* renamed from: a */
    static final int[] f1445a = {-16842910};

    /* renamed from: b */
    static final int[] f1446b = {16842908};

    /* renamed from: c */
    static final int[] f1447c = {16843518};

    /* renamed from: d */
    static final int[] f1448d = {16842919};

    /* renamed from: e */
    static final int[] f1449e = {16842912};

    /* renamed from: f */
    static final int[] f1450f = {16842913};

    /* renamed from: g */
    static final int[] f1451g = {-16842919, -16842908};

    /* renamed from: h */
    static final int[] f1452h = new int[0];

    /* renamed from: k */
    private static final int[] f1455k = new int[1];

    @NonNull
    /* renamed from: a */
    public static ColorStateList m42733a(int i, int i2) {
        return new ColorStateList(new int[][]{f1445a, f1452h}, new int[]{i2, i});
    }

    /* renamed from: a */
    public static int m42732a(@NonNull Context context, int i) {
        int[] iArr = f1455k;
        iArr[0] = i;
        TintTypedArray a = TintTypedArray.m42709a(context, (AttributeSet) null, iArr);
        try {
            return a.m42704b(0, 0);
        } finally {
            a.m42694f();
        }
    }

    @Nullable
    /* renamed from: b */
    public static ColorStateList m42729b(@NonNull Context context, int i) {
        int[] iArr = f1455k;
        iArr[0] = i;
        TintTypedArray a = TintTypedArray.m42709a(context, (AttributeSet) null, iArr);
        try {
            return a.m42690g(0);
        } finally {
            a.m42694f();
        }
    }

    /* renamed from: c */
    public static int m42728c(@NonNull Context context, int i) {
        ColorStateList b = m42729b(context, i);
        if (b != null && b.isStateful()) {
            return b.getColorForState(f1445a, b.getDefaultColor());
        }
        TypedValue a = m42734a();
        context.getTheme().resolveAttribute(16842803, a, true);
        return m42731a(context, i, a.getFloat());
    }

    /* renamed from: a */
    private static TypedValue m42734a() {
        TypedValue typedValue = f1454j.get();
        if (typedValue != null) {
            return typedValue;
        }
        TypedValue typedValue2 = new TypedValue();
        f1454j.set(typedValue2);
        return typedValue2;
    }

    /* renamed from: a */
    static int m42731a(@NonNull Context context, int i, float f) {
        int a = m42732a(context, i);
        return ColorUtils.m39529c(a, Math.round(Color.alpha(a) * f));
    }

    /* renamed from: a */
    public static void m42730a(@NonNull View view, @NonNull Context context) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(C0060R.styleable.AppCompatTheme);
        try {
            if (!obtainStyledAttributes.hasValue(C0060R.styleable.AppCompatTheme_windowActionBar)) {
                Log.e(f1453i, "View " + view.getClass() + " is an AppCompat widget that can only be used with a Theme.AppCompat theme (or descendant).");
            }
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    private ThemeUtils() {
    }
}
