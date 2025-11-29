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
import androidx.appcompat.R;
import androidx.core.graphics.d;

/* compiled from: ThemeUtils.java */
@RestrictTo({RestrictTo.Scope.LIBRARY})
/* loaded from: classes.dex */
public class a0 {

    /* renamed from: a  reason: collision with root package name */
    private static final String f203a = "ThemeUtils";

    /* renamed from: b  reason: collision with root package name */
    private static final ThreadLocal<TypedValue> f204b = new ThreadLocal<>();

    /* renamed from: c  reason: collision with root package name */
    static final int[] f205c = {-16842910};

    /* renamed from: d  reason: collision with root package name */
    static final int[] f206d = {16842908};
    static final int[] e = {16843518};
    static final int[] f = {16842919};
    static final int[] g = {16842912};
    static final int[] h = {16842913};
    static final int[] i = {-16842919, -16842908};
    static final int[] j = new int[0];
    private static final int[] k = new int[1];

    private a0() {
    }

    @NonNull
    public static ColorStateList a(int i2, int i3) {
        return new ColorStateList(new int[][]{f205c, j}, new int[]{i3, i2});
    }

    public static int b(@NonNull Context context, int i2) {
        int[] iArr = k;
        iArr[0] = i2;
        f0 a2 = f0.a(context, (AttributeSet) null, iArr);
        try {
            return a2.a(0, 0);
        } finally {
            a2.g();
        }
    }

    @Nullable
    public static ColorStateList c(@NonNull Context context, int i2) {
        int[] iArr = k;
        iArr[0] = i2;
        f0 a2 = f0.a(context, (AttributeSet) null, iArr);
        try {
            return a2.a(0);
        } finally {
            a2.g();
        }
    }

    public static int a(@NonNull Context context, int i2) {
        ColorStateList c2 = c(context, i2);
        if (c2 != null && c2.isStateful()) {
            return c2.getColorForState(f205c, c2.getDefaultColor());
        }
        TypedValue a2 = a();
        context.getTheme().resolveAttribute(16842803, a2, true);
        return a(context, i2, a2.getFloat());
    }

    private static TypedValue a() {
        TypedValue typedValue = f204b.get();
        if (typedValue != null) {
            return typedValue;
        }
        TypedValue typedValue2 = new TypedValue();
        f204b.set(typedValue2);
        return typedValue2;
    }

    static int a(@NonNull Context context, int i2, float f2) {
        int b2 = b(context, i2);
        return d.d(b2, Math.round(Color.alpha(b2) * f2));
    }

    public static void a(@NonNull View view, @NonNull Context context) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(R.styleable.AppCompatTheme);
        try {
            if (!obtainStyledAttributes.hasValue(R.styleable.AppCompatTheme_windowActionBar)) {
                Log.e(f203a, "View " + view.getClass() + " is an AppCompat widget that can only be used with a Theme.AppCompat theme (or descendant).");
            }
        } finally {
            obtainStyledAttributes.recycle();
        }
    }
}
