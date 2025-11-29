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
import androidx.appcompat.C0072R;
import androidx.core.graphics.ColorUtils;

/* loaded from: classes.dex */
public class ThemeUtils {

    /* renamed from: a */
    public static final ThreadLocal<TypedValue> f1334a = new ThreadLocal<>();

    /* renamed from: b */
    public static final int[] f1335b = {-16842910};

    /* renamed from: c */
    public static final int[] f1336c = {16842908};

    /* renamed from: d */
    public static final int[] f1337d = {16843518};

    /* renamed from: e */
    public static final int[] f1338e = {16842919};

    /* renamed from: f */
    public static final int[] f1339f = {16842912};

    /* renamed from: g */
    public static final int[] f1340g = {16842913};

    /* renamed from: h */
    public static final int[] f1341h = {-16842919, -16842908};

    /* renamed from: i */
    public static final int[] f1342i = new int[0];

    /* renamed from: j */
    public static final int[] f1343j = new int[1];

    /* renamed from: a */
    public static int m41695a(@NonNull Context context, int i) {
        ColorStateList c = m41691c(context, i);
        if (c != null && c.isStateful()) {
            return c.getColorForState(f1335b, c.getDefaultColor());
        }
        TypedValue a = m41696a();
        context.getTheme().resolveAttribute(16842803, a, true);
        return m41694a(context, i, a.getFloat());
    }

    /* renamed from: b */
    public static int m41692b(@NonNull Context context, int i) {
        int[] iArr = f1343j;
        iArr[0] = i;
        TintTypedArray a = TintTypedArray.m41680a(context, (AttributeSet) null, iArr);
        try {
            return a.m41684a(0, 0);
        } finally {
            a.m41678b();
        }
    }

    @Nullable
    /* renamed from: c */
    public static ColorStateList m41691c(@NonNull Context context, int i) {
        int[] iArr = f1343j;
        iArr[0] = i;
        TintTypedArray a = TintTypedArray.m41680a(context, (AttributeSet) null, iArr);
        try {
            return a.m41686a(0);
        } finally {
            a.m41678b();
        }
    }

    /* renamed from: a */
    public static TypedValue m41696a() {
        TypedValue typedValue = f1334a.get();
        if (typedValue != null) {
            return typedValue;
        }
        TypedValue typedValue2 = new TypedValue();
        f1334a.set(typedValue2);
        return typedValue2;
    }

    /* renamed from: a */
    public static int m41694a(@NonNull Context context, int i, float f) {
        int b = m41692b(context, i);
        return ColorUtils.m40046c(b, Math.round(Color.alpha(b) * f));
    }

    /* renamed from: a */
    public static void m41693a(@NonNull View view, @NonNull Context context) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(C0072R.styleable.AppCompatTheme);
        try {
            if (!obtainStyledAttributes.hasValue(C0072R.styleable.AppCompatTheme_windowActionBar)) {
                Log.e("ThemeUtils", "View " + view.getClass() + " is an AppCompat widget that can only be used with a Theme.AppCompat theme (or descendant).");
            }
        } finally {
            obtainStyledAttributes.recycle();
        }
    }
}
